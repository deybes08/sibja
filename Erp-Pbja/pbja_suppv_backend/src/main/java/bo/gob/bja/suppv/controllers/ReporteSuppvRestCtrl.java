package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Departamento;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IDepartamentoService;
import bo.gob.bja.suppv.services.IMunicipioService;
import bo.gob.bja.suppv.services.IUsuarioService;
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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ReporteSuppvRestCtrl {
    
    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteSuppvRestCtrl.class);
    
    @Autowired
    private IUsuarioService usuarioService;
    
    @Autowired
    private IDepartamentoService departamentoService;
    
    @Autowired
    private IMunicipioService municipioService;
    
    @GetMapping("/reportesSuppv/reportePaquetesHabilitados/{desde}/{hasta}/{tipo}/{idDepartamento}/{idMunicipio}")
    public void reportePaquetesHabilitados(HttpServletResponse response, @PathVariable Date desde, @PathVariable Date hasta, @PathVariable String tipo, @PathVariable Long idDepartamento, @PathVariable Long idMunicipio) throws JRException, IOException, SQLException {
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
                
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/paquetesSedem").resolve("paquetesHabilitados.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iddepto = "%";
        String departamento = "NACIONAL";
        if(idDepartamento!=0){
            iddepto=idDepartamento.toString();
            departamento = departamentoService.findById(idDepartamento).getDescripcion();
        }
        String idMuni = "%";
        String municipio = "TODOS LOS MUNICIPIOS";
        if(idMunicipio!=0){
            idMuni=idMunicipio.toString();
            municipio = municipioService.findById(idMunicipio).getDescripcion();
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("fechaInicio", desde);
        datos.put("fechaFin", hasta);
        datos.put("tipo", tipo);
        datos.put("idDepartamento", iddepto);
        datos.put("idMunicipio", idMuni);
        datos.put("departamento", departamento);
        datos.put("municipio", municipio);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=paquetesHabilitados." + tipo);

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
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
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @GetMapping("/reportesSuppv/paquetesSedem/{desde}/{hasta}/{tipo}/{idDepartamento}/{idMunicipio}")
    public void paquetesSedem(HttpServletResponse response, @PathVariable Date desde, @PathVariable Date hasta, @PathVariable String tipo, @PathVariable Long idDepartamento, @PathVariable Long idMunicipio) throws JRException, IOException, SQLException {
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
                
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/paquetesSedem").resolve("paquetesHabilitadosSedem.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iddepto = "%";
        String departamento = "NACIONAL";
        if(idDepartamento!=0){
            iddepto=idDepartamento.toString();
            departamento = departamentoService.findById(idDepartamento).getDescripcion();
        }
        String idMuni = "%";
        String municipio = "TODOS LOS MUNICIPIOS";
        if(idMunicipio!=0){
            idMuni=idMunicipio.toString();
            municipio = municipioService.findById(idMunicipio).getDescripcion();
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("fechaInicio", desde);
        datos.put("fechaFin", hasta);
        datos.put("tipo", tipo);
        datos.put("idDepartamento", iddepto);
        datos.put("idMunicipio", idMuni);
        datos.put("departamento", departamento);
        datos.put("municipio", municipio);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=paquetesHabilitadosSedem." + tipo);

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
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
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @GetMapping("/reportesSuppv/reportePaquetesEntregados/{desde}/{hasta}/{tipo}/{idDepartamento}/{idMunicipio}")
    public void reportePaquetesEntregados(HttpServletResponse response, @PathVariable Date desde, @PathVariable Date hasta, @PathVariable String tipo, @PathVariable Long idDepartamento, @PathVariable Long idMunicipio) throws JRException, IOException, SQLException {
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
                
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/paquetesSedem").resolve("paquetesEntregados.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iddepto = "%";
        String departamento = "NACIONAL";
        if(idDepartamento!=0){
            iddepto=idDepartamento.toString();
            departamento = departamentoService.findById(idDepartamento).getDescripcion();
        }
        String idMuni = "%";
        String municipio = "TODOS LOS MUNICIPIOS";
        if(idMunicipio!=0){
            idMuni=idMunicipio.toString();
            municipio = municipioService.findById(idMunicipio).getDescripcion();
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("fechaInicio", desde);
        datos.put("fechaFin", hasta);
        datos.put("tipo", tipo);
        datos.put("idDepartamento", iddepto);
        datos.put("idMunicipio", idMuni);
        datos.put("departamento", departamento);
        datos.put("municipio", municipio);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=paquetesEntregados." + tipo);

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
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
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @GetMapping("/reportesSuppv/paquetesEntregadosSedem/{desde}/{hasta}/{tipo}/{idDepartamento}/{idMunicipio}")
    public void paquetesEntregadosSedem(HttpServletResponse response, @PathVariable Date desde, @PathVariable Date hasta, @PathVariable String tipo, @PathVariable Long idDepartamento, @PathVariable Long idMunicipio) throws JRException, IOException, SQLException {
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
                
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/paquetesSedem").resolve("paquetesEntregadosSedem.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        String iddepto = "%";
        String departamento = "NACIONAL";
        if(idDepartamento!=0){
            iddepto=idDepartamento.toString();
            departamento = departamentoService.findById(idDepartamento).getDescripcion();
        }
        String idMuni = "%";
        String municipio = "TODOS LOS MUNICIPIOS";
        if(idMunicipio!=0){
            idMuni=idMunicipio.toString();
            municipio = municipioService.findById(idMunicipio).getDescripcion();
        }
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("fechaInicio", desde);
        datos.put("fechaFin", hasta);
        datos.put("tipo", tipo);
        datos.put("idDepartamento", iddepto);
        datos.put("idMunicipio", idMuni);
        datos.put("departamento", departamento);
        datos.put("municipio", municipio);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=paquetesEntregadosSedem." + tipo);

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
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
            logger.error("Error");
            logger.error(e.toString());
        }
    }
}
