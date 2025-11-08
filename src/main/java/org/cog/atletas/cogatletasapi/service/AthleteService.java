package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.AthleteResponse;

import java.util.List;

public interface AthleteService {
    AthleteResponse crear(AthleteRequest request);
    List<AthleteResponse> listar();
    AthleteResponse obtenerPorId(Long id);
    AthleteResponse actualizar(Long id, AthleteRequest request);
    void eliminar(Long id);
}

// LAS IMPLEMENTACIONES DE LOS ATLETAS