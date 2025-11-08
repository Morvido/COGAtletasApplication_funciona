package org.cog.atletas.cogatletasapi.repository;

import org.cog.atletas.cogatletasapi.entity.Training;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TrainingRepository extends JpaRepository<Training, Long> {

    List<Training> findByAtleta_Id(Long atletaId);

    List<Training> findByAtleta_IdAndFechaBetween(Long atletaId, LocalDate from, LocalDate to);

    List<Training> findByFechaBetween(LocalDate from, LocalDate to);

    List<Training> findByAtleta_Disciplina(String disciplina);

    List<Training> findByAtleta_IdAndUbicacion(Long atletaId, String ubicacion);

    List<Training> findByAtleta_DisciplinaAndFechaBetween(String disciplina, LocalDate from, LocalDate to);
}

// REPOSITORIO PARA LOS ENTRENAMIENTOS