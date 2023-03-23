package bo.gob.bja.suppv22.controllers;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ReporteSubsidioRestCtrl {

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @Value("${ruta.logo}")
    private String rutalogo;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteSubsidioRestCtrl.class);

    @GetMapping("/subsidio/reporte/{idpersona}")
    public void reporteSubsidio(HttpServletResponse response, @PathVariable Long idpersona) throws JRException, IOException, SQLException {

        Path dirlogo1 = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirlogo2 = Paths.get(rutalogo).resolve("logoSubsidio.png").toAbsolutePath();
        Path dirlogo3 = Paths.get(rutalogo).resolve("logoMinSalud.png").toAbsolutePath();
        Path dirlogo4 = Paths.get(rutalogo).resolve("5.png").toAbsolutePath();
        Path dirlogo5 = Paths.get(rutalogo).resolve("6.png").toAbsolutePath();
        Path dirlogo6 = Paths.get(rutalogo).resolve("7.png").toAbsolutePath();
        Path dirlogo7 = Paths.get(rutalogo).resolve("8.png").toAbsolutePath();

        Path reporte = Paths.get(rutareporte + "/subsidio").resolve("FormularioSubsidio.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("idpersona", idpersona);
        datos.put("logo", dirlogo1.toString());
        datos.put("logoSubsidio", dirlogo2.toString());
        datos.put("logoMin", dirlogo3.toString());
        datos.put("isVisible", false);
        datos.put("format", dirlogo4.toString());
        datos.put("img5", dirlogo4.toString());
        datos.put("img6", dirlogo5.toString());
        datos.put("img7", dirlogo6.toString());
        datos.put("img8", dirlogo7.toString());

        String tipo = "pdf";

        try (Connection conexion = primaryDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=FilePersonal." + tipo);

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
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

}
