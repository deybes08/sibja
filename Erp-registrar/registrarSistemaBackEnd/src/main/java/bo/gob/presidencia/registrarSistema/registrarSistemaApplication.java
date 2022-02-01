package bo.gob.presidencia.registrarSistema;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
 
@SpringBootApplication
@EnableResourceServer
public class registrarSistemaApplication{

	public static void main(String[] args) {
		SpringApplication.run(registrarSistemaApplication.class, args);
	}

}
