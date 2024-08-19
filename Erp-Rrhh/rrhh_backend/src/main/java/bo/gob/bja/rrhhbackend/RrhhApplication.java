package bo.gob.bja.rrhhbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;

@SpringBootApplication
@EnableResourceServer
@EnableScheduling
public class RrhhApplication {

	public static void main(String[] args) {
		
		SpringApplication springApp = new SpringApplication(RrhhApplication.class);
		//springApp.setAdditionalProfiles("dev");
		//springApp.setAdditionalProfiles("pre");
		//springApp.setAdditionalProfiles("prod");
		springApp.run(args);

	}

}
