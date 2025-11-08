package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.stats.StatsResponses.*;

public interface StatsService {
    HistorialResponse historial(Long atletaId);
    PromedioResponse promedio(Long atletaId);
    MejorMarcaResponse mejorMarca(Long atletaId);
    EvolucionResponse evolucion(Long atletaId);
    ComparacionUbicacionResponse comparacionUbicacion(Long atletaId);
}

// LAS IMPLEMENTACIONES DE ESTADISTICAS DE LOS ATLETAS