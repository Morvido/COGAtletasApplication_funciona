package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;

import java.time.YearMonth;
import java.util.List;

public interface DataExchangeService {

    // Export JSON (como listas de DTOs simples)
    List<AthleteRequest> exportAthletesAsJson();
    List<TrainingResponse> exportTrainingsAsJson(Long athleteId, YearMonth ym);

    // Import JSON
    int importAthletesFromJson(List<AthleteRequest> atletas);
    int importTrainingsFromJson(List<TrainingRequest> entrenos);

    // Export CSV (regresan texto CSV)
    String exportAthletesAsCsv();
    String exportTrainingsAsCsv(Long athleteId, YearMonth ym);

    // Import CSV (entrada texto CSV)
    int importAthletesFromCsv(String csv);
    int importTrainingsFromCsv(String csv);
}
