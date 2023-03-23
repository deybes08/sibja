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
public class SeguimientoActPagRestCtrl {

    @Autowired
    @Qualifier("secondaryDataSource")
    private DataSource secondaryDataSource;
    
    @Value("${ruta.logo}")
    private String rutalogo;
    
    @Value("${ruta.reporte}")
    private String rutareporte;
    
    private static org.slf4j.Logger logger = LoggerFactory.getLogger(SeguimientoActPagRestCtrl.class);

    @PostMapping("/seguimientoActPag/general")
    public void seguimientoActPagGeneral(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagGeneral.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagGeneral."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/departamento")
    public void seguimientoActPagDepartamento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagDepartamento.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagDepartamento."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/provincia")
    public void seguimientoActPagProvincia(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagProvincia.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagProvincia."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/municipio")
    public void seguimientoActMunicipio(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagMunicipio.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActMunicipio."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/redSalud")
    public void seguimientoActRedSalud(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagRedSalud.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActRedSalud."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/establecimiento")
    public void seguimientoActPagEstablecimiento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagEstablecimiento.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagEstablecimiento."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/medico")
    public void seguimientoActPagMedico(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagMedico.jrxml").toAbsolutePath();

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
	
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagMedico."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/generalExcel")
    public void seguimientoActPagGeneralExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagGeneralExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=seguimientoGeneralExcel."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/departamentoExcel")
    public void seguimientoActPagDepartamentoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagDepartamentoExcel.jrxml").toAbsolutePath();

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
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagGeneralExcel."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/provinciaExcel")
    public void seguimientoActPagProvinciaExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagProvinciaExcel.jrxml").toAbsolutePath();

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
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagProvinciaExcel."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/municipioExcel")
    public void seguimientoActPagMunicipioExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagMunicipioExcel.jrxml").toAbsolutePath();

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
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagMunicipioExcel."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/redSaludExcel")
    public void seguimientoActPagRedSaludExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagRedSaludExcel.jrxml").toAbsolutePath();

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
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagRedSaludExcel."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/establecimientoExcel")
    public void seguimientoActPagEstablecimientoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagEstablecimientoExcel.jrxml").toAbsolutePath();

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
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagEstablecimientoExcel."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/seguimientoActPag/medicoExcel")
    public void seguimientoActPagMedicoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/seguimientoActPag").resolve("SeguimientoActPagMedicoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
            
        try (Connection conexion = secondaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=seguimientoActPagMedicoExcel."+parametrosReporte.getTipo());
	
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
