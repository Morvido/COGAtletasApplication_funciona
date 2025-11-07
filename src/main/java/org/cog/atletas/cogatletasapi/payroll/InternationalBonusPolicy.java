package org.cog.atletas.cogatletasapi.payroll;

import org.cog.atletas.cogatletasapi.entity.Training;

import java.math.BigDecimal;
import java.util.List;

public class InternationalBonusPolicy implements BonusPolicy {

    private final BigDecimal perInternationalTraining;

    public InternationalBonusPolicy(BigDecimal perInternationalTraining) {
        this.perInternationalTraining = perInternationalTraining;
    }

    @Override
    public BigDecimal calculate(List<Training> trainingsOfMonth) {
        long count = trainingsOfMonth.stream()
                .filter(t -> t.getUbicacion() != null && t.getUbicacion().equalsIgnoreCase("internacional"))
                .count();
        return perInternationalTraining.multiply(BigDecimal.valueOf(count));
    }
}
