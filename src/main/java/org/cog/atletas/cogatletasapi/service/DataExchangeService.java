package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;

import java.time.YearMonth;
import java.util.List;

public interface DataExchangeService {

    // LAS IMPLEMENTACIONES DE EXPORTACION

    // EXPORTAR JSON A UN TEXTO SIMPLE
    List<AthleteRequest> exportAthletesAsJson();
    List<TrainingResponse> exportTrainingsAsJson(Long athleteId, YearMonth ym);

    // IMPORTACION JSON
    int importAthletesFromJson(List<AthleteRequest> atletas);
    int importTrainingsFromJson(List<TrainingRequest> entrenos);

    // TEXTO A CSV
    String exportAthletesAsCsv();
    String exportTrainingsAsCsv(Long athleteId, YearMonth ym);

    // IMPORTAR CSV A TEXTO
    int importAthletesFromCsv(String csv);
    int importTrainingsFromCsv(String csv);
}

