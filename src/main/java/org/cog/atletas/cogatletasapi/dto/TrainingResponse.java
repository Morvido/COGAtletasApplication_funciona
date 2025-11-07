package org.cog.atletas.cogatletasapi.dto;

import java.time.LocalDate;

public class TrainingResponse {
    private Long id;
    private LocalDate fecha;
    private String tipo;
    private String valorRendimiento;
    private Double valorNumerico; // <- NUEVO (nullable)
    private String ubicacion;
    private String pais;
    private Long atletaId;
    private String atletaNombre;

    // Constructor NUEVO (9 params) -> usado por DataExchangeServiceImpl y futuros usos
    public TrainingResponse(Long id, LocalDate fecha, String tipo, String valorRendimiento,
                            Double valorNumerico, String ubicacion, String pais,
                            Long atletaId, String atletaNombre) {
        this.id = id;
        this.fecha = fecha;
        this.tipo = tipo;
        this.valorRendimiento = valorRendimiento;
        this.valorNumerico = valorNumerico;
        this.ubicacion = ubicacion;
        this.pais = pais;
        this.atletaId = atletaId;
        this.atletaNombre = atletaNombre;
    }

    // Constructor ANTIGUO (8 params) -> compatibilidad con código previo
    public TrainingResponse(Long id, LocalDate fecha, String tipo, String valorRendimiento,
                            String ubicacion, String pais, Long atletaId, String atletaNombre) {
        this(id, fecha, tipo, valorRendimiento, null, ubicacion, pais, atletaId, atletaNombre);
    }

    // Getters
    public Long getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public String getTipo() { return tipo; }
    public String getValorRendimiento() { return valorRendimiento; }
    public Double getValorNumerico() { return valorNumerico; }
    public String getUbicacion() { return ubicacion; }
    public String getPais() { return pais; }
    public Long getAtletaId() { return atletaId; }
    public String getAtletaNombre() { return atletaNombre; }
}
