package org.cog.atletas.cogatletasapi.dto;

import java.math.BigDecimal;

public class PaymentResponse {
    private Long id;
    private Long atletaId;
    private String atletaNombre;
    private int year;
    private int month;
    private int trainingsCount;
    private BigDecimal baseAmount;
    private BigDecimal bonusAmount;
    private BigDecimal totalAmount;

    //DE ESTA FORMA SE ESTARAN ALMACENANDO LOS DATOS PARA GUARDAR PAGOS

    public PaymentResponse(Long id, Long atletaId, String atletaNombre, int year, int month,
                           int trainingsCount, BigDecimal baseAmount, BigDecimal bonusAmount, BigDecimal totalAmount) {
        this.id = id;
        this.atletaId = atletaId;
        this.atletaNombre = atletaNombre;
        this.year = year;
        this.month = month;
        this.trainingsCount = trainingsCount;
        this.baseAmount = baseAmount;
        this.bonusAmount = bonusAmount;
        this.totalAmount = totalAmount;
    }

    public Long getId() { return id; }
    public Long getAtletaId() { return atletaId; }
    public String getAtletaNombre() { return atletaNombre; }
    public int getYear() { return year; }
    public int getMonth() { return month; }
    public int getTrainingsCount() { return trainingsCount; }
    public BigDecimal getBaseAmount() { return baseAmount; }
    public BigDecimal getBonusAmount() { return bonusAmount; }
    public BigDecimal getTotalAmount() { return totalAmount; }
}
