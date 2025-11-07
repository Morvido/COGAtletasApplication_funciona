package org.cog.atletas.cogatletasapi.service.impl;

import org.cog.atletas.cogatletasapi.dto.AthleteRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingRequest;
import org.cog.atletas.cogatletasapi.dto.TrainingResponse;
import org.cog.atletas.cogatletasapi.entity.Athlete;
import org.cog.atletas.cogatletasapi.entity.Training;
import org.cog.atletas.cogatletasapi.repository.AthleteRepository;
import org.cog.atletas.cogatletasapi.repository.TrainingRepository;
import org.cog.atletas.cogatletasapi.service.AthleteService;
import org.cog.atletas.cogatletasapi.service.DataExchangeService;
import org.cog.atletas.cogatletasapi.service.TrainingService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataExchangeServiceImpl implements DataExchangeService {

    private final AthleteRepository athleteRepository;
    private final TrainingRepository trainingRepository;
    private final AthleteService athleteService;
    private final TrainingService trainingService;

    public DataExchangeServiceImpl(AthleteRepository athleteRepository,
                                   TrainingRepository trainingRepository,
                                   AthleteService athleteService,
                                   TrainingService trainingService) {
        this.athleteRepository = athleteRepository;
        this.trainingRepository = trainingRepository;
        this.athleteService = athleteService;
        this.trainingService = trainingService;
    }

    // ---------- JSON EXPORT ----------

    @Override
    public List<AthleteRequest> exportAthletesAsJson() {
        return athleteRepository.findAll().stream().map(this::toAthleteRequest).toList();
    }

    @Override
    public List<TrainingResponse> exportTrainingsAsJson(Long athleteId, YearMonth ym) {
        List<Training> list;
        if (athleteId != null && ym != null) {
            LocalDate from = ym.atDay(1), to = ym.atEndOfMonth();
            list = trainingRepository.findByAtleta_IdAndFechaBetween(athleteId, from, to);
        } else if (athleteId != null) {
            list = trainingRepository.findByAtleta_Id(athleteId);
        } else if (ym != null) {
            LocalDate from = ym.atDay(1), to = ym.atEndOfMonth();
            list = trainingRepository.findByFechaBetween(from, to);
        } else {
            list = trainingRepository.findAll();
        }
        return list.stream().map(this::toTrainingResponse).toList();
    }

    // ---------- JSON IMPORT ----------

    @Override
    public int importAthletesFromJson(List<AthleteRequest> atletas) {
        int ok = 0;
        for (AthleteRequest a : atletas) {
            try {
                athleteService.crear(a);
                ok++;
            } catch (Exception ignore) {
                // dejamos pasar, contaríamos los válidos
            }
        }
        return ok;
    }

    @Override
    public int importTrainingsFromJson(List<TrainingRequest> entrenos) {
        int ok = 0;
        for (TrainingRequest t : entrenos) {
            try {
                trainingService.crear(t);
                ok++;
            } catch (Exception ignore) {
            }
        }
        return ok;
    }

    // ---------- CSV EXPORT ----------

    @Override
    public String exportAthletesAsCsv() {
        String header = "id,nombreCompleto,edad,disciplina,departamento,nacionalidad,fechaIngreso\n";
        String body = athleteRepository.findAll().stream()
                .map(a -> String.join(",",
                        csv(a.getId()),
                        csv(a.getNombreCompleto()),
                        csv(a.getEdad()),
                        csv(a.getDisciplina()),
                        csv(a.getDepartamento()),
                        csv(a.getNacionalidad()),
                        csv(a.getFechaIngreso())
                ))
                .collect(Collectors.joining("\n"));
        return header + body + "\n";
    }

    @Override
    public String exportTrainingsAsCsv(Long athleteId, YearMonth ym) {
        List<Training> list;
        if (athleteId != null && ym != null) {
            LocalDate from = ym.atDay(1), to = ym.atEndOfMonth();
            list = trainingRepository.findByAtleta_IdAndFechaBetween(athleteId, from, to);
        } else if (athleteId != null) {
            list = trainingRepository.findByAtleta_Id(athleteId);
        } else if (ym != null) {
            LocalDate from = ym.atDay(1), to = ym.atEndOfMonth();
            list = trainingRepository.findByFechaBetween(from, to);
        } else {
            list = trainingRepository.findAll();
        }

        String header = "id,fecha,tipo,valorRendimiento,valorNumerico,metrica,ubicacion,pais,atletaId,atletaNombre\n";
        String body = list.stream()
                .map(t -> String.join(",",
                        csv(t.getId()),
                        csv(t.getFecha()),
                        csv(t.getTipo()),
                        csv(t.getValorRendimiento()),
                        csv(t.getValorNumerico()),
                        csv(t.getMetrica() != null ? t.getMetrica().name() : null),
                        csv(t.getUbicacion()),
                        csv(t.getPais()),
                        csv(t.getAtleta() != null ? t.getAtleta().getId() : null),
                        csv(t.getAtleta() != null ? t.getAtleta().getNombreCompleto() : null)
                ))
                .collect(Collectors.joining("\n"));
        return header + body + "\n";
    }

    // ---------- CSV IMPORT (parser sencillo) ----------

    @Override
    public int importAthletesFromCsv(String csv) {
        List<AthleteRequest> batch = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        if (lines.length <= 1) return 0; // solo header

        // header esperado:
        // nombreCompleto,edad,disciplina,departamento,nacionalidad,fechaIngreso
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty()) continue;
            String[] c = parseCsvLine(line, 6); // sin id en import
            AthleteRequest r = new AthleteRequest();
            r.setNombreCompleto(c[0]);
            r.setEdad(Integer.valueOf(c[1]));
            r.setDisciplina(c[2]);
            r.setDepartamento(c[3]);
            r.setNacionalidad(c[4]);
            r.setFechaIngreso(LocalDate.parse(c[5]));
            batch.add(r);
        }
        return importAthletesFromJson(batch);
    }

    @Override
    public int importTrainingsFromCsv(String csv) {
        List<TrainingRequest> batch = new ArrayList<>();
        String[] lines = csv.split("\\r?\\n");
        if (lines.length <= 1) return 0;

        // header esperado:
        // fecha,tipo,valorRendimiento,valorNumerico,metrica,ubicacion,pais,atletaId
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty()) continue;
            String[] c = parseCsvLine(line, 8);
            TrainingRequest r = new TrainingRequest();
            r.setFecha(LocalDate.parse(c[0]));
            r.setTipo(c[1]);
            r.setValorRendimiento(c[2]);
            r.setValorNumerico(c[3].isBlank() ? null : Double.valueOf(c[3]));
            r.setMetrica(c[4].isBlank() ? null : c[4]); // MAYOR_MEJOR | MENOR_MEJOR
            r.setUbicacion(c[5]);
            r.setPais(c[6]);
            r.setAtletaId(Long.valueOf(c[7]));
            batch.add(r);
        }
        return importTrainingsFromJson(batch);
    }

    // ---------- Helpers ----------

    private AthleteRequest toAthleteRequest(Athlete a) {
        AthleteRequest r = new AthleteRequest();
        r.setNombreCompleto(a.getNombreCompleto());
        r.setEdad(a.getEdad());
        r.setDisciplina(a.getDisciplina());
        r.setDepartamento(a.getDepartamento());
        r.setNacionalidad(a.getNacionalidad());
        r.setFechaIngreso(a.getFechaIngreso());
        return r;
    }

    private TrainingResponse toTrainingResponse(Training t) {
        return new TrainingResponse(
                t.getId(), t.getFecha(), t.getTipo(), t.getValorRendimiento(),
                t.getValorNumerico(), t.getUbicacion(), t.getPais(),
                t.getAtleta() != null ? t.getAtleta().getId() : null,
                t.getAtleta() != null ? t.getAtleta().getNombreCompleto() : null
        );
    }

    // CSV safe cell (envolver entre comillas y escapar comillas internas)
    private String csv(Object val) {
        if (val == null) return "";
        String s = String.valueOf(val);
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            s = s.replace("\"", "\"\"");
            return "\"" + s + "\"";
        }
        return s;
    }

    // Parser CSV básico (no cubre 100% de casos complejos; suficiente para nuestro formato)
    private String[] parseCsvLine(String line, int expectedCols) {
        List<String> out = new ArrayList<>(expectedCols);
        StringBuilder cur = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '\"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '\"') {
                    cur.append('\"'); // escapada
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                out.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(ch);
            }
        }
        out.add(cur.toString());

        while (out.size() < expectedCols) out.add("");
        return out.toArray(new String[0]);
    }
}
