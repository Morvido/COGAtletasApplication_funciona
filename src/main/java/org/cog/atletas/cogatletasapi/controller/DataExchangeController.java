package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;
import org.cog.atletas.cogatletasapi.service.DataExchangeService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/v1/data")
@CrossOrigin(origins = "*")
public class DataExchangeController {

    private final DataExchangeService svc;

    public DataExchangeController(DataExchangeService svc) {
        this.svc = svc;
    }

    //EMPEZAMOS LA EXPORTACION A JSON

    @GetMapping("/export/athletes.json")
    public ResponseEntity<List<AthleteRequest>> exportAthletesJson() {
        return ResponseEntity.ok(svc.exportAthletesAsJson());
    }

    @GetMapping("/export/trainings.json")
    public ResponseEntity<List<TrainingResponse>> exportTrainingsJson(
            @RequestParam(required = false) Long athleteId,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month) {

        YearMonth ym = (year != null && month != null) ? YearMonth.of(year, month) : null;
        return ResponseEntity.ok(svc.exportTrainingsAsJson(athleteId, ym));
    }

    // EXPORTACION A CSV

    @GetMapping(value = "/export/athletes.csv", produces = "text/csv")
    public ResponseEntity<byte[]> exportAthletesCsv() {
        String csv = svc.exportAthletesAsCsv();
        return asCsv("athletes.csv", csv);
    }

    @GetMapping(value = "/export/trainings.csv", produces = "text/csv")
    public ResponseEntity<byte[]> exportTrainingsCsv(
            @RequestParam(required = false) Long athleteId,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month) {

        YearMonth ym = (year != null && month != null) ? YearMonth.of(year, month) : null;
        String csv = svc.exportTrainingsAsCsv(athleteId, ym);
        return asCsv("trainings.csv", csv);
    }

    // ESTA SERA LA IMPORTACION JSON

    @PostMapping("/import/athletes.json")
    public ResponseEntity<String> importAthletesJson(@Valid @RequestBody List<AthleteRequest> atletas) {
        int ok = svc.importAthletesFromJson(atletas);
        return ResponseEntity.ok("Atletas importados: " + ok);
    }

    @PostMapping("/import/trainings.json")
    public ResponseEntity<String> importTrainingsJson(@Valid @RequestBody List<TrainingRequest> entrenos) {
        int ok = svc.importTrainingsFromJson(entrenos);
        return ResponseEntity.ok("Entrenamientos importados: " + ok);
    }

    // IMPORTACION CSV

    @PostMapping(value = "/import/athletes.csv", consumes = "text/csv")
    public ResponseEntity<String> importAthletesCsv(@RequestBody String csv) {
        int ok = svc.importAthletesFromCsv(csv);
        return ResponseEntity.ok("Atletas importados: " + ok);
    }

    @PostMapping(value = "/import/trainings.csv", consumes = "text/csv")
    public ResponseEntity<String> importTrainingsCsv(@RequestBody String csv) {
        int ok = svc.importTrainingsFromCsv(csv);
        return ResponseEntity.ok("Entrenamientos importados: " + ok);
    }

    // PUNTO DE AYUDA DESCRIPCION DEL ARCHIVO
    private ResponseEntity<byte[]> asCsv(String filename, String data) {
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .contentType(MediaType.valueOf("text/csv"))
                .body(bytes);
    }
}
