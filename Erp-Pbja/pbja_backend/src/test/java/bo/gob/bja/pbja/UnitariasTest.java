package bo.gob.bja.pbja;

import javax.persistence.Column;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.testng.annotations.BeforeClass;

import bo.gob.bja.pbja.entities.TipoFamilia;
import bo.gob.bja.pbja.services.ITipoFamiliaService;

import static org.testng.Assert.*;


@SpringBootTest(classes=PbjaApplication.class)
public class UnitariasTest extends AbstractTestNGSpringContextTests{
	
	@Autowired	
	private WebApplicationContext webApplicationContext;
	
	private MockMvc mockMvc;
	
	@Autowired
    private ITipoFamiliaService tipoFamiliaService;
	
	@BeforeClass
	public void setup()
	{
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}
	
	/*
	private Long IdTipoFamilia;
    @Column(name = "descripcion_tipo_familia")
    private String descripcionTipoFamilia;
    private Boolean estado;
	*/

	@Test
	public void contextLoads() throws Exception {
		
		TipoFamilia tf=new TipoFamilia();
		tf.setDescripcionTipoFamilia("familia");
		tf.setEstado(true);
		tipoFamiliaService.save(tf);
		
		Long id=tf.getIdTipoFamilia();
		String descripcion=tf.getDescripcionTipoFamilia();	
		System.out.println("Tipo familia id "+id);
		assertTrue(descripcion!=null);


		tf=tipoFamiliaService.findById(id);
		System.out.println("buscar por id "+tf);
		assertNotNull(tf);
		assertEquals(id,tf.getIdTipoFamilia());
		assertEquals("familia",tf.getDescripcionTipoFamilia());
 
		   //assertNull(tf);

		
		
	}

}
