package org.cog.atletas.cogatletasapi.repository;

import org.cog.atletas.cogatletasapi.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByAtleta_IdAndYearAndMonth(Long atletaId, int year, int month);
    List<Payment> findByAtleta_Id(Long atletaId);
    List<Payment> findByYearAndMonth(int year, int month);
}


// REPOSITORIO PARA LOS PAGOS