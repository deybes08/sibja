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

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.slf4j.LoggerFactory;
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
public class MonitoreoPagosRestCtrl {

    @Autowired
    @Qualifier("secondaryDataSource")
    private DataSource secondaryDataSource;
    
    @Value("${ruta.logo}")
    private String rutalogo;
    
    @Value("${ruta.reporte}")
    private String rutareporte;
    
    private static org.slf4j.Logger logger = LoggerFactory.getLogger(MonitoreoPagosRestCtrl.class);
    
    @PostMapping("/monitoreoPagos/nacional")
    public void monitoreoPagosNacional(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoNacional.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 

        try (Connection conexion = secondaryDataSource.getConnection();){
        	
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion); 
            
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosNacional."+parametrosReporte.getTipo());
	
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
			logger.error("Error");
			logger.error(e.toString());
		}   
    };
     
    @PostMapping("/monitoreoPagos/departamento")
    public void monitoreoPagosDepartamento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoDepartamento.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));  
        datos.put("departamento", parametrosReporte.getDepartamento());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);  
        
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosDepartamento."+parametrosReporte.getTipo());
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

    
    @PostMapping("/monitoreoPagos/provincia")
    public void monitoreoPagosProvincia(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoProvincia.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));  
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosProvincia."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/municipio")
    public void monitoreoPagosMunicipio(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoMunicipio.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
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
	
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosMunicipio."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/redSalud")
    public void monitoreoPagosRedSalud(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoRedSalud.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));    
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);  
        
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosRedSalud."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/establecimiento")
    public void monitoreoPagosEstablecimiento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoEstablecimiento.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));   
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosEstablecimiento."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/medico")
    public void monitoreoPagosMedico(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoMedico.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));      
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
        datos.put("medico", parametrosReporte.getMedico());        
               
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        	
            if(parametrosReporte.getTipo().equals("pdf")){
                response.setContentType("application/x-pdf");
            }else{
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=monitoreoPagosMedico."+parametrosReporte.getTipo());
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
			System.out.print("*********************////error\\\\*****************");

		}                
    };
    
    /*reportes excel sin formato*/
    
    @PostMapping("/monitoreoPagos/nacionalExcel")
    public void monitoreoPagosNacionalExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoNacionalExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);   
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosNacional."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/monitoreoPagos/departamentoExcel")
    public void monitoreoPagosDepartamentoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoDepartamentoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());       
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("departamento", parametrosReporte.getDepartamento());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosDepartamento."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/provinciaExcel")
    public void monitoreoPagosProvinciaExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoProvinciaExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();     
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosProvincia."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/municipioExcel")
    public void monitoreoPagosMunicipioExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoMunicipioExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
        datos.put("municipio", parametrosReporte.getMunicipio());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosMunicipio."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/redSaludExcel")
    public void monitoreoPagosRedSaludExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoRedSaludExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReporte.getTipo());     
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosRedSalud."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/establecimientoExcel")
    public void monitoreoPagosEstablecimientoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoEstablecimientoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());     
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosEstablecimiento."+parametrosReporte.getTipo());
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
    
    @PostMapping("/monitoreoPagos/medicoExcel")
    public void monitoreoPagosMedicoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/monitoreo").resolve("MonitoreoMedicoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();     
        datos.put("format", parametrosReporte.getTipo());      
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
        datos.put("medico", parametrosReporte.getMedico());
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=monitoreoPagosMedico."+parametrosReporte.getTipo());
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
