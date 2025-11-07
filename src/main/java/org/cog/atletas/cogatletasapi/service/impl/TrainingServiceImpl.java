package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;
import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.cog.atletas.cogatletasapi.entity.Training;
import org.cog.atletas.cogatletasapi.repository.AthleteRepository;
import org.cog.atletas.cogatletasapi.repository.TrainingRepository;
import org.cog.atletas.cogatletasapi.service.TrainingService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TrainingServiceImpl implements TrainingService {

    private final TrainingRepository trainingRepository;
    private final AthleteRepository athleteRepository;

    public TrainingServiceImpl(TrainingRepository trainingRepository, AthleteRepository athleteRepository) {
        this.trainingRepository = trainingRepository;
        this.athleteRepository = athleteRepository;
    }

    @Override
    public TrainingResponse crear(TrainingRequest request) {
        Athlete atleta = athleteRepository.findById(request.getAtletaId())
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado con ID " + request.getAtletaId()));

        Training t = new Training();
        t.setFecha(request.getFecha());
        t.setTipo(request.getTipo());
        t.setValorRendimiento(request.getValorRendimiento());
        t.setUbicacion(request.getUbicacion());
        t.setPais(request.getPais());
        t.setAtleta(atleta);

        return toResponse(trainingRepository.save(t));
    }

    @Override
    public List<TrainingResponse> listar() {
        return trainingRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public List<TrainingResponse> listarPorAtleta(Long atletaId) {
        return trainingRepository.findByAtleta_Id(atletaId).stream().map(this::toResponse).toList();
    }

    @Override
    public List<TrainingResponse> listarPorAtletaYFecha(Long atletaId, LocalDate from, LocalDate to) {
        return trainingRepository.findByAtleta_IdAndFechaBetween(atletaId, from, to).stream().map(this::toResponse).toList();
    }

    @Override
    public List<TrainingResponse> listarPorAtletaYUbicacion(Long atletaId, String ubicacion) {
        return trainingRepository.findByAtleta_IdAndUbicacion(atletaId, ubicacion).stream().map(this::toResponse).toList();
    }

    @Override
    public TrainingResponse obtener(Long id) {
        Training t = trainingRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Entrenamiento no encontrado con ID " + id));
        return toResponse(t);
    }

    @Override
    public TrainingResponse actualizar(Long id, TrainingRequest request) {
        Training t = trainingRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Entrenamiento no encontrado con ID " + id));

        Athlete atleta = athleteRepository.findById(request.getAtletaId())
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado con ID " + request.getAtletaId()));

        t.setFecha(request.getFecha());
        t.setTipo(request.getTipo());
        t.setValorRendimiento(request.getValorRendimiento());
        t.setUbicacion(request.getUbicacion());
        t.setPais(request.getPais());
        t.setAtleta(atleta);

        return toResponse(trainingRepository.save(t));
    }

    @Override
    public void eliminar(Long id) {
        if (!trainingRepository.existsById(id)) {
            throw new NoSuchElementException("Entrenamiento no encontrado con ID " + id);
        }
        trainingRepository.deleteById(id);
    }

    private TrainingResponse toResponse(Training t) {
        return new TrainingResponse(
                t.getId(),
                t.getFecha(),
                t.getTipo(),
                t.getValorRendimiento(),
                t.getUbicacion(),
                t.getPais(),
                t.getAtleta().getId(),
                t.getAtleta().getNombreCompleto()
        );
    }
}
