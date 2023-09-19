package bo.gob.bja.pbjaGerencial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
 
@SpringBootApplication
@EnableResourceServer
public class PbjaGerencialApplication{

	public static void main(String[] args) {
		
		SpringApplication springApp = new SpringApplication(PbjaGerencialApplication.class);
		   //springApp.setAdditionalProfiles("dev");
		   //springApp.setAdditionalProfiles("pre");
		   //springApp.setAdditionalProfiles("prod"); 
		   springApp.run(args);
		   
	}

}
