package bo.gob.pbja.bancarizacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
 
@SpringBootApplication
@EnableResourceServer
public class bancarizacionApplication{

	public static void main(String[] args) {
		SpringApplication.run(bancarizacionApplication.class, args);
	}

}
