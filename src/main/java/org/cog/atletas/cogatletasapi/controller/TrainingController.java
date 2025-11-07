package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;
import org.cog.atletas.cogatletasapi.service.TrainingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/trainings")
@CrossOrigin(origins = "*")
public class TrainingController {

    private final TrainingService trainingService;

    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    // Crear entrenamiento
    @PostMapping
    public ResponseEntity<TrainingResponse> crear(@Valid @RequestBody TrainingRequest request) {
        return ResponseEntity.ok(trainingService.crear(request));
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<TrainingResponse>> listar() {
        return ResponseEntity.ok(trainingService.listar());
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<TrainingResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(trainingService.obtener(id));
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<TrainingResponse> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody TrainingRequest request) {
        return ResponseEntity.ok(trainingService.actualizar(id, request));
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        trainingService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Listar por atleta
    @GetMapping("/athlete/{athleteId}")
    public ResponseEntity<List<TrainingResponse>> listarPorAtleta(@PathVariable Long athleteId) {
        return ResponseEntity.ok(trainingService.listarPorAtleta(athleteId));
    }

    // Listar por atleta y rango de fechas ?from=YYYY-MM-DD&to=YYYY-MM-DD
    @GetMapping("/athlete/{athleteId}/range")
    public ResponseEntity<List<TrainingResponse>> listarPorAtletaYFecha(
            @PathVariable Long athleteId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(trainingService.listarPorAtletaYFecha(athleteId, from, to));
    }

    // Listar por atleta y ubicación ?ubicacion=nacional|internacional
    @GetMapping("/athlete/{athleteId}/location")
    public ResponseEntity<List<TrainingResponse>> listarPorAtletaYUbicacion(
            @PathVariable Long athleteId,
            @RequestParam String ubicacion) {
        return ResponseEntity.ok(trainingService.listarPorAtletaYUbicacion(athleteId, ubicacion));
    }
}
