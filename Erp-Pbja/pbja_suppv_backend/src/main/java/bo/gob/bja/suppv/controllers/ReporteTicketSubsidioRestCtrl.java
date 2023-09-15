package bo.gob.bja.suppv.controllers;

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
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api")
public class ReporteTicketSubsidioRestCtrl {
    
    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteTicketSubsidioRestCtrl.class);

    @GetMapping("/ticketSubsidio/{id}/{idSubsidio}")
    public void reporteTicketSubsidio(HttpServletResponse response, 
                                    @PathVariable Long id,
                                    @PathVariable Long idSubsidio) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("subsidio.png").toAbsolutePath();
        Path direntregado_sedem = Paths.get(rutalogo).resolve("entregado_sedem.png").toAbsolutePath();

        Path reporte = Paths.get(rutareporte + "/ticket").resolve("ticketPos.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();

        datos.put("dirlogo", dirlogo.toString());
        datos.put("direntregado_sedem", direntregado_sedem.toString());
        datos.put("tipo", "pdf");
        datos.put("idPaqueteHabilitado", id);
        datos.put("idSubsidio", idSubsidio);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/x-pdf");

            response.setHeader("Content-disposition", "inline; filename=ticket.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
}
