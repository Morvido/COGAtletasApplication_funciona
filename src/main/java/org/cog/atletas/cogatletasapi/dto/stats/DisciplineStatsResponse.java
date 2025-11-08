package org.cog.atletas.cogatletasapi.dto.stats;

public class DisciplineStatsResponse {
    private String disciplina;
    private long entrenamientos;
    private Double promedioValorNumerico;
    private Double mejorMarcaMayor;
    private Double mejorMarcaMenor;


    //SE QUEDA EL RESPONSE DE LAS DISCIPLINAS  SEGUN LOS DATOS QUE SE ALMACENAN

    public DisciplineStatsResponse(String disciplina, long entrenamientos, Double promedioValorNumerico,
                                   Double mejorMarcaMayor, Double mejorMarcaMenor) {
        this.disciplina = disciplina;
        this.entrenamientos = entrenamientos;
        this.promedioValorNumerico = promedioValorNumerico;
        this.mejorMarcaMayor = mejorMarcaMayor;
        this.mejorMarcaMenor = mejorMarcaMenor;
    }

    public String getDisciplina() { return disciplina; }
    public long getEntrenamientos() { return entrenamientos; }
    public Double getPromedioValorNumerico() { return promedioValorNumerico; }
    public Double getMejorMarcaMayor() { return mejorMarcaMayor; }
    public Double getMejorMarcaMenor() { return mejorMarcaMenor; }
}
