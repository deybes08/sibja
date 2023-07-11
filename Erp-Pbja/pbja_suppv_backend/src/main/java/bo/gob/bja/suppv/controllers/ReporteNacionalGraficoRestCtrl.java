package bo.gob.bja.suppv.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.ZoneId;
import java.util.Date;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.Parametros.NuevasInscritas;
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
public class ReporteNacionalGraficoRestCtrl {
    
    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @Value("${ruta.uploads}")
    private String rutauploads;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteTicketSubsidioRestCtrl.class);

    @Autowired
    private IUsuarioService usuarioService;

    @PostMapping("/reporte/nacionalGrafico")
    public void reporteNacionalGrafico(HttpServletResponse response, @RequestBody NuevasInscritas nuevasInscritas)
            throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path dirLogo = Paths.get(rutalogo).resolve("subsidio.png").toAbsolutePath();
        Path dirMarcaAgua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirLogoPie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();

        Map<String, Object> datos = new HashMap<>();

        Path reporte = Paths.get(rutareporte + "/nuevas_inscritas_grafico").resolve("nuevas_inscritas_grafico.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("dirLogo", dirLogo.toString());
        datos.put("dirmagua", dirMarcaAgua.toString());
        datos.put("dirLogoPie", dirLogoPie.toString());
        datos.put("tipo", nuevasInscritas.getTipo());
        datos.put("idPersona", usuario.getPersona().getIdpersona());
        datos.put("fechaInicio",
                Date.from(nuevasInscritas.getFechaInicio().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        datos.put("fechaFin",
                Date.from(nuevasInscritas.getFechaFin().atStartOfDay(ZoneId.systemDefault()).toInstant()));

        try (Connection conexion = primaryDataSource.getConnection();) {
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            OutputStream outStream = response.getOutputStream();

            if(nuevasInscritas.getTipo().equals("pdf")){
                response.setContentType("application/x-pdf");
            }else{
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=nuevasInscritasNacional." + nuevasInscritas.getTipo());

            if(nuevasInscritas.getTipo().equals("pdf")){
            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
            }

            if(nuevasInscritas.getTipo().equals("xlsx")){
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

    @PostMapping("/reporte/nacionalPlano")
    public void reporteNacionalPlano(HttpServletResponse response, @RequestBody NuevasInscritas nuevasInscritas)
            throws JRException, IOException, SQLException {

        Map<String, Object> datos = new HashMap<>();

        Path reporte = Paths.get(rutareporte + "/nuevas_inscritas_grafico").resolve("nuevas_inscritas_plano.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("fechaInicio",
                Date.from(nuevasInscritas.getFechaInicio().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        datos.put("fechaFin",
                Date.from(nuevasInscritas.getFechaFin().atStartOfDay(ZoneId.systemDefault()).toInstant()));

        try (Connection conexion = primaryDataSource.getConnection();) {
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            OutputStream outStream = response.getOutputStream();

            response.setContentType("application/vnd.ms-excel");

            response.setHeader("Content-disposition", "inline; filename=nuevasInscritasNacional." + nuevasInscritas.getTipo());

            if(nuevasInscritas.getTipo().equals("xlsx")){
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
