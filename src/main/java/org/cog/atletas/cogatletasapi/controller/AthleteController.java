package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.AthleteResponse;
import org.cog.atletas.cogatletasapi.dto.ApiResponse;
import org.cog.atletas.cogatletasapi.service.AthleteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/atletas")
@CrossOrigin(origins = "*")
public class AthleteController {

    private final AthleteService athleteService;

    public AthleteController(AthleteService athleteService) {
        this.athleteService = athleteService;
    }

    // 🧩 Crear un atleta
    @PostMapping
    public ResponseEntity<AthleteResponse> crear(@RequestBody AthleteRequest request) {
        AthleteResponse response = athleteService.crear(request);
        return ResponseEntity.ok(response);
    }

    // 🧩 Listar todos los atletas
    @GetMapping
    public ResponseEntity<List<AthleteResponse>> listar() {
        return ResponseEntity.ok(athleteService.listar());
    }

    // 🧩 Obtener un atleta por ID
    @GetMapping("/{id}")
    public ResponseEntity<AthleteResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(athleteService.obtenerPorId(id));
    }

    // 🧩 Actualizar un atleta existente
    @PutMapping("/{id}")
    public ResponseEntity<AthleteResponse> actualizar(@PathVariable Long id,
                                                      @RequestBody AthleteRequest request) {
        return ResponseEntity.ok(athleteService.actualizar(id, request));
    }

    // 🧩 Eliminar un atleta
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> eliminar(@PathVariable Long id) {
        athleteService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.success("Atleta eliminado correctamente"));
    }
}
