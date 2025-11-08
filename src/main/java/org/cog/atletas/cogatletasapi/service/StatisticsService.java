package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.stats.*;

import java.time.LocalDate;
import java.util.List;

public interface StatisticsService {
    GeneralStatsResponse general(LocalDate from, LocalDate to);
    AthleteStatsResponse porAtleta(Long atletaId, LocalDate from, LocalDate to);
    List<MonthlyPoint> evolucionMensual(Long atletaId, LocalDate from, LocalDate to);
    NationalInternationalResponse nacionalVsInternacional(Long atletaId, LocalDate from, LocalDate to);
    List<DisciplineStatsResponse> porDisciplina(LocalDate from, LocalDate to);
}

// LAS IMPLEMENTACIONES DE LAS ESTADISTICAS