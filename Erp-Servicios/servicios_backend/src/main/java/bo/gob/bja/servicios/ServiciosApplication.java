package bo.gob.bja.servicios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiciosApplication {

	public static void main(String[] args) {
		
		SpringApplication springApp = new SpringApplication(ServiciosApplication.class);
		springApp.setAdditionalProfiles("dev");
		//springApp.setAdditionalProfiles("pre");
		//springApp.setAdditionalProfiles("prod");
		springApp.run(args);
	}

}
