package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.dto.stats.*;
import org.cog.atletas.cogatletasapi.service.StatisticsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/estadisticas")
@CrossOrigin(origins = "*")
public class StatisticsController {

    private final StatisticsService svc;

    public StatisticsController(StatisticsService svc) {
        this.svc = svc;
    }

    // LOS TIEMPO SDEL ATLETA PARA ESTADISTICAS
    @GetMapping("/general")
    public ResponseEntity<GeneralStatsResponse> general(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.general(from, to));
    }

    // RANGO DEL ATLETA (FORMA DE MEDICION)
    @GetMapping("/atleta/{atletaId}")
    public ResponseEntity<AthleteStatsResponse> porAtleta(
            @PathVariable Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.porAtleta(atletaId, from, to));
    }

    // EVOLUCION DEL ATLETA POR MES
    @GetMapping("/atleta/{atletaId}/evolucion")
    public ResponseEntity<List<MonthlyPoint>> evolucion(
            @PathVariable Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.evolucionMensual(atletaId, from, to));
    }

    // COMPARACION DE NACIONAL CON INTERNACIONAL
    @GetMapping("/atleta/{atletaId}/ubicacion")
    public ResponseEntity<NationalInternationalResponse> ubicacion(
            @PathVariable Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.nacionalVsInternacional(atletaId, from, to));
    }

    // COMPARACION DE DISCIPLINAS
    @GetMapping("/por-disciplina")
    public ResponseEntity<List<DisciplineStatsResponse>> porDisciplina(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.porDisciplina(from, to));
    }
}
