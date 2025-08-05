package ve.com.seguroscaracas.curso.basico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude={DataSourceAutoConfiguration.class, SecurityAutoConfiguration.class,})
public class BasicoApplication {
	public static void main(String[] args) {
		SpringApplication.run(BasicoApplication.class, args);
	}
}
