package bo.gob.bja.pbjaGerencial.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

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
public class RankingPagosRestCtrl {

    @Autowired
    @Qualifier("secondaryDataSource")
    private DataSource secondaryDataSource;
    
    @Value("${ruta.logo}")
    private String rutalogo;
    
    @Value("${ruta.reporte}")
    private String rutareporte;
    
    @PostMapping("/rankingPagos/nacional")
    public void rankingPagosNacional(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosNacional.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());       
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosNacional."+parametrosReporte.getTipo());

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
    };
    
    @PostMapping("/rankingPagos/departamento")
    public void rankingPagosDepartamento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosDepartamento.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosDepartamento."+parametrosReporte.getTipo());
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
    };
    
    @PostMapping("/rankingPagos/provincia")
    public void rankingPagosProvincia(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosProvincia.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosProvincia."+parametrosReporte.getTipo());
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
    };
    
    @PostMapping("/rankingPagos/municipio")
    public void rankingPagosMunicipio(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosMunicipio.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
        datos.put("municipio", parametrosReporte.getMunicipio());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosMunicipio."+parametrosReporte.getTipo());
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
    };
    
    @PostMapping("/rankingPagos/redSalud")
    public void rankingPagosRedSalud(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosRedSalud.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosRedSalud."+parametrosReporte.getTipo());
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
    };
    
    @PostMapping("/rankingPagos/establecimiento")
    public void rankingPagosEstablecimiento(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosEstablecimiento.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosEstablecimiento."+parametrosReporte.getTipo());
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
    };
    
    @PostMapping("/rankingPagos/medico")
    public void rankingPagosMedico(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();  
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();  
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosMedico.jrxml").toAbsolutePath();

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
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
        datos.put("medico", parametrosReporte.getMedico());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(parametrosReporte.getTipo().equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=rankingPagosMedico."+parametrosReporte.getTipo());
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
    };
    
    /*reportes excel sin formato*/
    
    @PostMapping("/rankingPagos/nacionalExcel")
    public void rankingPagosNacionalExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosNacionalExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());    
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());       
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosNacional."+parametrosReporte.getTipo());

        OutputStream outStream = response.getOutputStream();
        JRXlsxExporter exporter = new JRXlsxExporter();
        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
        configuration.setOnePagePerSheet(true);
        configuration.setDetectCellType(true);
        exporter.setConfiguration(configuration);
        exporter.exportReport();                   
    };
    
    @PostMapping("/rankingPagos/departamentoExcel")
    public void rankingPagosDepartamentoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosDepartamentoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());       
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosDepartamento."+parametrosReporte.getTipo());
        OutputStream outStream = response.getOutputStream();

	    JRXlsxExporter exporter = new JRXlsxExporter();
	    exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
	    exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
	    SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
	    configuration.setOnePagePerSheet(true);
	    configuration.setDetectCellType(true);
	    exporter.setConfiguration(configuration);
	    exporter.exportReport();       
    };
    
    @PostMapping("/rankingPagos/provinciaExcel")
    public void rankingPagosProvinciaExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosProvinciaExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();     
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosProvincia."+parametrosReporte.getTipo());
        OutputStream outStream = response.getOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();
        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
        configuration.setOnePagePerSheet(true);
        configuration.setDetectCellType(true);
        exporter.setConfiguration(configuration);
        exporter.exportReport();          
    };
    
    @PostMapping("/rankingPagos/municipioExcel")
    public void rankingPagosMunicipioExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosMunicipioExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        datos.put("format", parametrosReporte.getTipo());        
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("provincia", parametrosReporte.getProvincia());
        datos.put("municipio", parametrosReporte.getMunicipio());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosMunicipio."+parametrosReporte.getTipo());
        OutputStream outStream = response.getOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();
        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
        configuration.setOnePagePerSheet(true);
        configuration.setDetectCellType(true);
        exporter.setConfiguration(configuration);
        exporter.exportReport();           
    };
    
    @PostMapping("/rankingPagos/redSaludExcel")
    public void rankingPagosRedSaludExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosRedSaludExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReporte.getTipo());     
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosRedSalud."+parametrosReporte.getTipo());
        OutputStream outStream = response.getOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();
        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
        configuration.setOnePagePerSheet(true);
        configuration.setDetectCellType(true);
        exporter.setConfiguration(configuration);
        exporter.exportReport();           
    };
    
    @PostMapping("/rankingPagos/establecimientoExcel")
    public void rankingPagosEstablecimientoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosEstablecimientoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();       
        datos.put("format", parametrosReporte.getTipo());     
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosEstablecimiento."+parametrosReporte.getTipo());
        OutputStream outStream = response.getOutputStream();

	    JRXlsxExporter exporter = new JRXlsxExporter();
	    exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
	    exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
	    SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
	    configuration.setOnePagePerSheet(true);
	    configuration.setDetectCellType(true);
	    exporter.setConfiguration(configuration);
	    exporter.exportReport();        
    };
    
    @PostMapping("/rankingPagos/medicoExcel")
    public void rankingPagosMedicoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte)throws JRException, IOException, SQLException {
        
        Path reporte = Paths.get(rutareporte).resolve("RankingPagosMedicoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();     
        datos.put("format", parametrosReporte.getTipo());      
        datos.put("fechaInicio", Date.valueOf(parametrosReporte.getFechaInicio()));
        datos.put("fechaFin", Date.valueOf(parametrosReporte.getFechaFin()));
        datos.put("gestion", parametrosReporte.getGestion());
        datos.put("mes", parametrosReporte.getMes());        
        datos.put("departamento", parametrosReporte.getDepartamento());
        datos.put("redSalud", parametrosReporte.getRedSalud());
        datos.put("centroSalud", parametrosReporte.getCentroSalud());
        datos.put("medico", parametrosReporte.getMedico());
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "inline; filename=rankingPagosMedico."+parametrosReporte.getTipo());
        OutputStream outStream = response.getOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();
        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
        SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
        configuration.setOnePagePerSheet(true);
        configuration.setDetectCellType(true);
        exporter.setConfiguration(configuration);
        exporter.exportReport();           
    };
}
