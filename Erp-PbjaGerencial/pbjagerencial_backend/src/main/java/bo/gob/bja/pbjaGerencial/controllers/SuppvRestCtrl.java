package bo.gob.bja.pbjaGerencial.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.criteria.CriteriaBuilder.Case;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entities.ParametrosReporte;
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
public class SuppvRestCtrl {

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;
    
    @Value("${ruta.logo}")
    private String rutalogo;
    
    @Value("${ruta.reporte}")
    private String rutareporte;
    	
    @PostMapping("/suppv/nuevosPaquetesHabilitados")
    public void nuevosPaquetesHabilitados(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv").resolve("NuevosPaquetesHabilitadosSuppv.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=NuevosPaquetesHabilitadosSuppv."+parametrosReporte.getTipo());
	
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
		}   
    };
    
    @PostMapping("/suppv/seguimientoPaquetesHabilitados")
    public void seguimientoPaquetesHabilitados(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv").resolve("SeguimientoPaquetesHabilitadosSuppv.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=SeguimientoPaquetesHabilitadosSuppv."+parametrosReporte.getTipo());
	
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
		}   
    };

	@PostMapping("/suppv/seguimientoPaquetesHabilitadosEntregados")
    public void seguimientoPaquetesHabilitadosEntregados(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
            	
        System.err.println("mis parametrosoooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooo"+parametrosReporte);
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv/coberturas");
        
        switch (parametrosReporte.getDtypeReport()) {
            case 1: reporte = reporte.resolve("cobertura_resumen.jrxml").toAbsolutePath(); break;
            case 2: reporte = reporte.resolve("cobertura_detalle_resumen.jrxml").toAbsolutePath(); break;
            case 3: reporte = reporte.resolve("cobertura.jrxml").toAbsolutePath(); break;
        }

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoPaquetesHabilitadosEntregados."+parametrosReporte.getTipo());
	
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
		}   
    };
 
    @PostMapping("/suppv/mujeresGestantesHabilitadas")
    public void mujeresGestantesHablitadas(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
    	
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv/mujeres_gestantes_habilitadas");
        
        switch (parametrosReporte.getDtypeReport()) {
            case 1: reporte = reporte.resolve("mujeres_gestantes_habilitadas_resumen.jrxml").toAbsolutePath(); break;
            case 2: reporte = reporte.resolve("mujeres_gestantes_habilitadas_detalle.jrxml").toAbsolutePath(); break;
            case 3: reporte = reporte.resolve("mujeres_gestantes_habilitadas.jrxml").toAbsolutePath(); break;
        }
        
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=MujeresGestantesHablitadasSuppv."+parametrosReporte.getTipo());
	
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
		}   
    };
    
    @PostMapping("/suppv/paquetesHabilitados")
    public void paquetesHabilitados(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
    	
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv/paquetes_habilitados");
        
        switch (parametrosReporte.getDtypeReport()) {
	        case 1: reporte = reporte.resolve("gestantes_habilitadas_resumen.jrxml").toAbsolutePath(); break;
	        case 2: reporte = reporte.resolve("gestantes_habilitadas_detalle.jrxml").toAbsolutePath(); break;
	        case 3: reporte = reporte.resolve("gestantes_habilitadas.jrxml").toAbsolutePath(); break;
        }
        
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=paquetesHabilitadosSuppv."+parametrosReporte.getTipo());
	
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
		}   
    };
    
    @PostMapping("/suppv/paquetesEntregados")
    public void paquetesEntregados(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv/paquetes_entregados");
        
        switch (parametrosReporte.getDtypeReport()) {
        	case 1: 	reporte = reporte.resolve("paquetes_entregados_resumen.jrxml").toAbsolutePath(); break;
        	case 2: reporte = reporte.resolve("paquetes_entregados_detalle.jrxml").toAbsolutePath(); break;
        	case 3: reporte = reporte.resolve("paquetes_entregados.jrxml").toAbsolutePath(); break;
        }
        
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=paquetesEntregadosSuppv."+parametrosReporte.getTipo());
	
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
		}   
    };
    
    @PostMapping("/suppv/montoInversionPaquetesHabilitadosEntregados")
    public void montoInversionPaquetesHabilitadosEntregados(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
    	
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/suppv/monto_inversion_paquetes");
     
        switch (parametrosReporte.getDtypeReport()) {
    		case 1: reporte = reporte.resolve("monto_inversion_paquetes_resumen.jrxml").toAbsolutePath(); break;
    		case 2: reporte = reporte.resolve("monto_inversion_paquetes_detalle.jrxml").toAbsolutePath(); break;
    		case 3: reporte = reporte.resolve("monto_inversion_paquetes.jrxml").toAbsolutePath(); break;
        }
        
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());

        try (Connection conexion = primaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }	
	        response.setHeader("Content-disposition", "inline; filename=MontoInversionPaquetesHabilitadosEntregadosSuppv."+parametrosReporte.getTipo());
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
		}   
    };
    
/*reportes excel sin formato*/    
    @PostMapping("/suppv/nuevosPaquetesHabilitadosExcel")
    public void nuevosPaquetesHabilitadosExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/suppv").resolve("NuevosPaquetesHabilitadosSuppvExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=NuevosPaquetesHabilitadosSuppvExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
    
    @PostMapping("/suppv/seguimientoPaquetesHabilitadosExcel")
    public void seguimientoPaquetesHabilitadosExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
  
        Path reporte = Paths.get(rutareporte+"/suppv").resolve("SeguimientoPaquetesHabilitadosSuppvExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=SeguimientoPaquetesHabilitadosSuppvExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
    
	@PostMapping("/suppv/seguimientoPaquetesHabilitadosEntregadosExcel")
    public void seguimientoPaquetesHabilitadosEntregadosExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/suppv/coberturas").resolve("cobertura_excel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=seguimientoPaquetesHabilitadosEntregadosExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
       
    @PostMapping("/suppv/mujeresGestantesHablitadasExcel")
    public void mujeresGestantesHablitadasExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/suppv/mujeres_gestantes_habilitadas").resolve("mujeres_gestantes_habilitadas_excel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=MujeresGestantesHablitadasSuppvExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
    
    @PostMapping("/suppv/paquetesHabilitadosExcel")
    public void paquetesHabilitadosExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/suppv/paquetes_habilitados").resolve("gestantes_habilitadas_excel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=paquetesHabilitadosExcelSuppvExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
    
    @PostMapping("/suppv/paquetesEntregadosExcel")
    public void paquetesEntregadosExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/suppv/paquetes_entregados").resolve("paquetes_entregados_excel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=PaquetesEntregadosSuppvExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
    
    @PostMapping("/suppv/montoInversionPaquetesHabilitadosEntregadosExcel")
    public void montoInversionPaquetesHabilitadosEntregadosExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/suppv/monto_inversion_paquetes").resolve("monto_inversion_paquetes_excel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("gestion", parametrosReporte.getDyear());
        datos.put("mes", parametrosReporte.getDmonth());
        datos.put("departamento", parametrosReporte.getDdepartament());
        datos.put("municipio", parametrosReporte.getDmunicipality());
        datos.put("red", parametrosReporte.getDhealthNetwork());
        datos.put("nivel", parametrosReporte.getDhealthLevel());
        datos.put("sector", parametrosReporte.getDhealthSector());
        datos.put("establecimiento_salud", parametrosReporte.getDhealthCenter());
        datos.put("brigada", parametrosReporte.getDbrigade());
        datos.put("estado", parametrosReporte.getDpackageStatus());
            
        
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=MontoInversionPaquetesHabilitadosEntregadosSuppvExcel."+parametrosReporte.getTipo());
	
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
		}  
    };
    
}
