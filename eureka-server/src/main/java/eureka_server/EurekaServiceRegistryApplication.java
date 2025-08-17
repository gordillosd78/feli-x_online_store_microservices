package eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Servidor de registro y descubrimiento de servicios usando Netflix Eureka.
 *
 * Este servicio actúa como un registro centralizado donde todos los microservicios
 * se registran y pueden descubrir otros servicios.
 *
 * Características principales:
 * - Dashboard web en http://localhost:8761
 * - Auto-registro de servicios
 * - Health checks automáticos
 * - Balanceo de carga automático
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServiceRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServiceRegistryApplication.class, args);

		java.lang.System.out.println("=================================");
		System.out.println("🚀 Eureka Server iniciado!");
		System.out.println("📊 Dashboard: http://localhost:8761");
		System.out.println("=================================");
	}
}
