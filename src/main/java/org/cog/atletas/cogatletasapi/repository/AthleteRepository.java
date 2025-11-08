package org.cog.atletas.cogatletasapi.repository;

import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AthleteRepository extends JpaRepository<Athlete, Long> {
}

// IMPORTACIONES PARA ATLETAS Y SU USO EN REPOSITORIO