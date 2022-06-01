package bo.gob.bja.pbja;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.testng.annotations.BeforeClass;

import bo.gob.bja.pbja.entities.Causa;
import bo.gob.bja.pbja.entities.TipoFamilia;
import bo.gob.bja.pbja.services.ICausaService;
import bo.gob.bja.pbja.services.IDetalleCausaService;

import static org.testng.Assert.*;


@SpringBootTest(classes=PbjaApplication.class)
public class IntegracionTestCausa extends AbstractTestNGSpringContextTests{
	
		

	@Test
	public void contextLoads() throws Exception {
		
	
				
	}

	

}
