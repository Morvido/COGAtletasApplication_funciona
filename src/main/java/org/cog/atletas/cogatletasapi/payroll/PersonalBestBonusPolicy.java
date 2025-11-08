package org.cog.atletas.cogatletasapi.payroll;

import org.cog.atletas.cogatletasapi.entity.Training;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

// ESTA PARTE ES CRUCIAL PARA LOS BONOS DE SUPERACION DE MARCA
//SE ERA QUE LAS MARCAS HAYAN SIDO HISTORIADS PREVIA EL MES Y ASÍ
// DE SER SUPERADA SE DARA EL BONO

public class PersonalBestBonusPolicy implements BonusPolicy {

    private final BigDecimal bonusIfAchieved;
    private final Double historicalBest; // ESTE ES EL MEJOR REGISTRO HISTORICO, SINO HAY SERA NULL

    private final Training.Metrica metrica; // CON ESTE CRITERIO SE MEDIRA SI ES MAYOR O MENOR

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

        // EN CASO DE NO HABER NADA HISTORICO
        // SE ESPERARA EL DATO PARA COMPARAR Y MEDIR EL BONO
        //COMO NO HAY REGLA DE A CUANTOS ENTRENAMIENTOS SE QUEDA
        // CON CUALQUIER DATO REGISTRADO LA COMPARACION


        if (historicalBest == null) return bonusIfAchieved;

        boolean achieved = (metrica == Training.Metrica.MAYOR_MEJOR)
                ? monthBest > historicalBest
                : monthBest < historicalBest;

        return achieved ? bonusIfAchieved : BigDecimal.ZERO;
    }
}
