package bo.gob.bja.suppv.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.ParametroReporteHistorico;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IUsuarioService;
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
public class ReportePaquetesHistoricosRestCtrl {
    
    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @Value("${ruta.uploads}")
    private String rutauploads;

    @Autowired
    private IUsuarioService usuarioService;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteTicketSubsidioRestCtrl.class);

    @PostMapping("/paqueteHabilitadoHistorico")
    public void reporteRegistroHistorico(HttpServletResponse response, @RequestBody ParametroReporteHistorico parametroReporteHistorico)
            throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path reporte = null;
        String nameFile = "paqueteHabilitadoHistorico";

        Path dirLogoBono = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirLogoSubsidio = Paths.get(rutalogo).resolve("logoSubsidio.png").toAbsolutePath();

        Map<String, Object> datos = new HashMap<>();

        if (parametroReporteHistorico.getPuntoDistribucion() != 0) {
            nameFile = "paqueteHistoricoPuntoDistribucion";
            reporte = Paths.get(rutareporte + "/paquetes_historicos").resolve("paquetes_historicos.jrxml")
                    .toAbsolutePath();
            datos.put("punto_distribucion", parametroReporteHistorico.getPuntoDistribucion());
        }

        if (parametroReporteHistorico.getPuntoDistribucion() == 0) {
            nameFile = "paqueteHistoricoPuntoGeneral";
            reporte = Paths.get(rutareporte + "/paquetes_historicos")
                    .resolve("paquetes_historicos_general.jrxml").toAbsolutePath();
        }

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("logoBono", dirLogoBono.toString());
        datos.put("logoSubsidio", dirLogoSubsidio.toString());
        datos.put("usuario", usuario.getUsuario());
        datos.put("tipo", "pdf");
        datos.put("departamento", parametroReporteHistorico.getDepartamento());
        datos.put("fecha_inicio", Date.valueOf(parametroReporteHistorico.getFechaInicio()));
        datos.put("fecha_fin", Date.valueOf(parametroReporteHistorico.getFechaFin()));

        try (Connection conexion = primaryDataSource.getConnection();) {
            OutputStream outStream = response.getOutputStream();
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/x-pdf");
            
            response.setHeader("Content-disposition", "inline; filename=" + nameFile.concat(parametroReporteHistorico.getTipoReporte()));

            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @PostMapping("/paqueteHabilitadoHistoricoExcel")
    public void reporteRegistroHistoricoExcel(HttpServletResponse response, @RequestBody ParametroReporteHistorico parametroReporteHistorico)
            throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path reporte = null;
        String nameFile = "paqueteHabilitadoHistorico";

        Path dirLogoBono = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirLogoSubsidio = Paths.get(rutalogo).resolve("logoSubsidio.png").toAbsolutePath();

        Map<String, Object> datos = new HashMap<>();

        if (parametroReporteHistorico.getPuntoDistribucion() != 0) {
            nameFile = "paqueteHistoricoPuntoDistribucion";
            reporte = Paths.get(rutareporte + "/paquetes_historicos").resolve("paquetes_historicosExcel.jrxml")
                    .toAbsolutePath();
            datos.put("punto_distribucion", parametroReporteHistorico.getPuntoDistribucion());
        }

        if (parametroReporteHistorico.getPuntoDistribucion() == 0) {
            nameFile = "paqueteHistoricoPuntoGeneral";
            reporte = Paths.get(rutareporte + "/paquetes_historicos")
                    .resolve("paquetes_historicos_generalExcel.jrxml").toAbsolutePath();
        }

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("logoBono", dirLogoBono.toString());
        datos.put("logoSubsidio", dirLogoSubsidio.toString());
        datos.put("usuario", usuario.getUsuario());
        datos.put("tipo", "pdf");
        datos.put("departamento", parametroReporteHistorico.getDepartamento());
        datos.put("fecha_inicio", Date.valueOf(parametroReporteHistorico.getFechaInicio()));
        datos.put("fecha_fin", Date.valueOf(parametroReporteHistorico.getFechaFin()));

        try (Connection conexion = primaryDataSource.getConnection();){

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename="+nameFile+"."+parametroReporteHistorico.getTipoReporte());
    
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
    }

    @GetMapping("/paqueteHabilitadoHistorico/avance")
    public void reporteAvanceConsultor(HttpServletResponse response)
            throws JRException, IOException, SQLException {

        Path reporte = null;
        String nameFile = "paqueteHabilitadoHistorico";

        Path dirLogoBono = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirLogoSubsidio = Paths.get(rutalogo).resolve("logoSubsidio.png").toAbsolutePath();

        Map<String, Object> datos = new HashMap<>();

        nameFile = "paqueteHistoricoGrafico";
        reporte = Paths.get(rutareporte + "/paquetes_historicos").resolve("paquetes_historicos_grafico.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("logoBono", dirLogoBono.toString());
        datos.put("logoSubsidio", dirLogoSubsidio.toString());
        datos.put("tipo", "pdf");

        try (Connection conexion = primaryDataSource.getConnection();){
            OutputStream outStream = response.getOutputStream();
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);    
        
            response.setContentType("application/x-pdf");
            
            response.setHeader("Content-disposition", "inline; filename=" + nameFile.concat(".pdf"));
            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
        } catch (JRException| SQLException  e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @PostMapping("/paqueteHabilitadoHistorico/resumen")
    public void reporteRegistroHistoricoTotales(HttpServletResponse response, @RequestBody ParametroReporteHistorico parametroReporteHistorico)
            throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path reporte = null;
        String nameFile = "paqueteHabilitadoHistorico";

        Path dirLogoBono = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirLogoSubsidio = Paths.get(rutalogo).resolve("logoSubsidio.png").toAbsolutePath();

        Map<String, Object> datos = new HashMap<>();

        
        nameFile = "paqueteHistoricoResumen";
        reporte = Paths.get(rutareporte + "/paquetes_historicos").resolve("paquetes_historico_resumen.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("logoBono", dirLogoBono.toString());
        datos.put("logoSubsidio", dirLogoSubsidio.toString());
        datos.put("usuario", usuario.getUsuario());
        datos.put("tipo", "pdf");
        datos.put("departamento", parametroReporteHistorico.getDepartamento());
        datos.put("fecha_inicio", Date.valueOf(parametroReporteHistorico.getFechaInicio()));
        datos.put("fecha_fin", Date.valueOf(parametroReporteHistorico.getFechaFin()));

        try (Connection conexion = primaryDataSource.getConnection();) {
            OutputStream outStream = response.getOutputStream();
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/x-pdf");
            
            response.setHeader("Content-disposition", "inline; filename=" + nameFile.concat(".pdf"));

            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
}
