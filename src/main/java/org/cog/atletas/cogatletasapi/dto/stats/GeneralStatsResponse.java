package org.cog.atletas.cogatletasapi.dto.stats;

import java.time.LocalDate;

public class GeneralStatsResponse {
    private long totalAtletas;
    private long totalEntrenamientos;
    private long entrenamientosNacionales;
    private long entrenamientosInternacionales;
    private Double promedioValorNumerico; // TRABAJA EL PROYEDIO Y COMPARACION DE DATOS
    private Double mejorMarcaMayor; // ESTE ES PARA EL MAYOR DATO
    private Double mejorMarcaMenor; // ESTE ES PARA EL MENOR DATO
    private LocalDate from;
    private LocalDate to;

    public GeneralStatsResponse(long totalAtletas, long totalEntrenamientos, long entrenamientosNacionales,
                                long entrenamientosInternacionales, Double promedioValorNumerico,
                                Double mejorMarcaMayor, Double mejorMarcaMenor,
                                LocalDate from, LocalDate to) {
        this.totalAtletas = totalAtletas;
        this.totalEntrenamientos = totalEntrenamientos;
        this.entrenamientosNacionales = entrenamientosNacionales;
        this.entrenamientosInternacionales = entrenamientosInternacionales;
        this.promedioValorNumerico = promedioValorNumerico;
        this.mejorMarcaMayor = mejorMarcaMayor;
        this.mejorMarcaMenor = mejorMarcaMenor;
        this.from = from;
        this.to = to;
    }

    public long getTotalAtletas() { return totalAtletas; }
    public long getTotalEntrenamientos() { return totalEntrenamientos; }
    public long getEntrenamientosNacionales() { return entrenamientosNacionales; }
    public long getEntrenamientosInternacionales() { return entrenamientosInternacionales; }
    public Double getPromedioValorNumerico() { return promedioValorNumerico; }
    public Double getMejorMarcaMayor() { return mejorMarcaMayor; }
    public Double getMejorMarcaMenor() { return mejorMarcaMenor; }
    public LocalDate getFrom() { return from; }
    public LocalDate getTo() { return to; }
}
