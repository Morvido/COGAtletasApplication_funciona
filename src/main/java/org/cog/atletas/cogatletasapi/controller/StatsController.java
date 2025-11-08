package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.dto.stats.StatsResponses.*;
import org.cog.atletas.cogatletasapi.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/estadisticas")
@CrossOrigin(origins = "*")
public class StatsController {

    private final StatsService statsService;

    //AYUDA PARA CONTROLAR LAS ESTADISTICAS DE LOS ATLETAS
    // SE CREA UN HISTORIAL DE LOS ATLETAS
    // SE GUARDARA EL ROMEDIO
    //MEJOR MARCA, COMPARACION Y EVOLUCION

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/historial/{atletaId}")
    public ResponseEntity<HistorialResponse> historial(@PathVariable Long atletaId) {
        return ResponseEntity.ok(statsService.historial(atletaId));
    }

    @GetMapping("/promedio/{atletaId}")
    public ResponseEntity<PromedioResponse> promedio(@PathVariable Long atletaId) {
        return ResponseEntity.ok(statsService.promedio(atletaId));
    }

    @GetMapping("/mejor-marca/{atletaId}")
    public ResponseEntity<MejorMarcaResponse> mejorMarca(@PathVariable Long atletaId) {
        return ResponseEntity.ok(statsService.mejorMarca(atletaId));
    }

    @GetMapping("/evolucion/{atletaId}")
    public ResponseEntity<EvolucionResponse> evolucion(@PathVariable Long atletaId) {
        return ResponseEntity.ok(statsService.evolucion(atletaId));
    }

    @GetMapping("/comparacion-ubicacion/{atletaId}")
    public ResponseEntity<ComparacionUbicacionResponse> comparacionUbicacion(@PathVariable Long atletaId) {
        return ResponseEntity.ok(statsService.comparacionUbicacion(atletaId));
    }
}
