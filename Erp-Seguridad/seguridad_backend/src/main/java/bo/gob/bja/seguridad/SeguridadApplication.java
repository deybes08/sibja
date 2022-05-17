package bo.gob.bja.seguridad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SeguridadApplication {

	public static void main(String[] args) {
		
		SpringApplication springApp = new SpringApplication(SeguridadApplication.class);
		   //springApp.setAdditionalProfiles("dev");
		   //springApp.setAdditionalProfiles("pre");
		   //springApp.setAdditionalProfiles("prod");
		   springApp.run(args);
		
	//	SpringApplication.run(SsoServerApplication.class, args);
	}

}
