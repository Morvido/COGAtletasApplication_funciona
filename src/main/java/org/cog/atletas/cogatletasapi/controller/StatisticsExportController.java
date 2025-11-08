package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.service.StatisticsExportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/estadisticas/export")
@CrossOrigin(origins = "*")
public class StatisticsExportController {

    private final StatisticsExportService exp;

    public StatisticsExportController(StatisticsExportService exp) {
        this.exp = exp;
    }

    //DECIDI CAMBIAR LA FORMA DE EXPORTACION, CREE STATISTICSCONTROLLER PARA ALMACENAR LOS DATOS
    //AHORA PARA EXPORTAR SE CREO ESTA FUNCION QUE PERMITE EXPORTAR A CSV
    //TAMBIEN SE PUEDE EXPORTAR A UN PDF

    @GetMapping(value = "/general.csv", produces = "text/csv")
    public ResponseEntity<byte[]> generalCsv(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        String csv = exp.generalAsCsv(from, to);
        return asCsv("estadisticas_general.csv", csv);
    }

    @GetMapping(value = "/atleta.csv", produces = "text/csv")
    public ResponseEntity<byte[]> atletaCsv(
            @RequestParam Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        String csv = exp.athleteAsCsv(atletaId, from, to);
        return asCsv("estadisticas_atleta_" + atletaId + ".csv", csv);
    }

    @GetMapping(value = "/evolucion.csv", produces = "text/csv")
    public ResponseEntity<byte[]> evolucionCsv(
            @RequestParam Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        String csv = exp.evolutionAsCsv(atletaId, from, to);
        return asCsv("evolucion_atleta_" + atletaId + ".csv", csv);
    }

    @GetMapping(value = "/ubicacion.csv", produces = "text/csv")
    public ResponseEntity<byte[]> ubicacionCsv(
            @RequestParam Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        String csv = exp.nationalVsInternationalAsCsv(atletaId, from, to);
        return asCsv("ubicacion_atleta_" + atletaId + ".csv", csv);
    }

    @GetMapping(value = "/disciplinas.csv", produces = "text/csv")
    public ResponseEntity<byte[]> disciplinasCsv(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        String csv = exp.byDisciplineAsCsv(from, to);
        return asCsv("estadisticas_disciplinas.csv", csv);
    }

    private ResponseEntity<byte[]> asCsv(String filename, String data) {
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .contentType(MediaType.valueOf("text/csv"))
                .body(bytes);
    }
}
