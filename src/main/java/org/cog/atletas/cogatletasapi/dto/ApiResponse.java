package org.cog.atletas.cogatletasapi.dto;

import java.time.OffsetDateTime;

public class ApiResponse {
    private String status;
    private String message;
    private String timestamp;

    public ApiResponse(String status, String message, String timestamp) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;

        //POSIBLES MENSAJES A ERRORES
    }

    public static ApiResponse success(String message) {
        return new ApiResponse("success", message, OffsetDateTime.now().toString());
    }

    public static ApiResponse error(String message) {
        return new ApiResponse("error", message, OffsetDateTime.now().toString());
    }

    // GETTERS DE LAS RESPUESTAS DEL API

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }
}
