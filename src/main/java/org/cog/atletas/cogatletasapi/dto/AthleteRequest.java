package org.cog.atletas.cogatletasapi.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class AthleteRequest {

    //MENSAJES PARA LOS DATOS OBLIGATORIOS EN LOS FORMULARIOS

    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombreCompleto;

    @Min(value = 10, message = "La edad mínima es 10 años")
    private int edad;

    @NotBlank(message = "La disciplina es obligatoria")
    private String disciplina;

    @NotBlank(message = "El departamento es obligatorio")
    private String departamento;

    @NotBlank(message = "La nacionalidad es obligatoria")
    private String nacionalidad;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    private LocalDate fechaIngreso;

    // GTTERS Y SETTERS DE LAS DISCIPINAS Y ATLETAS DATOS
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
}
