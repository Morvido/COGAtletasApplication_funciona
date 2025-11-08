package org.cog.atletas.cogatletasapi.health;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
public class HealthController {

    // EL HEALTH EN ESTE PROYECTO FUE CREADO CON EL MOTIVO DE SOLUCIONAR
    //ERRORES DE IMPLEMENTACION CON MAVEN Y DE INCOMPATIBILIDAD DE JAVA
    // CON LA API YA QUE USE JAVA 21 ORACLE Y SPRING BOOT 3.5.7 (LA MÁS ACTUALIZADA)


    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(new HealthResponse("OK", OffsetDateTime.now().toString(), "cog-atletas-api"));
    }
}
