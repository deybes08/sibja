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
import bo.gob.bja.pbja.entities.DetalleCausa;

import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.SuspencionSubsidio;
import bo.gob.bja.pbja.entities.TipoFamilia;
import bo.gob.bja.pbja.services.ICausaService;
import bo.gob.bja.pbja.services.IDetalleCausaService;
import bo.gob.bja.pbja.services.ISuspencionSubsidioService;
import bo.gob.bja.pbja.services.ITipoFamiliaService;
import bo.gob.bja.suppv22.PbjaApplication;

import static org.testng.Assert.*;

import java.time.LocalDate;


@SpringBootTest(classes=PbjaApplication.class)
public class UnitariasTest extends AbstractTestNGSpringContextTests{
	
	// @Autowired	
	// private WebApplicationContext webApplicationContext;
	
	// private MockMvc mockMvc;
	
	// @Autowired
    // private ITipoFamiliaService tipoFamiliaService;

	// @Autowired
    // private IDetalleCausaService detalleCausaService;

	// @Autowired
    // private ISuspencionSubsidioService suspencionSubsidioService;

	// @Autowired
    // private ICausaService causaService;

	// @BeforeClass
	// public void setup()
	// {
	// 	mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	// }
	
	// @Test
	// public void contextLoads() throws Exception {
		
	// 	TipoFamilia tf=new TipoFamilia();
	// 	tf.setDescripcionTipoFamilia("familia");
	// 	tf.setEstado(true);
	// 	tipoFamiliaService.save(tf);
		
	// 	Long id=tf.getIdTipoFamilia();
	// 	String descripcion=tf.getDescripcionTipoFamilia();	
	// 	System.out.println("Tipo familia id "+id);
	// 	assertTrue(descripcion!=null);

	// 	tf=tipoFamiliaService.findById(id);
	// 	System.out.println("buscar por id "+tf);
	// 	assertNotNull(tf);
	// 	assertEquals(id,tf.getIdTipoFamilia());
	// 	assertEquals("familia",tf.getDescripcionTipoFamilia());
				
	// }

	// @Test
	// public void unitariaTestCausa() throws Exception {
		
	// 	Causa c=new Causa();
	// 	c.setDescripcion("OTROS");
	// 	c.setEstado(true);
	// 	causaService.save(c);
		
		
	// 	Long id=c.getIdParametrica();
	// 	String descripcionCausa=c.getDescripcion();	
	// 	System.out.println("Causa id "+id);
	// 	assertTrue(descripcionCausa!=null);

	// 	c=causaService.findById(id);
	// 	System.out.println("buscar por id "+c);
	// 	assertNotNull(c);
	// 	assertEquals(id,c.getIdParametrica());
	// 	assertEquals("OTROS",c.getDescripcion());
				
	// }

	// @Test
	// public void unitariaTestDetalle() throws Exception {
	// 	Causa c=new Causa();
	// 	c=causaService.findById(7L);
	// 	Subsidio s=new Subsidio();
	// 	s=null;
	
	// 	SuspencionSubsidio ss=new SuspencionSubsidio();
	// 	ss.setComprobanteCausal("comprobante3");
	// 	LocalDate fecha = LocalDate.now();
	// 	ss.setFechaSuspencion(fecha);
	// 	ss.setSubsidio(s);
	// 	suspencionSubsidioService.save(ss);

	// 	DetalleCausa dc=new DetalleCausa();
	// 	dc.setCausa(c);
	// 	dc.setSuspencionSubsidio(ss);
	// 	detalleCausaService.save(dc);
		
	// 	Long id=dc.getIdDetalleCausa();
	// 	Causa ca=dc.getCausa();	
	// 	System.out.println("DetalleCausa id "+id);
	// 	assertNotNull(ca);

	// 	DetalleCausa dc1=new DetalleCausa();
	// 	dc1=detalleCausaService.findById(id);
	// 	System.out.println("buscar por id "+dc1.getIdDetalleCausa());
	// 	assertNotNull(dc1);
	// 	assertEquals(id,dc1.getIdDetalleCausa());
								
	// }
		
}
