package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.stats.*;
import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.cog.atletas.cogatletasapi.entity.Training;
import org.cog.atletas.cogatletasapi.repository.AthleteRepository;
import org.cog.atletas.cogatletasapi.repository.TrainingRepository;
import org.cog.atletas.cogatletasapi.service.StatisticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    private final AthleteRepository athleteRepository;
    private final TrainingRepository trainingRepository;

    public StatisticsServiceImpl(AthleteRepository athleteRepository, TrainingRepository trainingRepository) {
        this.athleteRepository = athleteRepository;
        this.trainingRepository = trainingRepository;
    }

    @Override
    public GeneralStatsResponse general(LocalDate from, LocalDate to) {
        List<Training> trainings = (from != null && to != null)
                ? trainingRepository.findByFechaBetween(from, to)
                : trainingRepository.findAll();

        long totalAtletas = athleteRepository.count();
        long total = trainings.size();
        long nacs = trainings.stream().filter(t -> "nacional".equalsIgnoreCase(t.getUbicacion())).count();
        long ints = trainings.stream().filter(t -> "internacional".equalsIgnoreCase(t.getUbicacion())).count();

        var valores = trainings.stream().map(Training::getValorNumerico).filter(Objects::nonNull).toList();
        Double promedio = valores.isEmpty() ? null : valores.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
        Double bestMax = valores.isEmpty() ? null : valores.stream().max(Double::compare).orElse(null);
        Double bestMin = valores.isEmpty() ? null : valores.stream().min(Double::compare).orElse(null);

        return new GeneralStatsResponse(totalAtletas, total, nacs, ints, promedio, bestMax, bestMin, from, to);
    }

    @Override
    public AthleteStatsResponse porAtleta(Long atletaId, LocalDate from, LocalDate to) {
        Athlete a = athleteRepository.findById(atletaId)
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado " + atletaId));

        List<Training> list = (from != null && to != null)
                ? trainingRepository.findByAtleta_IdAndFechaBetween(atletaId, from, to)
                : trainingRepository.findByAtleta_Id(atletaId);

        long total = list.size();
        var valores = list.stream().map(Training::getValorNumerico).filter(Objects::nonNull).toList();
        Double promedio = valores.isEmpty() ? null : valores.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
        Double bestMax = valores.isEmpty() ? null : valores.stream().max(Double::compare).orElse(null);
        Double bestMin = valores.isEmpty() ? null : valores.stream().min(Double::compare).orElse(null);

        return new AthleteStatsResponse(a.getId(), a.getNombreCompleto(), a.getDisciplina(),
                total, promedio, bestMax, bestMin);
    }

    @Override
    public List<MonthlyPoint> evolucionMensual(Long atletaId, LocalDate from, LocalDate to) {
        List<Training> list = (from != null && to != null)
                ? trainingRepository.findByAtleta_IdAndFechaBetween(atletaId, from, to)
                : trainingRepository.findByAtleta_Id(atletaId);

        Map<YearMonth, List<Training>> grouped = list.stream()
                .filter(t -> t.getFecha() != null)
                .collect(Collectors.groupingBy(t -> YearMonth.from(t.getFecha()),
                        TreeMap::new, Collectors.toList()));

        List<MonthlyPoint> out = new ArrayList<>();
        for (var entry : grouped.entrySet()) {
            var vals = entry.getValue().stream().map(Training::getValorNumerico).filter(Objects::nonNull).toList();
            Double avg = vals.isEmpty() ? null : vals.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
            Double bestMax = vals.isEmpty() ? null : vals.stream().max(Double::compare).orElse(null);
            Double bestMin = vals.isEmpty() ? null : vals.stream().min(Double::compare).orElse(null);
            out.add(new MonthlyPoint(entry.getKey().toString(), entry.getValue().size(), avg, bestMax, bestMin));
        }
        return out;
    }

    @Override
    public NationalInternationalResponse nacionalVsInternacional(Long atletaId, LocalDate from, LocalDate to) {
        List<Training> list = (from != null && to != null)
                ? trainingRepository.findByAtleta_IdAndFechaBetween(atletaId, from, to)
                : trainingRepository.findByAtleta_Id(atletaId);

        var nacs = list.stream().filter(t -> "nacional".equalsIgnoreCase(t.getUbicacion())).toList();
        var ints = list.stream().filter(t -> "internacional".equalsIgnoreCase(t.getUbicacion())).toList();

        var vn = nacs.stream().map(Training::getValorNumerico).filter(Objects::nonNull).toList();
        var vi = ints.stream().map(Training::getValorNumerico).filter(Objects::nonNull).toList();

        Double pn = vn.isEmpty() ? null : vn.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
        Double pi = vi.isEmpty() ? null : vi.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);

        return new NationalInternationalResponse(nacs.size(), ints.size(), pn, pi);
    }

    @Override
    public List<DisciplineStatsResponse> porDisciplina(LocalDate from, LocalDate to) {
        List<Training> list = (from != null && to != null)
                ? trainingRepository.findByFechaBetween(from, to)
                : trainingRepository.findAll();

        Map<String, List<Training>> byDisc = list.stream()
                .collect(Collectors.groupingBy(t -> t.getAtleta() != null ? t.getAtleta().getDisciplina() : "N/D"));

        List<DisciplineStatsResponse> out = new ArrayList<>();
        for (var e : byDisc.entrySet()) {
            var vals = e.getValue().stream().map(Training::getValorNumerico).filter(Objects::nonNull).toList();
            Double avg = vals.isEmpty() ? null : vals.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
            Double bestMax = vals.isEmpty() ? null : vals.stream().max(Double::compare).orElse(null);
            Double bestMin = vals.isEmpty() ? null : vals.stream().min(Double::compare).orElse(null);
            out.add(new DisciplineStatsResponse(e.getKey(), e.getValue().size(), avg, bestMax, bestMin));
        }
        // orden opcional por entrenamientos desc
        out.sort(Comparator.comparingLong(DisciplineStatsResponse::getEntrenamientos).reversed());
        return out;
    }
}
