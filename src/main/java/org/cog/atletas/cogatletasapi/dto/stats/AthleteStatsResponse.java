package org.cog.atletas.cogatletasapi.dto.stats;

public class AthleteStatsResponse {
    private Long atletaId;
    private String atletaNombre;
    private String disciplina;
    private long totalEntrenamientos;
    private Double promedioValorNumerico; // NO DARA UN NULL SINO ENCUENTRA VALORES
    private Double mejorMarcaMayor;
    private Double mejorMarcaMenor;

    public AthleteStatsResponse(Long atletaId, String atletaNombre, String disciplina,
                                long totalEntrenamientos, Double promedioValorNumerico,
                                Double mejorMarcaMayor, Double mejorMarcaMenor) {
        this.atletaId = atletaId;
        this.atletaNombre = atletaNombre;
        this.disciplina = disciplina;
        this.totalEntrenamientos = totalEntrenamientos;
        this.promedioValorNumerico = promedioValorNumerico;
        this.mejorMarcaMayor = mejorMarcaMayor;
        this.mejorMarcaMenor = mejorMarcaMenor;
    }

    public Long getAtletaId() { return atletaId; }
    public String getAtletaNombre() { return atletaNombre; }
    public String getDisciplina() { return disciplina; }
    public long getTotalEntrenamientos() { return totalEntrenamientos; }
    public Double getPromedioValorNumerico() { return promedioValorNumerico; }
    public Double getMejorMarcaMayor() { return mejorMarcaMayor; }
    public Double getMejorMarcaMenor() { return mejorMarcaMenor; }
}
