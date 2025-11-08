package org.cog.atletas.cogatletasapi.dto.stats;

public class NationalInternationalResponse {
    private long nacionales;
    private long internacionales;
    private Double promedioNacional;
    private Double promedioInternacional;


    //ALMACENA LOS DATOS MENSUALES DE LA COMPARATIVA

    public NationalInternationalResponse(long nacionales, long internacionales,
                                         Double promedioNacional, Double promedioInternacional) {
        this.nacionales = nacionales;
        this.internacionales = internacionales;
        this.promedioNacional = promedioNacional;
        this.promedioInternacional = promedioInternacional;
    }

    public long getNacionales() { return nacionales; }
    public long getInternacionales() { return internacionales; }
    public Double getPromedioNacional() { return promedioNacional; }
    public Double getPromedioInternacional() { return promedioInternacional; }
}
