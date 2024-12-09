package bo.gob.bja.rrhhbackend.controllers;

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

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.ParametrosReporte;
import bo.gob.bja.rrhhbackend.entities.ParametrosReporteListaSolicitudPermisos;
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
public class ReportesPermisoRestCtrl {

    @Autowired
    DataSource localDataSource;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @Value("${ruta.logo}")
    private String rutalogo;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportesPermisoRestCtrl.class);

    @PostMapping("/permiso/reporte/solicitud")
    public void reporteSolicitudPermiso(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte) throws JRException, IOException, SQLException {

        /*Path dirlogo1 = Paths.get(rutalogo).resolve("minsadep.png").toAbsolutePath();
        Path dirlogo2 = Paths.get(rutalogo).resolve("redirh.png").toAbsolutePath();*/
        Path dircabecera = Paths.get(rutalogo).resolve("cabecera-ultm.png").toAbsolutePath();
    	Path reporte = Paths.get(rutareporte + "/permisos").resolve("SolicitudPermisos.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos =  new HashMap<>();
        /*datos.put("logo1", dirlogo1.toString());
        datos.put("logo2", dirlogo2.toString());*/
        datos.put("cabecera", dircabecera.toString());
        datos.put("id_justificacion", parametrosReporte.getId_justificacion());
        datos.put("format", parametrosReporte.getTipo()); 

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReporte.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=SolicitudPermiso." + parametrosReporte.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReporte.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReporte.getTipo().equals("xlsx")) {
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

    @PostMapping("/permiso/reporte/lista/solicitud")
    public void reporteListaSolicitudPermisos(HttpServletResponse response, @RequestBody ParametrosReporteListaSolicitudPermisos parametrosReporte) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/permisos").resolve("ListadoPermisosSolicitados.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos =  new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirpie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("estado", parametrosReporte.getEstado());
        datos.put("fecha_inicio", parametrosReporte.getFecha_inicio());
        datos.put("fecha_fin", parametrosReporte.getFecha_fin());

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReporte.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=ListaSolicitudPermisos." + parametrosReporte.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametrosReporte.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametrosReporte.getTipo().equals("xlsx")) {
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
