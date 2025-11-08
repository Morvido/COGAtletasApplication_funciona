package org.cog.atletas.cogatletasapi.dto;

import java.time.LocalDate;

public class AthleteResponse {
    private Long id;
    private String nombreCompleto;
    private int edad;
    private String disciplina;
    private String departamento;
    private String nacionalidad;
    private LocalDate fechaIngreso;


    //RESPONSE DE LOS ATLETAS

    public AthleteResponse(Long id, String nombreCompleto, int edad,
                           String disciplina, String departamento,
                           String nacionalidad, LocalDate fechaIngreso) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.disciplina = disciplina;
        this.departamento = departamento;
        this.nacionalidad = nacionalidad;
        this.fechaIngreso = fechaIngreso;
    }

    // GETTERS

    public Long getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public int getEdad() { return edad; }
    public String getDisciplina() { return disciplina; }
    public String getDepartamento() { return departamento; }
    public String getNacionalidad() { return nacionalidad; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
}
