package bo.gob.bja.appReloj.controllers;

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

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@RestController
@RequestMapping("/api")
public class ReporteCtrl {
    
    @Autowired
    @Qualifier("secondaryDataSource")
    private DataSource secondaryDataSource;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteCtrl.class);

    @GetMapping("/reporte/asistencia/scp/{empCode}/{fechaInicio}/{fechaFin}")
    public void asistenciaScP(HttpServletResponse response, @PathVariable String empCode, @PathVariable String fechaInicio, @PathVariable String fechaFin) throws JRException, IOException, SQLException {

        
        Path reporte = Paths.get(rutareporte + "/asistencia").resolve("Asistencia.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
                
        Map<String, Object> datos = new HashMap<>();
        

        datos.put("nro_documento", empCode);
        datos.put("fecha_inicio",  Date.valueOf(fechaInicio));
        datos.put("fecha_fin", Date.valueOf(fechaFin));
        
        try ( Connection conexion = secondaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setHeader("Content-disposition", "inline; filename=actividad.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            

        } catch (JRException | SQLException e) {
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/reporte/asistencia/sp/{empCode}/{fechaInicio}/{fechaFin}")
    public void asistenciaSP(HttpServletResponse response, @PathVariable String empCode, @PathVariable String fechaInicio, @PathVariable String fechaFin) throws JRException, IOException, SQLException {

        
        Path reporte = Paths.get(rutareporte + "/asistenciasp").resolve("Asistencia.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
                
        Map<String, Object> datos = new HashMap<>();
        

        datos.put("nro_documento", empCode);
        datos.put("fecha_inicio",  Date.valueOf(fechaInicio));
        datos.put("fecha_fin", Date.valueOf(fechaFin));
        
        try ( Connection conexion = secondaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setHeader("Content-disposition", "inline; filename=actividad.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            

        } catch (JRException | SQLException e) {
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/reporte/asistencia/cb/{empCode}/{fechaInicio}/{fechaFin}")
    public void asistenciaCB(HttpServletResponse response, @PathVariable String empCode, @PathVariable String fechaInicio, @PathVariable String fechaFin) throws JRException, IOException, SQLException {

        
        Path reporte = Paths.get(rutareporte + "/asistenciacb").resolve("Asistencia.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
                
        Map<String, Object> datos = new HashMap<>();
        

        datos.put("nro_documento", empCode);
        datos.put("fecha_inicio",  Date.valueOf(fechaInicio));
        datos.put("fecha_fin", Date.valueOf(fechaFin));
        
        try ( Connection conexion = secondaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setHeader("Content-disposition", "inline; filename=actividad.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            

        } catch (JRException | SQLException e) {
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/reporte/asistencia/to/{empCode}/{fechaInicio}/{fechaFin}")
    public void asistenciaTO(HttpServletResponse response, @PathVariable String empCode, @PathVariable String fechaInicio, @PathVariable String fechaFin) throws JRException, IOException, SQLException {

        
        Path reporte = Paths.get(rutareporte + "/asistenciato").resolve("Asistencia.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
                
        Map<String, Object> datos = new HashMap<>();
        

        datos.put("nro_documento", empCode);
        datos.put("fecha_inicio",  Date.valueOf(fechaInicio));
        datos.put("fecha_fin", Date.valueOf(fechaFin));
        
        try ( Connection conexion = secondaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setHeader("Content-disposition", "inline; filename=actividad.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            

        } catch (JRException | SQLException e) {
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/reporte/asistencia/nacional/{empCode}/{fechaInicio}/{fechaFin}")
    public void asistenciaNacional(HttpServletResponse response, @PathVariable String empCode, @PathVariable String fechaInicio, @PathVariable String fechaFin) throws JRException, IOException, SQLException {

        
        Path reporte = Paths.get(rutareporte + "/asistencia_nacional").resolve("Asistencia.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
                
        Map<String, Object> datos = new HashMap<>();
        

        datos.put("nro_documento", empCode);
        datos.put("fecha_inicio",  Date.valueOf(fechaInicio));
        datos.put("fecha_fin", Date.valueOf(fechaFin));
        
        try ( Connection conexion = secondaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setHeader("Content-disposition", "inline; filename=actividad.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            

        } catch (JRException | SQLException e) {
            logger.error("Error");
            logger.error(e.toString());
        }
    }
}
