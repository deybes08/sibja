package bo.gob.bja.cronograma;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
 
@SpringBootApplication
@EnableResourceServer
public class CronogramaApplication{

	public static void main(String[] args) {
		
		SpringApplication springApp = new SpringApplication(CronogramaApplication.class);
		//springApp.setAdditionalProfiles("dev");
		//springApp.setAdditionalProfiles("pre");
		//springApp.setAdditionalProfiles("prod");
		springApp.run(args);
	}

}
