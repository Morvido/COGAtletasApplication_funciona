package org.cog.atletas.cogatletasapi.controller;

import org.cog.atletas.cogatletasapi.dto.PaymentResponse;
import org.cog.atletas.cogatletasapi.service.PayrollService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/v1/planilla")
@CrossOrigin(origins = "*")
public class PayrollController {

    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    // Calcular y guardar un pago del mes para un atleta
    @PostMapping("/calcular")
    public ResponseEntity<PaymentResponse> calcular(@RequestParam Long atletaId,
                                                    @RequestParam int year,
                                                    @RequestParam int month) {
        return ResponseEntity.ok(payrollService.calculateAndSave(atletaId, year, month));
    }

    // Obtener un pago
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(payrollService.get(id));
    }

    // Listar pagos por atleta
    @GetMapping("/por-atleta/{atletaId}")
    public ResponseEntity<List<PaymentResponse>> listarPorAtleta(@PathVariable Long atletaId) {
        return ResponseEntity.ok(payrollService.listByAthlete(atletaId));
    }

    // Listar pagos por mes
    @GetMapping("/por-mes")
    public ResponseEntity<List<PaymentResponse>> listarPorMes(@RequestParam int year,
                                                              @RequestParam int month) {
        return ResponseEntity.ok(payrollService.listByMonth(year, month));
    }

    // Exportar CSV simple (sin dependencia extra)
    @GetMapping(value = "/{id}/csv", produces = "text/csv")
    public ResponseEntity<byte[]> exportCsv(@PathVariable Long id) {
        PaymentResponse p = payrollService.get(id);
        String header = "paymentId,athleteId,athleteName,year,month,trainingsCount,baseAmount,bonusAmount,totalAmount\n";
        String line = String.format("%d,%d,\"%s\",%d,%d,%d,%.2f,%.2f,%.2f\n",
                p.getId(), p.getAtletaId(), p.getAtletaNombre().replace("\"","'"),
                p.getYear(), p.getMonth(), p.getTrainingsCount(),
                p.getBaseAmount(), p.getBonusAmount(), p.getTotalAmount());
        byte[] bytes = (header + line).getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=payment_" + id + ".csv")
                .contentType(MediaType.valueOf("text/csv"))
                .body(bytes);
    }
}
