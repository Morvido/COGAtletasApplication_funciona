package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.PaymentResponse;
import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.cog.atletas.cogatletasapi.entity.Payment;
import org.cog.atletas.cogatletasapi.entity.Training;
import org.cog.atletas.cogatletasapi.payroll.BonusPolicy;
import org.cog.atletas.cogatletasapi.payroll.InternationalBonusPolicy;
import org.cog.atletas.cogatletasapi.payroll.PersonalBestBonusPolicy;
import org.cog.atletas.cogatletasapi.repository.AthleteRepository;
import org.cog.atletas.cogatletasapi.repository.PaymentRepository;
import org.cog.atletas.cogatletasapi.repository.TrainingRepository;
import org.cog.atletas.cogatletasapi.service.PayrollService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PayrollServiceImpl implements PayrollService {

    private final AthleteRepository athleteRepository;
    private final TrainingRepository trainingRepository;
    private final PaymentRepository paymentRepository;

    @Value("${app.payroll.basePerTraining:50.00}")
    private BigDecimal basePerTraining;

    @Value("${app.payroll.bonusInternationalPerTraining:20.00}")
    private BigDecimal bonusInternationalPerTraining;

    @Value("${app.payroll.bonusPersonalBest:200.00}")
    private BigDecimal bonusPersonalBest;

    public PayrollServiceImpl(AthleteRepository athleteRepository,
                              TrainingRepository trainingRepository,
                              PaymentRepository paymentRepository) {
        this.athleteRepository = athleteRepository;
        this.trainingRepository = trainingRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public PaymentResponse calculateAndSave(Long atletaId, int year, int month) {
        Athlete atleta = athleteRepository.findById(atletaId)
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado con ID " + atletaId));

        // Evitar duplicados del mismo periodo
        paymentRepository.findByAtleta_IdAndYearAndMonth(atletaId, year, month)
                .ifPresent(p -> { throw new IllegalArgumentException("Ya existe un pago para " + year + "-" + month + " y atleta " + atletaId); });

        YearMonth ym = YearMonth.of(year, month);
        LocalDate from = ym.atDay(1);
        LocalDate to = ym.atEndOfMonth();

        List<Training> trainingsMonth = trainingRepository.findByAtleta_IdAndFechaBetween(atletaId, from, to);

        int count = trainingsMonth.size();
        BigDecimal baseAmount = basePerTraining.multiply(BigDecimal.valueOf(count));

        // Mejor histórico previo al mes (usando valorNumerico y primera metrica disponible)
        var allBefore = trainingRepository.findByAtleta_IdAndFechaBetween(atletaId, LocalDate.MIN, from.minusDays(1));
        Training.Metrica criterio = trainingsMonth.stream()
                .map(Training::getMetrica)
                .filter(m -> m != null)
                .findFirst()
                .orElse(Training.Metrica.MAYOR_MEJOR);

        Double historicalBest = allBefore.stream()
                .filter(t -> t.getValorNumerico() != null)
                .map(Training::getValorNumerico)
                .min(Comparator.naturalOrder()) // placeholder, ajustamos según criterio abajo
                .orElse(null);

        if (historicalBest != null) {
            if (criterio == Training.Metrica.MAYOR_MEJOR) {
                historicalBest = allBefore.stream()
                        .filter(t -> t.getValorNumerico() != null)
                        .map(Training::getValorNumerico)
                        .max(Comparator.naturalOrder())
                        .orElse(null);
            } else {
                historicalBest = allBefore.stream()
                        .filter(t -> t.getValorNumerico() != null)
                        .map(Training::getValorNumerico)
                        .min(Comparator.naturalOrder())
                        .orElse(null);
            }
        }

        // Estrategias de bono
        BonusPolicy intl = new InternationalBonusPolicy(bonusInternationalPerTraining);
        BonusPolicy pb   = new PersonalBestBonusPolicy(bonusPersonalBest, historicalBest, criterio);

        BigDecimal bonusAmount = intl.calculate(trainingsMonth).add(pb.calculate(trainingsMonth));
        BigDecimal total = baseAmount.add(bonusAmount);

        Payment p = new Payment();
        p.setAtleta(atleta);
        p.setYear(year);
        p.setMonth(month);
        p.setTrainingsCount(count);
        p.setBaseAmount(baseAmount);
        p.setBonusAmount(bonusAmount);
        p.setTotalAmount(total);

        p = paymentRepository.save(p);
        return toResponse(p);
    }

    @Override
    public PaymentResponse get(Long paymentId) {
        Payment p = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new NoSuchElementException("Pago no encontrado ID " + paymentId));
        return toResponse(p);
    }

    @Override
    public List<PaymentResponse> listByAthlete(Long atletaId) {
        return paymentRepository.findByAtleta_Id(atletaId).stream().map(this::toResponse).toList();
    }

    @Override
    public List<PaymentResponse> listByMonth(int year, int month) {
        return paymentRepository.findByYearAndMonth(year, month).stream().map(this::toResponse).toList();
    }

    private PaymentResponse toResponse(Payment p) {
        return new PaymentResponse(
                p.getId(),
                p.getAtleta().getId(),
                p.getAtleta().getNombreCompleto(),
                p.getYear(),
                p.getMonth(),
                p.getTrainingsCount(),
                p.getBaseAmount(),
                p.getBonusAmount(),
                p.getTotalAmount()
        );
    }
}
