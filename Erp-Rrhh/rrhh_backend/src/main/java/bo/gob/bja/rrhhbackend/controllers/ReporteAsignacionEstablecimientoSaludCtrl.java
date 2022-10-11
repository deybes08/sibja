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
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IEmpleadoService;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@RestController
@RequestMapping("/api")
public class ReporteAsignacionEstablecimientoSaludCtrl {
    
    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @Value("${ruta.logo}")
    private String rutalogo;
    @Value("${ruta.uploads}")
    private String rutauploads;

    @Autowired
    private IEmpleadoService empleadoService;

    @Autowired
    private IUsuarioService usuarioService;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportesPermisoRestCtrl.class);

    @GetMapping("/reporte/asignacionEstablecimientoSalud/{idPersona}")
    public void reporteFilePersonal(HttpServletResponse response, @PathVariable Long idPersona) throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        
        Empleado empleado = empleadoService.findById(idPersona);

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path imguser;
        if (empleado.getFoto().equals(null)) {
            imguser = Paths.get(rutauploads).resolve("photo/" + empleado.getFoto()).toAbsolutePath();
        } else {
            imguser = Paths.get(rutauploads).resolve("photo/user.png").toAbsolutePath();
        }
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/asignacion_establecimiento_salud").resolve("DocumentoAsignacion.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos =  new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirpie", dirlogopie.toString());
        datos.put("imguser", imguser.toString());
        datos.put("format", "pdf");
        datos.put("usuario", usuario.getUsuario());
        datos.put("idPersona", idPersona);

        try (Connection conexion = primaryDataSource.getConnection();) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/x-pdf");

            response.setHeader("Content-disposition", "inline; filename=" + empleado.getNombres() +".pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }

    }
}
