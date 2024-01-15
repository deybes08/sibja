package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.ParametrosReportePersonal;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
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
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ReportePersonalRestCtrl {

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportePersonalRestCtrl.class);

    @PostMapping("/reportePersonal/medico")
    public void reportePersonalMedico(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reportePersonalMedico.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("tipo", parametrosReportePersonal.getTipo());

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reportePersonalMedico." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReportePersonal.getTipo().equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    /*reportes excel sin formato*/
    @PostMapping("/reportePersonal/medico-excel")
    public void reportePersonalMedicoExcel(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reportePersonalMedicoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        
        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=reportePersonalMedicoExcel." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @PostMapping("/reportePersonal/administrativo")
    public void reportePersonalAdministrativo(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {
        
        System.out.println("parametro "+ parametrosReportePersonal);
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reportePersonalAdministrativo.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("tipo", parametrosReportePersonal.getTipo());

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reportePersonalAdministrativo." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReportePersonal.getTipo().equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    /*reportes excel sin formato*/
    @PostMapping("/reportePersonal/administrativo-excel")
    public void reportePersonalAdministrativoExcel(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reportePersonaAdministrativoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();

        if ("0".equals(iduo)) {
            iduo = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("iduo", iduo);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=reportePersonaAdministrativoExcel." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @PostMapping("/reportePersonal")
    public void reportePersona(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteGeneralAcefalias.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();
        String condicionLaboral = parametrosReportePersonal.getCondicionLaboral();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }
        if ("0".equals(condicionLaboral)) {
            condicionLaboral = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("tipo", parametrosReportePersonal.getTipo());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("condicionLaboral", condicionLaboral);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reporteGeneralAcefalias." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReportePersonal.getTipo().equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    /*reportes excel sin formato*/
    @PostMapping("/reportePersonal/excel")
    public void reoortPersonalExcel(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteGeneralAcefaliasExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();
        String condicionLaboral = parametrosReportePersonal.getCondicionLaboral();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }
        if ("0".equals(condicionLaboral)) {
            condicionLaboral = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("tipo", parametrosReportePersonal.getTipo());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("condicionLaboral", condicionLaboral);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=reporteGeneralAcefaliasExcel." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @PostMapping("/reportePersonal/reporteAcefalias")
    public void reporteAcefalias(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteAcefalias.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();
        String condicionLaboral = parametrosReportePersonal.getCondicionLaboral();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }
        if ("0".equals(condicionLaboral)) {
            condicionLaboral = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("tipo", parametrosReportePersonal.getTipo());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("condicionLaboral", condicionLaboral);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reporteAcefalias." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReportePersonal.getTipo().equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    /*reportes excel sin formato*/
    @PostMapping("/reportePersonal/reporteAcefalias/excel")
    public void reoortPersonalAcefaliasExcel(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteAcefaliasExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();
        String condicionLaboral = parametrosReportePersonal.getCondicionLaboral();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }
        if ("0".equals(condicionLaboral)) {
            condicionLaboral = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("tipo", parametrosReportePersonal.getTipo());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("condicionLaboral", condicionLaboral);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=reporteAcefaliasExcel." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @PostMapping("/reportePersonal/reporteAcefaliasMunicipios")
    public void reporteAcefaliasMunicipios(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteAcefaliasMunicipios.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iddepartamento;
        
        if(parametrosReportePersonal.getIdInfraestructura()==0){
            iddepartamento = "%";
        }else{
            iddepartamento = parametrosReportePersonal.getIdInfraestructura().toString();
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("tipo", parametrosReportePersonal.getTipo());
        datos.put("iddepartamento", iddepartamento);
        datos.put("idmunicipio", parametrosReportePersonal.getIduo());

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reporteAcefaliasMunicipios." + parametrosReportePersonal.getTipo());
 
            OutputStream outStream = response.getOutputStream();

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReportePersonal.getTipo().equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    /*reportes excel sin formato*/
    @PostMapping("/reportePersonal/reporteAcefaliasMunicipios/excel")
    public void reoortPersonalAcefaliasMunicipiosExcel(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteAcefaliasMunicipiosExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iddepartamento;
        
        if(parametrosReportePersonal.getIdInfraestructura()==0){
            iddepartamento = "%";
        }else{
            iddepartamento = parametrosReportePersonal.getIdInfraestructura().toString();
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("tipo", parametrosReportePersonal.getTipo());
        datos.put("id_departamento", iddepartamento);
        
        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=reporteAcefaliasMunicipiosExcel." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @PostMapping("/reportePersonal/administrativo/comisiones")
    public void reportePersonalAdministrativoComisiones(HttpServletResponse response, @RequestBody ParametrosReportePersonal parametrosReportePersonal) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reportePersonalAdministrativoComisiones.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String iduo = parametrosReportePersonal.getIduo().toString();
        String idInfraestructura = parametrosReportePersonal.getIdInfraestructura().toString();

        if ("0".equals(iduo)) {
            iduo = "%";
        }
        if ("0".equals(idInfraestructura)) {
            idInfraestructura = "%";
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametrosReportePersonal.getTipo());
        datos.put("usuario", parametrosReportePersonal.getUsuario());
        datos.put("iduo", iduo);
        datos.put("idInfraestructura", idInfraestructura);
        datos.put("tipo", parametrosReportePersonal.getTipo());

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reportePersonalAdministrativoComisiones." + parametrosReportePersonal.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReportePersonal.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReportePersonal.getTipo().equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

}
