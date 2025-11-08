package org.cog.atletas.cogatletasapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments",
        uniqueConstraints = @UniqueConstraint(name = "uk_payment_month_athlete", columnNames = {"athlete_id","year","month"}))
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ESTOS SON LOS PARAMETROS DE TIEMPO PARA LOS PAGOS
    private int year;   // ej. 2025
    private int month;  // 1..12

    // LA BASE DE DATOS SE QUE TENDRA EN EL API
    private int trainingsCount;

    @Column(precision = 12, scale = 2)
    private BigDecimal baseAmount;

    @Column(precision = 12, scale = 2)
    private BigDecimal bonusAmount;

    @Column(precision = 12, scale = 2)
    private BigDecimal totalAmount;

    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "athlete_id")
    private Athlete atleta;

    // GETTERS Y SETTTERS DE PAGOS
    public Long getId() { return id; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public int getMonth() { return month; }
    public void setMonth(int month) { this.month = month; }
    public int getTrainingsCount() { return trainingsCount; }
    public void setTrainingsCount(int trainingsCount) { this.trainingsCount = trainingsCount; }
    public BigDecimal getBaseAmount() { return baseAmount; }
    public void setBaseAmount(BigDecimal baseAmount) { this.baseAmount = baseAmount; }
    public BigDecimal getBonusAmount() { return bonusAmount; }
    public void setBonusAmount(BigDecimal bonusAmount) { this.bonusAmount = bonusAmount; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Athlete getAtleta() { return atleta; }
    public void setAtleta(Athlete atleta) { this.atleta = atleta; }
}
