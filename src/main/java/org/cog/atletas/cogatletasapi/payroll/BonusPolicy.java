package org.cog.atletas.cogatletasapi.payroll;

import org.cog.atletas.cogatletasapi.entity.Training;

import java.math.BigDecimal;
import java.util.List;

public interface BonusPolicy {
    BigDecimal calculate(List<Training> trainingsOfMonth);
}

//PEQUEÑA ESTRUCTURA SERA UTIILIZADA PARA LA CREACION DE LOS BONOS
//PARA LOS ATLETAS