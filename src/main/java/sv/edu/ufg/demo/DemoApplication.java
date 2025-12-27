package sv.edu.ufg.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// La anotación @SpringBootApplication combina varias anotaciones en una sola:
// - @Configuration: Indica que esta clase sirve como fuente de definiciones de beans para el contexto de la aplicación.
// - @EnableAutoConfiguration: Habilita la configuración automática de Spring Boot, permitiendo que la aplicación se configure automáticamente en función de las dependencias añadidas al classpath.
// - @ComponentScan: Escanea el paquete actual y sus subpaquetes en busca de componentes de Spring como controladores, servicios, repositorios, etc.

@SpringBootApplication
public class DemoApplication {
	// Método principal de la aplicación Spring Boot.
	public static void main(String[] args) {
		// SpringApplication.run() inicia la aplicación Spring Boot.
		// Toma dos argumentos: la clase principal (esta misma clase) y los argumentos de la línea de comandos (si los hay).
		SpringApplication.run(DemoApplication.class, args);
	}

}
