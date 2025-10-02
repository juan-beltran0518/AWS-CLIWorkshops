package edu.co.arep.accessing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AccessingApplication {

	private static final Logger log = LoggerFactory.getLogger(AccessingApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(AccessingApplication.class, args);
	}

	/**
	 * Bean que se ejecuta al iniciar la aplicación para insertar datos de prueba
	 * y realizar consultas de demostración
	 */
	@Bean
	public CommandLineRunner demo(CustomerRepository repository) {
		return (args) -> {
			// Guardar algunos clientes de prueba con nombres colombianos
			log.info("Guardando clientes colombianos de prueba...");
			repository.save(new Customer("Carlos", "Rodriguez"));
			repository.save(new Customer("Maria", "Gonzalez"));
			repository.save(new Customer("Andres", "Rodriguez"));
			repository.save(new Customer("Lucia", "Martinez"));
			repository.save(new Customer("Sebastian", "Vargas"));
			repository.save(new Customer("Camila", "Torres"));
			repository.save(new Customer("Diego", "Morales"));

			// Buscar todos los clientes
			log.info("=== TODOS LOS CLIENTES REGISTRADOS ===");
			repository.findAll().forEach(customer -> {
				log.info("→ " + customer.toString());
			});
			log.info("");

			// Buscar un cliente específico por ID
			Customer customer = repository.findById(1L)
				.orElse(null);
			if (customer != null) {
				log.info("=== BÚSQUEDA POR ID (Cliente #1) ===");
				log.info("→ " + customer.toString());
				log.info("");
			}

			// Buscar clientes por nombre
			log.info("=== BÚSQUEDA POR NOMBRE: 'Sebastian' ===");
			repository.findByFirstName("Sebastian").forEach(cliente -> {
				log.info("→ " + cliente.toString());
			});
			log.info("");

			// Buscar clientes por apellido Rodriguez
			log.info("=== BÚSQUEDA POR APELLIDO: 'Rodriguez' ===");
			repository.findByLastName("Rodriguez").forEach(cliente -> {
				log.info("→ " + cliente.toString());
			});
			log.info("");

			// Buscar clientes que contengan 'ar' en el nombre
			log.info("=== BÚSQUEDA PARCIAL: nombres que contengan 'ar' ===");
			repository.findByFirstNameContainingIgnoreCase("ar").forEach(cliente -> {
				log.info("→ " + cliente.toString());
			});
			log.info("");

			// Estadísticas finales
			long totalCustomers = repository.count();
			log.info("=== ESTADÍSTICAS FINALES ===");
			log.info("→ Total de clientes registrados: " + totalCustomers);
			log.info("→ Base de datos H2 funcionando correctamente!");
			log.info("→ Accede a http://localhost:8080/h2-console para ver la BD");
			log.info("=== FIN DEL DEMO ===");
		};
	}
}
