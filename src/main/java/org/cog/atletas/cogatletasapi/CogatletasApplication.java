package org.cog.atletas.cogatletasapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CogatletasApplication {

    public static void main(String[] args) {
        SpringApplication.run(CogatletasApplication.class, args);
    }

}

// ESTE ES EL PAQUETE PRINCIPAL DEL PROYECTO EL MAIN
// DONDE SE EJECUTARA EL CODIGO

//PROYECTO CON CONEXION A MARIADB Y USA EL PUERTO 8085
// SINO SE USA MARIADB ESTE PROYECTO NO FUNCIONA