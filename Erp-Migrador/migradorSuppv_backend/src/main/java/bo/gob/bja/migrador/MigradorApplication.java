package bo.gob.bja.migrador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
 
@SpringBootApplication
@EnableResourceServer
public class MigradorApplication{
	
	public static void main(String[] args) {
		SpringApplication springApp = new SpringApplication(MigradorApplication.class);
		   //springApp.setAdditionalProfiles("dev");
		   //springApp.setAdditionalProfiles("pre");
		   //springApp.setAdditionalProfiles("prod");
		   springApp.run(args);		  
	}
}
