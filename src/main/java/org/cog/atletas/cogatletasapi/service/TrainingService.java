package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;

import java.time.LocalDate;
import java.util.List;

public interface TrainingService {
    TrainingResponse crear(TrainingRequest request);
    List<TrainingResponse> listar();
    List<TrainingResponse> listarPorAtleta(Long atletaId);
    List<TrainingResponse> listarPorAtletaYFecha(Long atletaId, LocalDate from, LocalDate to);
    List<TrainingResponse> listarPorAtletaYUbicacion(Long atletaId, String ubicacion);
    TrainingResponse obtener(Long id);
    TrainingResponse actualizar(Long id, TrainingRequest request);
    void eliminar(Long id);
}

// LAS IMPLEMENTACIONES DE LOS ENTRENAMIENTOS