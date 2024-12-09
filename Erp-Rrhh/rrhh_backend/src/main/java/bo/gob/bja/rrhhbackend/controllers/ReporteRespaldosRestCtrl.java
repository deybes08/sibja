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

import bo.gob.bja.rrhhbackend.entities.ParametrosReporteRespaldo;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@RestController
@RequestMapping("/api")
public class ReporteRespaldosRestCtrl {

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteRespaldosRestCtrl.class);

    @Autowired
    DataSource localDataSource;
    @Value("uploads")
    String rutaarchivos;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @PostMapping("/experiencia-laboral/respaldos")
    public void reporteRespaldoExperiencias(HttpServletResponse response, @RequestBody ParametrosReporteRespaldo parametrosReporte) throws JRException, IOException, SQLException {

        Path ruta_archivos = Paths.get(rutaarchivos).resolve("experiencia").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/respaldos").resolve("RespaldosExperienciaLaboral.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos =  new HashMap<>();
        datos.put("ruta_imagenes", ruta_archivos.toString() + "/");
        datos.put("idFilePersonal", parametrosReporte.getIdFilePersonal());
        datos.put("format", parametrosReporte.getTipo());

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            response.setContentType("application/x-pdf");
            response.setHeader("Content-disposition", "inline; filename=RespladosExperiencia." + parametrosReporte.getTipo());
            OutputStream outStream = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @PostMapping("/curso/respaldos")
    public void reporteRespaldoCursos(HttpServletResponse response, @RequestBody ParametrosReporteRespaldo parametrosReporte) throws JRException, IOException, SQLException {

        Path ruta_archivos = Paths.get(rutaarchivos).resolve("cursos").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/respaldos").resolve("RespaldosCursos.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos =  new HashMap<>();
        datos.put("ruta_imagenes", ruta_archivos.toString() + "/");
        datos.put("idFilePersonal", parametrosReporte.getIdFilePersonal());
        datos.put("format", parametrosReporte.getTipo());

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            response.setContentType("application/x-pdf");
            response.setHeader("Content-disposition", "inline; filename=RespaldosCursos." + parametrosReporte.getTipo());
            OutputStream outStream = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    @PostMapping("/titulo/respaldos")
    public void reporteRespaldotitulos(HttpServletResponse response, @RequestBody ParametrosReporteRespaldo parametrosReporte) throws JRException, IOException, SQLException {

        Path ruta_archivos = Paths.get(rutaarchivos).resolve("titulos").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/respaldos").resolve("RespaldosTitulos.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos =  new HashMap<>();
        datos.put("ruta_imagenes", ruta_archivos.toString() + "/");
        datos.put("idFilePersonal", parametrosReporte.getIdFilePersonal());
        datos.put("format", parametrosReporte.getTipo());

        try (Connection conexion = localDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            response.setContentType("application/x-pdf");
            response.setHeader("Content-disposition", "inline; filename=RespaldosTitulos." + parametrosReporte.getTipo());
            OutputStream outStream = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
}
