package org.cog.atletas.cogatletasapi.service;

import java.time.LocalDate;

public interface StatisticsExportService {
    String generalAsCsv(LocalDate from, LocalDate to);
    String athleteAsCsv(Long atletaId, LocalDate from, LocalDate to);
    String evolutionAsCsv(Long atletaId, LocalDate from, LocalDate to);
    String nationalVsInternationalAsCsv(Long atletaId, LocalDate from, LocalDate to);
    String byDisciplineAsCsv(LocalDate from, LocalDate to);
}

// LAS IMPLEMENTACIONES DE LOS ARCHIVOS DE EXPORTACION