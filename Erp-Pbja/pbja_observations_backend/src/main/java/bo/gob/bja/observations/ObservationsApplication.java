package bo.gob.bja.observations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
 
@SpringBootApplication
@EnableResourceServer
public class ObservationsApplication{
	
	public static void main(String[] args) {
		SpringApplication springApp = new SpringApplication(ObservationsApplication.class);
		   //springApp.setAdditionalProfiles("dev");
		   //springApp.setAdditionalProfiles("pre");
		   //springApp.setAdditionalProfiles("prod");
		   springApp.run(args);		  
	}
}
