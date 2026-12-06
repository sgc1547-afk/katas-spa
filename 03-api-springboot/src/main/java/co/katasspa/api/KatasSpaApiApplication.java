package co.katasspa.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API REST de Katas Spa.
 * Ejecutar y abrir http://localhost:8081/api/servicios
 *
 * @author Juan Sebastian Garzon Martinez
 */
@SpringBootApplication
public class KatasSpaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(KatasSpaApiApplication.class, args);
    }
}
