package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.AthleteResponse;
import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.cog.atletas.cogatletasapi.repository.AthleteRepository;
import org.cog.atletas.cogatletasapi.service.AthleteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AthleteServiceImpl implements AthleteService {

    private final AthleteRepository repository;

    public AthleteServiceImpl(AthleteRepository repository) {
        this.repository = repository;
    }

    @Override
    public AthleteResponse crear(AthleteRequest request) {
        Athlete athlete = new Athlete();
        athlete.setNombreCompleto(request.getNombreCompleto());
        athlete.setEdad(request.getEdad());
        athlete.setDisciplina(request.getDisciplina());
        athlete.setDepartamento(request.getDepartamento());
        athlete.setNacionalidad(request.getNacionalidad());
        athlete.setFechaIngreso(request.getFechaIngreso());

        Athlete saved = repository.save(athlete);
        return toResponse(saved);
    }

    @Override
    public List<AthleteResponse> listar() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public AthleteResponse obtenerPorId(Long id) {
        Athlete athlete = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado con ID " + id));
        return toResponse(athlete);
    }

    @Override
    public AthleteResponse actualizar(Long id, AthleteRequest request) {
        Athlete athlete = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Atleta no encontrado con ID " + id));

        athlete.setNombreCompleto(request.getNombreCompleto());
        athlete.setEdad(request.getEdad());
        athlete.setDisciplina(request.getDisciplina());
        athlete.setDepartamento(request.getDepartamento());
        athlete.setNacionalidad(request.getNacionalidad());
        athlete.setFechaIngreso(request.getFechaIngreso());

        return toResponse(repository.save(athlete));
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Atleta no encontrado con ID " + id);
        }
        repository.deleteById(id);
    }

    private AthleteResponse toResponse(Athlete a) {
        return new AthleteResponse(
                a.getId(),
                a.getNombreCompleto(),
                a.getEdad(),
                a.getDisciplina(),
                a.getDepartamento(),
                a.getNacionalidad(),
                a.getFechaIngreso()
        );
    }
}
