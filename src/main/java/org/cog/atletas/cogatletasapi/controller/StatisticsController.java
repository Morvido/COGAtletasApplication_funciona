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

    // General del sistema (rango opcional)
    @GetMapping("/general")
    public ResponseEntity<GeneralStatsResponse> general(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.general(from, to));
    }

    // Por atleta (rango opcional)
    @GetMapping("/atleta/{atletaId}")
    public ResponseEntity<AthleteStatsResponse> porAtleta(
            @PathVariable Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.porAtleta(atletaId, from, to));
    }

    // Evolución mensual del atleta (rango opcional)
    @GetMapping("/atleta/{atletaId}/evolucion")
    public ResponseEntity<List<MonthlyPoint>> evolucion(
            @PathVariable Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.evolucionMensual(atletaId, from, to));
    }

    // Nacional vs Internacional para atleta (rango opcional)
    @GetMapping("/atleta/{atletaId}/ubicacion")
    public ResponseEntity<NationalInternationalResponse> ubicacion(
            @PathVariable Long atletaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.nacionalVsInternacional(atletaId, from, to));
    }

    // Por disciplina (rango opcional)
    @GetMapping("/por-disciplina")
    public ResponseEntity<List<DisciplineStatsResponse>> porDisciplina(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(svc.porDisciplina(from, to));
    }
}
