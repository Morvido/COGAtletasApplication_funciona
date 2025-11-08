package org.cog.atletas.cogatletasapi.dto.stats;

public class MonthlyPoint {
    private String yearMonth; // "2025-11"
    private long entrenamientos;
    private Double promedioValorNumerico;
    private Double bestMayor;
    private Double bestMenor;

    //ALMACENAMIENTO POR MES ESTRUCTURA QUE GUARDA LOS DATOS MENSUALES

    public MonthlyPoint(String yearMonth, long entrenamientos, Double promedioValorNumerico,
                        Double bestMayor, Double bestMenor) {
        this.yearMonth = yearMonth;
        this.entrenamientos = entrenamientos;
        this.promedioValorNumerico = promedioValorNumerico;
        this.bestMayor = bestMayor;
        this.bestMenor = bestMenor;
    }

    public String getYearMonth() { return yearMonth; }
    public long getEntrenamientos() { return entrenamientos; }
    public Double getPromedioValorNumerico() { return promedioValorNumerico; }
    public Double getBestMayor() { return bestMayor; }
    public Double getBestMenor() { return bestMenor; }
}
