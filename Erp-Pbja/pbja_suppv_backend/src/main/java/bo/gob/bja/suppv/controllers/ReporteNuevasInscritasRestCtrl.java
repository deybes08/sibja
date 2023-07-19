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
import bo.gob.bja.suppv.entities.Persona;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IPersonaService;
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
public class ReporteNuevasInscritasRestCtrl {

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
    private IPersonaService personaService;

    @Autowired
    private IUsuarioService usuarioService;

    @PostMapping("/nuevasInscritas/medico")
    public void reporteNuevasInscritasPorMedico(HttpServletResponse response, @RequestBody NuevasInscritas nuevasInscritas)
            throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Persona persona = personaService.findById(usuario.getPersona().getIdpersona());
        Path imguser;
        Path reporte = null;
        String nameFile = "nuevasInscritasGeneral";

        if (persona.getFoto() != null) {
            imguser = Paths.get(rutauploads).resolve("photo/" + persona.getFoto()).toAbsolutePath();
        } else {
            imguser = Paths.get(rutauploads).resolve("user.png").toAbsolutePath();
        }

        Path dirLogo = Paths.get(rutalogo).resolve("subsidio.png").toAbsolutePath();
        Path dirMarcaAgua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirLogoPie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();

        Map<String, Object> datos = new HashMap<>();

        if (nuevasInscritas.getIdMunicipio() == 0 && nuevasInscritas.getIdCentroSalud() == 0) {
            nameFile = "nuevasInscritasGeneral";
            reporte = Paths.get(rutareporte + "/nuevas_inscritas").resolve("nuevas_inscripciones_subsidio.jrxml")
                    .toAbsolutePath();
        }

        if (nuevasInscritas.getIdMunicipio() != 0 && nuevasInscritas.getIdCentroSalud() == 0) {
            nameFile = "nuevasInscritasPorMunicipio";
            reporte = Paths.get(rutareporte + "/nuevas_inscritas_municipio")
                    .resolve("nuevas_inscripciones_subsidio_municipio.jrxml").toAbsolutePath();
            datos.put("idMunicipio", nuevasInscritas.getIdMunicipio());
        }

        if (nuevasInscritas.getIdMunicipio() != 0 && nuevasInscritas.getIdCentroSalud() != 0) {
            nameFile = "nuevasInscritasPorEstablecimiento";
            reporte = Paths.get(rutareporte + "/nuevas_inscritas_establecimiento")
                    .resolve("nuevas_inscripciones_establecimiento_subsidio.jrxml").toAbsolutePath();
            datos.put("idCentroSalud", nuevasInscritas.getIdCentroSalud());
        }

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        datos.put("dirLogo", dirLogo.toString());
        datos.put("dirmagua", dirMarcaAgua.toString());
        datos.put("dirLogoPie", dirLogoPie.toString());
        datos.put("tipo", "pdf");
        datos.put("idPersona", usuario.getPersona().getIdpersona());
        datos.put("fechaInicio",
                Date.from(nuevasInscritas.getFechaInicio().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        datos.put("fechaFin",
                Date.from(nuevasInscritas.getFechaFin().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        datos.put("imgUser", imguser.toString());

        try (Connection conexion = primaryDataSource.getConnection();) {
            OutputStream outStream = response.getOutputStream();
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if(nuevasInscritas.getTipo().equals("pdf")){
                response.setContentType("application/x-pdf");
            }else{
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=" + nameFile.concat(nuevasInscritas.getTipo()));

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

    @PostMapping("/nuevasInscritas/plano/medico")
    public void reporteNuevasInscritasPlano(HttpServletResponse response, @RequestBody NuevasInscritas nuevasInscritas)
            throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        Map<String, Object> datos = new HashMap<>();
        String nameFile = "nuevasInscritasGeneral";

        Path reporte = null;

        if (nuevasInscritas.getIdMunicipio() == 0 && nuevasInscritas.getIdCentroSalud() == 0) {
            nameFile = "nuevasInscritasGeneral";
            reporte = Paths.get(rutareporte + "/nuevas_inscritas").resolve("detalle_inscritas_plano.jrxml")
                    .toAbsolutePath();
        }

        if (nuevasInscritas.getIdMunicipio() != 0 && nuevasInscritas.getIdCentroSalud() == 0) {
            nameFile = "nuevasInscritasPorMunicipio";
            reporte = Paths.get(rutareporte + "/nuevas_inscritas_municipio")
                    .resolve("nuevas_inscritas_municipio_plano.jrxml").toAbsolutePath();
            datos.put("idMunicipio", nuevasInscritas.getIdMunicipio());
        }

        if (nuevasInscritas.getIdMunicipio() != 0 && nuevasInscritas.getIdCentroSalud() != 0) {
            nameFile = "nuevasInscritasPorEstablecimiento";
            reporte = Paths.get(rutareporte + "/nuevas_inscritas_establecimiento")
                    .resolve("nuevas_inscritas_establecimiento_plano.jrxml").toAbsolutePath();
            datos.put("idCentroSalud", nuevasInscritas.getIdCentroSalud());
        }

        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        datos.put("idPersona", usuario.getPersona().getIdpersona());
        datos.put("fechaInicio",
                Date.from(nuevasInscritas.getFechaInicio().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        datos.put("fechaFin",
                Date.from(nuevasInscritas.getFechaFin().atStartOfDay(ZoneId.systemDefault()).toInstant()));

        try (Connection conexion = primaryDataSource.getConnection();) {
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            OutputStream outStream = response.getOutputStream();

            response.setContentType("application/vnd.ms-excel");

            response.setHeader("Content-disposition", "inline; filename=" + nameFile.concat(nuevasInscritas.getTipo()));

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
}
