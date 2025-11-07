package org.cog.atletas.cogatletasapi.payroll;

import org.cog.atletas.cogatletasapi.entity.Training;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Si en el mes el atleta registra alguna marca (valorNumerico) que supere su mejor marca histórica
 * según el criterio (MAYOR_MEJOR o MENOR_MEJOR) → aplica bono único del mes.
 * (Simple: comparamos contra el mejor del MES vs el mejor histórico PREVIO al mes)
 */
public class PersonalBestBonusPolicy implements BonusPolicy {

    private final BigDecimal bonusIfAchieved;
    private final Double historicalBest; // mejor histórico previo al mes (null si no hay)

    private final Training.Metrica metrica; // criterio (mayor mejor o menor mejor)

    public PersonalBestBonusPolicy(BigDecimal bonusIfAchieved, Double historicalBest, Training.Metrica metrica) {
        this.bonusIfAchieved = bonusIfAchieved;
        this.historicalBest = historicalBest;
        this.metrica = metrica != null ? metrica : Training.Metrica.MAYOR_MEJOR;
    }

    @Override
    public BigDecimal calculate(List<Training> trainingsOfMonth) {
        var monthValues = trainingsOfMonth.stream()
                .map(Training::getValorNumerico)
                .filter(Objects::nonNull)
                .toList();

        if (monthValues.isEmpty()) return BigDecimal.ZERO;

        Double monthBest = (metrica == Training.Metrica.MAYOR_MEJOR)
                ? monthValues.stream().max(Comparator.naturalOrder()).orElse(null)
                : monthValues.stream().min(Comparator.naturalOrder()).orElse(null);

        if (monthBest == null) return BigDecimal.ZERO;

        // Si no había histórico, cualquier marca se considera PB
        if (historicalBest == null) return bonusIfAchieved;

        boolean achieved = (metrica == Training.Metrica.MAYOR_MEJOR)
                ? monthBest > historicalBest
                : monthBest < historicalBest;

        return achieved ? bonusIfAchieved : BigDecimal.ZERO;
    }
}
