package org.cog.atletas.cogatletasapi.service;

import org.cog.atletas.cogatletasapi.dto.PaymentResponse;

import java.util.List;

public interface PayrollService {
    PaymentResponse calculateAndSave(Long atletaId, int year, int month);
    PaymentResponse get(Long paymentId);
    List<PaymentResponse> listByAthlete(Long atletaId);
    List<PaymentResponse> listByMonth(int year, int month);
}

// LAS IMPLEMENTACIONES DE PAGOS