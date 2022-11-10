package bo.gob.bja.appeo.controllers;

import bo.gob.bja.appeo.entities.ParametrosReporte;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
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

@RestController
@RequestMapping("/api")
public class OrganigramaReporteRestCtrl {

    @Autowired
    DataSource localDataSource;
    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(OrganigramaReporteRestCtrl.class);

    @PostMapping("/organigrama/reporte-general")
    public void generarReporteGral(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/organigrama").resolve("OrganigramaGral.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirpie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("idOrganigrama", parametrosReporte.getIdOrganigrama());

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReporte.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=OrganigramaGeneral." + parametrosReporte.getTipo());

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

    @PostMapping("/organigrama/reporte-especifico")
    public void generarReporteEspecifico(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/organigrama").resolve("OrganigramaEspecifico.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirpie", dirlogopie.toString());
        datos.put("format", parametrosReporte.getTipo());
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("idOrganigrama", parametrosReporte.getIdOrganigrama());
        datos.put("idUnidadOrganizacional", parametrosReporte.getIdUnidadOrganizacional());

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametrosReporte.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=OrganigramaEspecifico." + parametrosReporte.getTipo());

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

    /* reporte excel sin formato */

    @PostMapping("/organigrama/reportegral-excel")
    public void reporteOrganigramGralExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/organigrama").resolve("OrganigramaGeneralExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReporte.getTipo());
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("idOrganigrama", parametrosReporte.getIdOrganigrama());

        try (Connection conexion = localDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=ReporteOrganigramaGralExcel."+parametrosReporte.getTipo());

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

    @PostMapping("/organigrama/reporte-especifico-excel")
    public void reporteOrganigrameEspecificoExcel(HttpServletResponse response, @RequestBody ParametrosReporte parametrosReporte) throws JRException, IOException, SQLException {

        Path reporte = Paths.get(rutareporte + "/organigrama").resolve("OrganigramaEspecificoExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReporte.getTipo());
        datos.put("usuario", parametrosReporte.getUsuario());
        datos.put("idOrganigrama", parametrosReporte.getIdOrganigrama());
        datos.put("idUnidadOrganizacional", parametrosReporte.getIdUnidadOrganizacional());

        try (Connection conexion = localDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-disposition", "inline; filename=ReporteOrganigramaGralExcel."+parametrosReporte.getTipo());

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
}
