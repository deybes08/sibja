package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.ParametrosReporte;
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
public class ReportePaquetesSuppvRestCtrl {

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;
    
    @Value("${ruta.logo}")
    private String rutalogo;
    
    @Value("${ruta.reporte}")
    private String rutareporte;
    
    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportePaquetesSuppvRestCtrl.class);

    @PostMapping("/reportePaquetesSuppv/PaquetesHabilitadosBeneficiaria")
    public void PaquetesHabilitadosBeneficiaria(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/reportePaquetesSuppv").resolve("reportePaquetesSuppvGeneral.jrxml").toAbsolutePath();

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
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	
	        response.setHeader("Content-disposition", "inline; filename=reportePaquetesSuppvGeneral."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/reportePaquetesSuppv/PaquetesEntregadosBeneficiaria")
    public void PaquetesEntregadosBeneficiaria(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws Exception {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte+"/conciliaciones").resolve("paquetesEntregadosBeneficiaria.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("fecha_inicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fecha_fin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("puntoSedem", parametrosReporte.getPuntoSedem()); 
		datos.put("puntoSedem", parametrosReporte.getPuntoSedem()); 
		datos.put("orderByField",parametrosReporte.getOrderByField());
		datos.put("orderByType","ASC");

            try (Connection conexion = primaryDataSource.getConnection();){        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
			
			if(jasperPrint.getPages().isEmpty()){
				throw new JRException("No existen datos de las fechas seleccionadas");
			}
 
     	     if(parametrosReporte.getTipo().equals("pdf")){
	            response.setContentType("application/x-pdf");
	        }else{
	            response.setContentType("application/vnd.ms-excel");
	        }
	         
		
	        response.setHeader("Content-disposition", "inline; filename=PaquetesEntregadosBeneficiaria."+parametrosReporte.getTipo());
	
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
    
    @PostMapping("/reportePaquetesSuppv/PaquetesHabilitadosBeneficiariaExcel")
    public void PaquetesHabilitadosBeneficiariaExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/reportePaquetesSuppv").resolve("reportePaquetesSuppvGeneralExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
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
    
    @PostMapping("/reportePaquetesSuppv/PaquetesEntregadosBeneficiariaExcel")
    public void PaquetesEntregadosBeneficiariaExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte+"/conciliaciones").resolve("paquetesEntregadosBeneficiariaExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin())); 
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("puntoSedem", parametrosReporte.getPuntoSedem());
		datos.put("orderByField",parametrosReporte.getOrderByField());
		datos.put("orderByType","ASC");
            
        try (Connection conexion = primaryDataSource.getConnection();){
        	
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
	        response.setContentType("application/vnd.ms-excel");
	        response.setHeader("Content-disposition", "inline; filename=PaquetesEntregadosBeneficiariaExcel."+parametrosReporte.getTipo());
	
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
