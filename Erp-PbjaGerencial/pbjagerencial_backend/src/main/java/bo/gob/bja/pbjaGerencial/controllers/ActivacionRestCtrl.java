package bo.gob.bja.pbjaGerencial.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entities.ParametrosReporte;
import bo.gob.bja.pbjaGerencial.entitiesDtos.GestionActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.MesActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.ObsActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Activacion;
import bo.gob.bja.pbjaGerencial.services.IActivacionDTOService;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@RestController
@RequestMapping("/api")
public class ActivacionRestCtrl {
	
    @Autowired
    private IActivacionDTOService activacionDTOService ;
    
	@Autowired
    @Qualifier("secondaryDataSource")
    private DataSource secondaryDataSource;
    
    @Value("${ruta.logo}")
    private String rutalogo;
    
    @Value("${ruta.reporte}")
    private String rutareporte;
    
    private static org.slf4j.Logger logger = LoggerFactory.getLogger(SeguimientoActPagRestCtrl.class);
	      
	    @GetMapping("/activacion/tipoActivacion/{tipo}/{gestion}")
	    public List<Activacion> tipoActivacion(@PathVariable String tipo, @PathVariable String gestion){
	        return activacionDTOService.listTipoActivacion(tipo, gestion);
	    }
	    
	    @GetMapping("/activacion/mesActivacion/{gestion}")
	    public List<MesActivacionDTO> mesActivacion(@PathVariable String gestion){
	        return activacionDTOService.listMesActivacionGestion(gestion);
	    }
	    
	    @GetMapping("/activacion/gestionActivacion")
	    public List<GestionActivacionDTO> gestionActivacion(){
	        return activacionDTOService.listGestionActivacion();
	    }
	    
	    @GetMapping("/activacion/observacionActivacion/{idactivacion}")
	    public List<ObsActivacionDTO> observacionActivacion(@PathVariable Integer idactivacion){
	        return activacionDTOService.listObservacionActivacion(idactivacion);
	    }

	    @PostMapping("/activacion/observacionesActivacion")
	    public void observacionesActivacion(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("ResumenObservacionesPorActivacion.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=ResumenObservacionesPorActivacion."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/seguimientoObsAtendidasDepto")
	    public void seguimientoObsAtendidasDepto(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObsAtendidasXDepto.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("mesActInicio", Integer.parseInt(parametrosReporte.getMes()));
	        datos.put("mesActFin", Integer.parseInt(parametrosReporte.getMes())+1);
	        datos.put("gestion", parametrosReporte.getGestion());	
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("provincia", parametrosReporte.getProvincia());
	        datos.put("municipio", parametrosReporte.getMunicipio());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=SeguimientoObsAtendidasDepartamento."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/seguimientoObsAtendidasRedSalud")
	    public void seguimientoObsAtendidasRedSalud(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObsAtendidasXRedSalud.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("mesActInicio", Integer.parseInt(parametrosReporte.getMes()));
	        datos.put("mesActFin", Integer.parseInt(parametrosReporte.getMes())+1);
	        datos.put("gestion", parametrosReporte.getGestion());	
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=SeguimientoObsAtendidasRedSalud."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/montoAdeudadoEstablecimientoDepto")
	    public void montoAdeudadoEstablecimientoDepto(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("MontosAdeudadosEstablecimientoXDepto.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("provincia", parametrosReporte.getProvincia());
	        datos.put("municipio", parametrosReporte.getMunicipio());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=MontosAdeudadosEstablecimientoDepto."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/montoAdeudadoEstablecimientoRedSalud")
	    public void montoAdeudadoEstablecimiento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("MontosAdeudadosEstablecimientoXRedSalud.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=MontosAdeudadosEstablecimientoRedSalud."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/seguimientoObservacionAct")
	    public void seguimientoObservacionAct(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObservacionAct.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	        datos.put("obsBeneficiario", parametrosReporte.getObsBeneficiario());
	        datos.put("obsTitular", parametrosReporte.getObsTitular());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=seguimientoObservacionActivacion."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/detalleActivacionBeneficiario")
	    public void detalleActivacionBeneficiario(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("DetalleActivacionBeneficiario.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        datos.put("gestion", parametrosReporte.getGestion());
	        datos.put("tipoactivacion", parametrosReporte.getTipoActivacion());
	        datos.put("activacion", parametrosReporte.getActivacion());
	        
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=seguimientoObservacionActivacion."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    
	    @PostMapping("/activacion/seguimientoObsAtendidasResumenGeneral")
	    public void seguimientoObsAtendidasResumenGeneral(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObsAtendidasResumeGeneral.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("mesActInicio", Integer.parseInt(parametrosReporte.getMes()));
	        datos.put("mesActFin", Integer.parseInt(parametrosReporte.getMes())+1);
	        datos.put("gestion", parametrosReporte.getGestion());	
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("provincia", parametrosReporte.getProvincia());
	        datos.put("municipio", parametrosReporte.getMunicipio());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=SeguimientoObsAtendidasResumenGeneral."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/	")
	    public void seguimientoObsResumenGeneral(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
	        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
	        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObsResumenGeneral.jrxml").toAbsolutePath(); 

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();         
	        datos.put("dirlogo", dirlogo.toString());
	        datos.put("dirmagua", dirmagua.toString());
	        datos.put("dirlogopie", dirlogopie.toString());
	        datos.put("format", parametrosReporte.getTipo());        
	        datos.put("usuario", parametrosReporte.getUsuario());
	        
	        datos.put("mesActInicio", Integer.parseInt(parametrosReporte.getMes()));
	        datos.put("mesActFin", Integer.parseInt(parametrosReporte.getMes())+1);
	        datos.put("gestion", parametrosReporte.getGestion());	
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("provincia", parametrosReporte.getProvincia());
	        datos.put("municipio", parametrosReporte.getMunicipio());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        if(parametrosReporte.getTipo().equals("pdf")){
		            response.setContentType("application/x-pdf");
		        }else{
		            response.setContentType("application/vnd.ms-excel");
		        }
		
		        response.setHeader("Content-disposition", "inline; filename=SeguimientoObsResumenGeneral."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		
		        if(parametrosReporte.getTipo().equals("pdf")){
		            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
		        }
		        if(parametrosReporte.getTipo().equals("xlsx")){
		            JRXlsxExporter exporter = new JRXlsxExporter();
		            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		            configuration.setOnePagePerSheet(true);
		            configuration.setDetectCellType(true);
		            exporter.setConfiguration(configuration);
		            exporter.exportReport();
		        }     
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    
	    /*reportes excel sin formato*/
	    
	    @PostMapping("/activacion/seguimientoObsActivacionExcel")
	    public void seguimientoObsActivacionExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObsAtendidasExcel.jrxml").toAbsolutePath();

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();       
	        datos.put("format", parametrosReporte.getTipo());    
	        
	        datos.put("mesActInicio", Integer.parseInt(parametrosReporte.getMes()));
	        datos.put("mesActFin", Integer.parseInt(parametrosReporte.getMes())+1);
	        datos.put("gestion", parametrosReporte.getGestion());	
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("provincia", parametrosReporte.getProvincia());
	        datos.put("municipio", parametrosReporte.getMunicipio());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        response.setContentType("application/vnd.ms-excel");
		        response.setHeader("Content-disposition", "inline; filename=SeguimientoObsAtendidasExcel."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		        JRXlsxExporter exporter = new JRXlsxExporter();
		        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		        configuration.setOnePagePerSheet(true);
		        configuration.setDetectCellType(true);
		        exporter.setConfiguration(configuration);
		        exporter.exportReport();    
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/montoAdeudadoEstablecimientoExcel")
	    public void montoAdeudadoEstablecimientoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("MontosAdeudadosEstablecimientoExcel.jrxml").toAbsolutePath();

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();       
	        datos.put("format", parametrosReporte.getTipo());    
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("provincia", parametrosReporte.getProvincia());
	        datos.put("municipio", parametrosReporte.getMunicipio());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        response.setContentType("application/vnd.ms-excel");
		        response.setHeader("Content-disposition", "inline; filename=MontosAdeudadosEstablecimientoExcel."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		        JRXlsxExporter exporter = new JRXlsxExporter();
		        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		        configuration.setOnePagePerSheet(true);
		        configuration.setDetectCellType(true);
		        exporter.setConfiguration(configuration);
		        exporter.exportReport();    
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };
	    
	    @PostMapping("/activacion/seguimientoObservacionActivacionExcel")
	    public void seguimientoObservacionActivacionExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("SeguimientoObservacionActExcel.jrxml").toAbsolutePath();

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();       
	        datos.put("format", parametrosReporte.getTipo());    
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	        datos.put("obsBeneficiario", parametrosReporte.getObsBeneficiario());
	        datos.put("obsTitular", parametrosReporte.getObsTitular());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        response.setContentType("application/vnd.ms-excel");
		        response.setHeader("Content-disposition", "inline; filename=SeguimientoObservacionActExcel."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		        JRXlsxExporter exporter = new JRXlsxExporter();
		        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		        configuration.setOnePagePerSheet(true);
		        configuration.setDetectCellType(true);
		        exporter.setConfiguration(configuration);
		        exporter.exportReport();    
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };

	    @PostMapping("/activacion/detalleActivacionBeneficiarioExcel")
	    public void detalleActivacionBeneficiarioExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
	        
	        Path reporte = Paths.get(rutareporte+"/activacion").resolve("DetalleActivacionBeneficiarioExcel.jrxml").toAbsolutePath();

	        File file = ResourceUtils.getFile(reporte.toString());
	        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

	        Map<String, Object> datos = new HashMap<>();       
	        datos.put("format", parametrosReporte.getTipo());    
	        datos.put("gestion", parametrosReporte.getGestion());
	        datos.put("tipoactivacion", parametrosReporte.getTipoActivacion());
	        datos.put("activacion", parametrosReporte.getActivacion());
	        
	        datos.put("idActivacion", parametrosReporte.getIdactivacion());
	        datos.put("departamento", parametrosReporte.getDepartamento());
	        datos.put("redSalud", parametrosReporte.getRedSalud());
	        datos.put("establecimiento", parametrosReporte.getCentroSalud());
	            
	        try (Connection conexion = secondaryDataSource.getConnection();){
	        	
	        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
	        
		        response.setContentType("application/vnd.ms-excel");
		        response.setHeader("Content-disposition", "inline; filename=DetalleActivacionBeneficiarioExcel."+parametrosReporte.getTipo());
		
		        OutputStream outStream = response.getOutputStream();
		        JRXlsxExporter exporter = new JRXlsxExporter();
		        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
		        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		        configuration.setOnePagePerSheet(true);
		        configuration.setDetectCellType(true);
		        exporter.setConfiguration(configuration);
		        exporter.exportReport();    
		        
			} catch (JRException| SQLException  e) {
				e.printStackTrace();
				logger.error("Error");
				logger.error(e.toString());
			}
	    };

}
