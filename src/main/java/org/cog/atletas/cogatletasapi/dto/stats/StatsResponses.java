package org.cog.atletas.cogatletasapi.dto.stats;

import java.time.LocalDate;
import java.util.List;

public class StatsResponses {

    public static class HistorialItem {
        private Long trainingId;
        private LocalDate fecha;
        private String tipo;
        private String valorRendimiento;
        private Double valorNumerico;
        private String ubicacion;
        private String pais;

        public HistorialItem(Long trainingId, LocalDate fecha, String tipo, String valorRendimiento,
                             Double valorNumerico, String ubicacion, String pais) {
            this.trainingId = trainingId;
            this.fecha = fecha;
            this.tipo = tipo;
            this.valorRendimiento = valorRendimiento;
            this.valorNumerico = valorNumerico;
            this.ubicacion = ubicacion;
            this.pais = pais;
        }
        // AQUI ESTAN LOS GETTERS DEL PROYECTO
        public Long getTrainingId() { return trainingId; }
        public LocalDate getFecha() { return fecha; }
        public String getTipo() { return tipo; }
        public String getValorRendimiento() { return valorRendimiento; }
        public Double getValorNumerico() { return valorNumerico; }
        public String getUbicacion() { return ubicacion; }
        public String getPais() { return pais; }
    }

    public static class HistorialResponse {
        private Long atletaId;
        private String atletaNombre;
        private List<HistorialItem> entrenamientos;

        public HistorialResponse(Long atletaId, String atletaNombre, List<HistorialItem> entrenamientos) {
            this.atletaId = atletaId;
            this.atletaNombre = atletaNombre;
            this.entrenamientos = entrenamientos;
        }
        public Long getAtletaId() { return atletaId; }
        public String getAtletaNombre() { return atletaNombre; }
        public List<HistorialItem> getEntrenamientos() { return entrenamientos; }
    }

    public static class PromedioResponse {
        private Long atletaId;
        private String atletaNombre;
        private Double promedio; // sobre valorNumerico
        private Long cantidad;

        public PromedioResponse(Long atletaId, String atletaNombre, Double promedio, Long cantidad) {
            this.atletaId = atletaId;
            this.atletaNombre = atletaNombre;
            this.promedio = promedio;
            this.cantidad = cantidad;
        }
        public Long getAtletaId() { return atletaId; }
        public String getAtletaNombre() { return atletaNombre; }
        public Double getPromedio() { return promedio; }
        public Long getCantidad() { return cantidad; }
    }

    public static class MejorMarcaResponse {
        private Long atletaId;
        private String atletaNombre;
        private Long trainingId;
        private Double valorNumerico;
        private String valorRendimiento;
        private String criterio; // MAYOR_MEJOR o MENOR_MEJOR

        public MejorMarcaResponse(Long atletaId, String atletaNombre, Long trainingId,
                                  Double valorNumerico, String valorRendimiento, String criterio) {
            this.atletaId = atletaId;
            this.atletaNombre = atletaNombre;
            this.trainingId = trainingId;
            this.valorNumerico = valorNumerico;
            this.valorRendimiento = valorRendimiento;
            this.criterio = criterio;
        }
        public Long getAtletaId() { return atletaId; }
        public String getAtletaNombre() { return atletaNombre; }
        public Long getTrainingId() { return trainingId; }
        public Double getValorNumerico() { return valorNumerico; }
        public String getValorRendimiento() { return valorRendimiento; }
        public String getCriterio() { return criterio; }
    }

    public static class EvolucionPunto {
        private LocalDate fecha;
        private Double valorNumerico;

        public EvolucionPunto(LocalDate fecha, Double valorNumerico) {
            this.fecha = fecha;
            this.valorNumerico = valorNumerico;
        }
        public LocalDate getFecha() { return fecha; }
        public Double getValorNumerico() { return valorNumerico; }
    }

    public static class EvolucionResponse {
        private Long atletaId;
        private String atletaNombre;
        private List<EvolucionPunto> puntos; // ordenados por fecha

        public EvolucionResponse(Long atletaId, String atletaNombre, List<EvolucionPunto> puntos) {
            this.atletaId = atletaId;
            this.atletaNombre = atletaNombre;
            this.puntos = puntos;
        }
        public Long getAtletaId() { return atletaId; }
        public String getAtletaNombre() { return atletaNombre; }
        public List<EvolucionPunto> getPuntos() { return puntos; }
    }

    public static class ComparacionUbicacionResponse {
        private Long atletaId;
        private String atletaNombre;
        private Double promedioNacional;
        private Long conteoNacional;
        private Double promedioInternacional;
        private Long conteoInternacional;

        public ComparacionUbicacionResponse(Long atletaId, String atletaNombre,
                                            Double promedioNacional, Long conteoNacional,
                                            Double promedioInternacional, Long conteoInternacional) {
            this.atletaId = atletaId;
            this.atletaNombre = atletaNombre;
            this.promedioNacional = promedioNacional;
            this.conteoNacional = conteoNacional;
            this.promedioInternacional = promedioInternacional;
            this.conteoInternacional = conteoInternacional;
        }
        public Long getAtletaId() { return atletaId; }
        public String getAtletaNombre() { return atletaNombre; }
        public Double getPromedioNacional() { return promedioNacional; }
        public Long getConteoNacional() { return conteoNacional; }
        public Double getPromedioInternacional() { return promedioInternacional; }
        public Long getConteoInternacional() { return conteoInternacional; }
    }
}
