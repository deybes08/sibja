package bo.gob.bja.pbja;

import org.hamcrest.core.IsNot;
import org.mockito.internal.matchers.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.isNotNull;

import bo.gob.bja.pbja.entities.Causa;
import bo.gob.bja.pbja.entities.DetalleCausa;
import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.SuspencionSubsidio;
import bo.gob.bja.pbja.services.ICausaService;
import bo.gob.bja.pbja.services.IDetalleCausaService;
import bo.gob.bja.pbja.services.ISubsidioService;
import bo.gob.bja.pbja.services.ISuspencionSubsidioService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;

@SpringBootTest(classes=PbjaApplication.class)
public class IntegracionTest extends AbstractTestNGSpringContextTests{

	
	@Autowired	
	private WebApplicationContext webApplicationContext;

	@Autowired
    private ISuspencionSubsidioService suspencionSubsidioService;

	@Autowired
    private ICausaService causaService;

	private MockMvc mockMvc;

	@Autowired
    private IDetalleCausaService detalleCausaService;

	@Autowired
    private ISubsidioService subsidioService;

	@BeforeClass
	public void setup()
	{
		mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
	}

	/*******************************DetalleCausa****************************/
	
	@Test
	public void indexDetalleCausa() throws Exception {
		mockMvc.perform(get("/api/detalleCausa")).andExpect(status().isOk())
		.andExpect(jsonPath("$.size()", greaterThan(0)));

	}

	@Test
	public void showDetalleCausa() throws Exception {
			
	Causa c=new Causa();
	c=causaService.findById(7L);
	Subsidio s=new Subsidio();
	s=null;
	
	SuspencionSubsidio ss=new SuspencionSubsidio();
	ss.setComprobanteCausal("comprobante3");
	LocalDate fecha = LocalDate.now();
	ss.setFechaSuspencion(fecha);
	ss.setSubsidio(s);
	suspencionSubsidioService.save(ss);

	DetalleCausa dc=new DetalleCausa();
	dc.setCausa(c);
	dc.setSuspencionSubsidio(ss);
	detalleCausaService.save(dc);

	Long id=dc.getIdDetalleCausa();	
	
	mockMvc.perform(get("/api/detalleCausa/"+id)).andExpect(status().isOk())
	.andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
	.andDo(MockMvcResultHandlers.print());

	}

	@Test
	public void createDetalleCausa() throws Exception {
	Causa c=new Causa();
	c=causaService.findById(7L);
		
	Subsidio s=new Subsidio();s=null;
	SuspencionSubsidio ss=new SuspencionSubsidio();
	ss=suspencionSubsidioService.findById(7L);
		
	DetalleCausa dc=new DetalleCausa();
	dc.setCausa(c);
	dc.setSuspencionSubsidio(ss);
	
	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	

	mockMvc.perform(
					post("/api/detalleCausa")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(om.writeValueAsString(dc))
					)
					//.andExpect(status().isOk())
					//.andExpect(jsonPath("$.causa*", isEmptyOrNullString()))
					.andExpect(MockMvcResultMatchers.status().isCreated()) //201 400
					.andDo(MockMvcResultHandlers.print());
	}

	@Test
	public void updateDetalleCausa() throws Exception {
	Causa c=new Causa();
	c.setDescripcionCausa("OTROS4");
	c.setEstado(true);
	causaService.save(c);
	Subsidio s=new Subsidio();s=null;

	SuspencionSubsidio ss=new SuspencionSubsidio();
	ss.setComprobanteCausal("comprobante4");
	LocalDate fecha = LocalDate.now();
	ss.setFechaSuspencion(fecha);
	ss.setSubsidio(s);
	suspencionSubsidioService.save(ss);
		
	DetalleCausa dc=new DetalleCausa();
	dc.setCausa(c);
	dc.setSuspencionSubsidio(ss);
	detalleCausaService.save(dc);
	Long id=dc.getIdDetalleCausa();

	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	
	Causa c1=new Causa();
	c1=causaService.findById(7L);

	dc.setCausa(c1);	
	
	mockMvc.perform(
					put("/api/detalleCausa/"+id)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(om.writeValueAsString(dc))
					)
					.andExpect(MockMvcResultMatchers.status().isCreated()) //201 400
					.andDo(MockMvcResultHandlers.print());
	}

	@Test
	public void deleteDetalleCausa() throws Exception {
	

	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	
	Long id=7L;	
	
	mockMvc.perform(
					delete("/api/detalleCausa/"+id)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					)
					.andExpect(status().isOk())
					.andDo(MockMvcResultHandlers.print());
	}

	/*********************SuspencionSubsidio*************************/

	@Test
	public void indexSuspencionSubsidio() throws Exception {
	
	mockMvc.perform(get("/api/suspencionSubsidio")).andExpect(status().isOk())
	.andExpect(jsonPath("$.size()", greaterThan(0)))//;
	.andDo(MockMvcResultHandlers.print());

	}

	@Test
	public void showSuspencionSubsidio() throws Exception {
			
	Subsidio s=new Subsidio();s=null;
	SuspencionSubsidio ss=new SuspencionSubsidio();
	ss.setComprobanteCausal("comprobante5");
	LocalDate fecha = LocalDate.now();
	ss.setFechaSuspencion(fecha);
	ss.setSubsidio(s);
	suspencionSubsidioService.save(ss);

	
	Long id=ss.getIdSuspencionSubsidio();	
	
	mockMvc.perform(get("/api/suspencionSubsidio/"+id)).andExpect(status().isOk())
	.andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
	.andDo(MockMvcResultHandlers.print());

	}

	@Test
	public void createSuspencionSubsidio() throws Exception {
		
	Subsidio s=new Subsidio();s=null;
	SuspencionSubsidio ss=new SuspencionSubsidio();
	ss.setComprobanteCausal("comprobante6");
	LocalDate fecha = LocalDate.now();
	ss.setFechaSuspencion(fecha);
	ss.setSubsidio(s);
	
	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	
	mockMvc.perform(
					post("/api/suspencionSubsidio")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(om.writeValueAsString(ss))
					)
					.andExpect(MockMvcResultMatchers.status().isCreated()) //201 400
					.andDo(MockMvcResultHandlers.print());
	}

	@Test
	public void updateSuspencionSubsidio() throws Exception {
	
	Subsidio s=new Subsidio();s=null;
	SuspencionSubsidio ss=new SuspencionSubsidio();
	ss.setComprobanteCausal("comprobante4");
	LocalDate fecha = LocalDate.now();
	ss.setFechaSuspencion(fecha);
	ss.setSubsidio(s);
	suspencionSubsidioService.save(ss);
	Long id=ss.getIdSuspencionSubsidio();

	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	ss.setComprobanteCausal("comprobanteCausal_mod");	
	mockMvc.perform(
					put("/api/suspencionSubsidio/"+id)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(om.writeValueAsString(ss))
					)
					.andExpect(MockMvcResultMatchers.status().isCreated())
					.andDo(MockMvcResultHandlers.print());
	}

	@Test
	public void deleteSuspencionSubsidio() throws Exception {
	
	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	
	Long id=6L;	
	
	mockMvc.perform(
					delete("/api/suspencionSubsidio/"+id)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					)
					.andExpect(status().isOk())
					.andDo(MockMvcResultHandlers.print());
	}

	/*********************Subsidio*************************/

	@Test
	public void indexSubsidio() throws Exception {
	
	Subsidio s=new Subsidio();
	s.setCorresponsabilidadMadre(null);
	s.setEstado(true);
	LocalDate fechac = LocalDate.now();
	LocalDate fechah = LocalDate.now();
	s.setFechaConclusion(fechac);
	s.setFechaHabilitacion(fechah);
    subsidioService.save(s);

	mockMvc.perform(get("/api/subsidio")).andExpect(status().isOk())
	.andExpect(jsonPath("$.size()", greaterThan(0)))//;
	.andDo(MockMvcResultHandlers.print());

	}

	@Test
	public void showSubsidio() throws Exception {
			
	Subsidio s=new Subsidio();
	s.setCorresponsabilidadMadre(null);
	s.setEstado(true);
	LocalDate fechac = LocalDate.now();
	LocalDate fechah = LocalDate.now();
	s.setFechaConclusion(fechac);
	s.setFechaHabilitacion(fechah);
	subsidioService.save(s);
	Long id=s.getIdSubsidio();	
	
	mockMvc.perform(get("/api/subsidio/"+id)).andExpect(status().isOk())
	.andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
	.andExpect(jsonPath("$.fechaHabilitacion", notNullValue()))
	.andDo(MockMvcResultHandlers.print());

	}

	@Test
	public void createSubsidio() throws Exception {
	Subsidio s=new Subsidio();
	s.setCorresponsabilidadMadre(null);
	s.setEstado(true);
	LocalDate fechac = LocalDate.now();
	LocalDate fechah = LocalDate.now();
	s.setFechaConclusion(fechac);
	s.setFechaHabilitacion(fechah);	
		
	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	
	mockMvc.perform(
					post("/api/subsidio")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(om.writeValueAsString(s))
					)
					.andExpect(MockMvcResultMatchers.status().isCreated())
					.andExpect(jsonPath("$.subsidio.fechaHabilitacion", notNullValue())) //201 400
					.andDo(MockMvcResultHandlers.print());
	
	//Long id=s.getIdSubsidio();
	//String FechaHabilitacion=s.getFechaHabilitacion().toString();
	//System.out.println("Subsidio id "+id);
	//assertTrue("Fecha existe",FechaHabilitacion!=null);
	
	//Subsidio s1=new Subsidio();
	//s1=subsidioService.findById(id);
	//System.out.println("buscar por id "+id);
	//assertNotNull(s1);
	//assertEquals(id,s1.getIdSubsidio());
	
	}

	@Test
	public void updateSubsidio() throws Exception {
	
	Subsidio s=new Subsidio();
	s.setCorresponsabilidadMadre(null);
	s.setEstado(true);
	LocalDate fechac = LocalDate.now();
	LocalDate fechah = LocalDate.now();
	s.setFechaConclusion(fechac);
	s.setFechaHabilitacion(fechah);
	subsidioService.save(s);
	
	Long id=s.getIdSubsidio();
	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	s.setEstado(false);	
	mockMvc.perform(
					put("/api/subsidio/"+id)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.content(om.writeValueAsString(s))
					)
					.andExpect(MockMvcResultMatchers.status().isCreated())
					.andDo(MockMvcResultHandlers.print());
	}

	@Test
	public void deleteSubsidio() throws Exception {
	
	ObjectMapper om=new ObjectMapper();
	om.registerModule(new JavaTimeModule());	
	Long id=1L;	
	
	mockMvc.perform(
					delete("/api/subsidio/"+id)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					)
					.andExpect(status().isOk())
					.andDo(MockMvcResultHandlers.print());
	}


}
