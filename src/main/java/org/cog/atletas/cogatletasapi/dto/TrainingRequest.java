package org.cog.atletas.cogatletasapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;


// EL RESPONSE DE ENTRENAMIENTO, LOS DAOTS QUE VA A EVALUAR Y SUS
//CLASESS CREADAS

public class TrainingRequest {

    @NotNull
    private LocalDate fecha;

    @NotBlank
    private String tipo;

    @NotBlank
    private String valorRendimiento;

    private Double valorNumerico;

    private String metrica; // COMPARACION MAYOR Y MENOR

    @NotBlank
    private String ubicacion;

    private String pais;

    @NotNull
    private Long atletaId;

    // Getters & Setters
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getValorRendimiento() { return valorRendimiento; }
    public void setValorRendimiento(String valorRendimiento) { this.valorRendimiento = valorRendimiento; }

    public Double getValorNumerico() { return valorNumerico; }
    public void setValorNumerico(Double valorNumerico) { this.valorNumerico = valorNumerico; }

    public String getMetrica() { return metrica; }
    public void setMetrica(String metrica) { this.metrica = metrica; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public Long getAtletaId() { return atletaId; }
    public void setAtletaId(Long atletaId) { this.atletaId = atletaId; }
}
