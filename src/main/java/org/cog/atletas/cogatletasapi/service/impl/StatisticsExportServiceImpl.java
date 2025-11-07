package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.stats.*;
import org.cog.atletas.cogatletasapi.service.StatisticsExportService;
import org.cog.atletas.cogatletasapi.service.StatisticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StatisticsExportServiceImpl implements StatisticsExportService {

    private final StatisticsService stats;

    public StatisticsExportServiceImpl(StatisticsService stats) {
        this.stats = stats;
    }

    @Override
    public String generalAsCsv(LocalDate from, LocalDate to) {
        GeneralStatsResponse r = stats.general(from, to);
        String header = "from,to,totalAtletas,totalEntrenamientos,nacionales,internacionales,promedioValorNumerico,mejorMarcaMayor,mejorMarcaMenor\n";
        String line = String.join(",",
                csv(r.getFrom()), csv(r.getTo()),
                csv(r.getTotalAtletas()),
                csv(r.getTotalEntrenamientos()),
                csv(r.getEntrenamientosNacionales()),
                csv(r.getEntrenamientosInternacionales()),
                csv(r.getPromedioValorNumerico()),
                csv(r.getMejorMarcaMayor()),
                csv(r.getMejorMarcaMenor())
        );
        return header + line + "\n";
    }

    @Override
    public String athleteAsCsv(Long atletaId, LocalDate from, LocalDate to) {
        AthleteStatsResponse r = stats.porAtleta(atletaId, from, to);
        String header = "atletaId,atletaNombre,disciplina,from,to,totalEntrenamientos,promedioValorNumerico,mejorMarcaMayor,mejorMarcaMenor\n";
        String line = String.join(",",
                csv(r.getAtletaId()), csv(r.getAtletaNombre()), csv(r.getDisciplina()),
                csv(from), csv(to),
                csv(r.getTotalEntrenamientos()),
                csv(r.getPromedioValorNumerico()),
                csv(r.getMejorMarcaMayor()),
                csv(r.getMejorMarcaMenor())
        );
        return header + line + "\n";
    }

    @Override
    public String evolutionAsCsv(Long atletaId, LocalDate from, LocalDate to) {
        List<MonthlyPoint> list = stats.evolucionMensual(atletaId, from, to);
        StringBuilder sb = new StringBuilder();
        sb.append("atletaId,from,to,yearMonth,entrenamientos,promedioValorNumerico,bestMayor,bestMenor\n");
        for (MonthlyPoint p : list) {
            sb.append(String.join(",",
                    csv(atletaId), csv(from), csv(to),
                    csv(p.getYearMonth()),
                    csv(p.getEntrenamientos()),
                    csv(p.getPromedioValorNumerico()),
                    csv(p.getBestMayor()),
                    csv(p.getBestMenor())
            )).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String nationalVsInternationalAsCsv(Long atletaId, LocalDate from, LocalDate to) {
        NationalInternationalResponse r = stats.nacionalVsInternacional(atletaId, from, to);
        String header = "atletaId,from,to,nacionales,internacionales,promedioNacional,promedioInternacional\n";
        String line = String.join(",",
                csv(atletaId), csv(from), csv(to),
                csv(r.getNacionales()),
                csv(r.getInternacionales()),
                csv(r.getPromedioNacional()),
                csv(r.getPromedioInternacional())
        );
        return header + line + "\n";
    }

    @Override
    public String byDisciplineAsCsv(LocalDate from, LocalDate to) {
        List<DisciplineStatsResponse> list = stats.porDisciplina(from, to);
        StringBuilder sb = new StringBuilder();
        sb.append("from,to,disciplina,entrenamientos,promedioValorNumerico,mejorMarcaMayor,mejorMarcaMenor\n");
        for (DisciplineStatsResponse r : list) {
            sb.append(String.join(",",
                    csv(from), csv(to),
                    csv(r.getDisciplina()),
                    csv(r.getEntrenamientos()),
                    csv(r.getPromedioValorNumerico()),
                    csv(r.getMejorMarcaMayor()),
                    csv(r.getMejorMarcaMenor())
            )).append("\n");
        }
        return sb.toString();
    }

    // ---- Helpers CSV ----
    private String csv(Object val) {
        if (val == null) return "";
        String s = String.valueOf(val);
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            s = s.replace("\"", "\"\"");
            return "\"" + s + "\"";
        }
        return s;
    }
}
