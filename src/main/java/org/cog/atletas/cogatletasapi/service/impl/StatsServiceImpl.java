package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.stats.StatsResponses.*;
import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.cog.atletas.cogatletasapi.entity.Training;
import org.cog.atletas.cogatletasapi.repository.AthleteRepository;
import org.cog.atletas.cogatletasapi.repository.TrainingRepository;
import org.cog.atletas.cogatletasapi.service.StatsService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StatsServiceImpl implements StatsService {

    private final AthleteRepository athleteRepository;
    private final TrainingRepository trainingRepository;

    public StatsServiceImpl(AthleteRepository athleteRepository, TrainingRepository trainingRepository) {
        this.athleteRepository = athleteRepository;
        this.trainingRepository = trainingRepository;
    }

    private Athlete getAtletaOrThrow(Long atletaId) {
        return athleteRepository.findById(atletaId)
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado con ID " + atletaId));
    }

    @Override
    public HistorialResponse historial(Long atletaId) {
        Athlete a = getAtletaOrThrow(atletaId);
        List<HistorialItem> items = trainingRepository.findByAtleta_Id(atletaId).stream()
                .sorted(Comparator.comparing(Training::getFecha))
                .map(t -> new HistorialItem(
                        t.getId(), t.getFecha(), t.getTipo(),
                        t.getValorRendimiento(), t.getValorNumerico(),
                        t.getUbicacion(), t.getPais()
                ))
                .toList();
        return new HistorialResponse(a.getId(), a.getNombreCompleto(), items);
    }

    @Override
    public PromedioResponse promedio(Long atletaId) {
        Athlete a = getAtletaOrThrow(atletaId);
        var valores = trainingRepository.findByAtleta_Id(atletaId).stream()
                .map(Training::getValorNumerico)
                .filter(v -> v != null)
                .toList();

        if (valores.isEmpty()) {
            return new PromedioResponse(a.getId(), a.getNombreCompleto(), null, 0L);
        }
        double avg = valores.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
        return new PromedioResponse(a.getId(), a.getNombreCompleto(), avg, (long) valores.size());
    }

    @Override
    public MejorMarcaResponse mejorMarca(Long atletaId) {
        Athlete a = getAtletaOrThrow(atletaId);
        var entrenos = trainingRepository.findByAtleta_Id(atletaId).stream()
                .filter(t -> t.getValorNumerico() != null)
                .toList();

        if (entrenos.isEmpty()) {
            return new MejorMarcaResponse(a.getId(), a.getNombreCompleto(), null, null, null, null);
        }

        // Estrategia: usa la primera métrica definida; si hay mezcla, prioriza la del primer registro
        Training.Metrica criterio = entrenos.get(0).getMetrica();
        Comparator<Training> cmp = (criterio == Training.Metrica.MAYOR_MEJOR)
                ? Comparator.comparing(Training::getValorNumerico)
                : Comparator.comparing(Training::getValorNumerico).reversed(); // MENOR_MEJOR → menor es mejor → invertimos

        // OJO: para MENOR_MEJOR queremos el mínimo → cambiamos el comparator
        if (criterio == Training.Metrica.MENOR_MEJOR) {
            cmp = Comparator.comparing(Training::getValorNumerico); // mínimo
        }

        Training best = (criterio == Training.Metrica.MAYOR_MEJOR)
                ? entrenos.stream().max(Comparator.comparing(Training::getValorNumerico)).get()
                : entrenos.stream().min(Comparator.comparing(Training::getValorNumerico)).get();

        return new MejorMarcaResponse(
                a.getId(), a.getNombreCompleto(),
                best.getId(), best.getValorNumerico(), best.getValorRendimiento(),
                criterio.name()
        );
    }

    @Override
    public EvolucionResponse evolucion(Long atletaId) {
        Athlete a = getAtletaOrThrow(atletaId);
        var puntos = trainingRepository.findByAtleta_Id(atletaId).stream()
                .filter(t -> t.getValorNumerico() != null)
                .sorted(Comparator.comparing(Training::getFecha))
                .map(t -> new EvolucionPunto(t.getFecha(), t.getValorNumerico()))
                .toList();
        return new EvolucionResponse(a.getId(), a.getNombreCompleto(), puntos);
    }

    @Override
    public ComparacionUbicacionResponse comparacionUbicacion(Long atletaId) {
        Athlete a = getAtletaOrThrow(atletaId);
        var all = trainingRepository.findByAtleta_Id(atletaId).stream()
                .filter(t -> t.getValorNumerico() != null)
                .toList();

        var n = all.stream().filter(t -> "nacional".equalsIgnoreCase(t.getUbicacion())).toList();
        var i = all.stream().filter(t -> "internacional".equalsIgnoreCase(t.getUbicacion())).toList();

        Double avgN = n.isEmpty() ? null : n.stream().mapToDouble(Training::getValorNumerico).average().orElse(Double.NaN);
        Double avgI = i.isEmpty() ? null : i.stream().mapToDouble(Training::getValorNumerico).average().orElse(Double.NaN);

        return new ComparacionUbicacionResponse(
                a.getId(), a.getNombreCompleto(),
                avgN, (long) n.size(),
                avgI, (long) i.size()
        );
    }
}
