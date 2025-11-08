package org.cog.atletas.cogatletasapi.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "trainings")
public class Training {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    @Column(length = 40)
    private String tipo;

    private String valorRendimiento;

    // VALOR NUMERICO PARA LOS ENTRENAMIENTOS
    private Double valorNumerico;

    // ESTE ES EL CRITERIO DE MEDICON DE LA METRICA
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Metrica metrica = Metrica.MAYOR_MEJOR;

    private String ubicacion;
    private String pais;

    // CREAMOS UNA RELACION DE ATLETA DEL IDE CON EL ATLETA
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "athlete_id")
    private Athlete atleta;

    // CREAMOS UNA NUMERACION INTERNA
    public enum Metrica {
        MAYOR_MEJOR,
        MENOR_MEJOR
    }

    // GETTERS Y SETTERS DEL ENTRENAMIENTO
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getValorRendimiento() { return valorRendimiento; }
    public void setValorRendimiento(String valorRendimiento) { this.valorRendimiento = valorRendimiento; }

    public Double getValorNumerico() { return valorNumerico; }
    public void setValorNumerico(Double valorNumerico) { this.valorNumerico = valorNumerico; }

    public Metrica getMetrica() { return metrica; }
    public void setMetrica(Metrica metrica) { this.metrica = metrica; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public Athlete getAtleta() { return atleta; }
    public void setAtleta(Athlete atleta) { this.atleta = atleta; }
}
