package bo.gob.bja.registrarSistema.controllers;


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
public class ReporteRegistroUsuarioRestCtrl {

    @Autowired
    private DataSource DataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteRegistroUsuarioRestCtrl.class);

    @GetMapping("/reportesActaUsuarios/{usuarioMedico}")
    public void reportesUsuario(HttpServletResponse response, 
                                                @PathVariable String usuarioMedico) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logoUsuario.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();  
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath(); 

        Path reporte = Paths.get(rutareporte + "/usuarios").resolve("usuariosContraseñasPersonal.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();

        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("usuariomedico", usuarioMedico);
        


        try ( Connection conexion = DataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/x-pdf");

            response.setHeader("Content-disposition", "inline; filename=passwords.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
}

