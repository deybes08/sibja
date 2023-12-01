package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IDepartamentoService;
import bo.gob.bja.suppv.services.IUsuarioService;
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
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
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

@RestController
@RequestMapping("/api")
public class ConciliacionesRestCtrl {
    
    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteSuppvRestCtrl.class);
    
    @Autowired
    private IUsuarioService usuarioService;
    
    @Autowired
    private IDepartamentoService departamentoService;
    
    @GetMapping("/conciliacion/acta/{gestion}/{mes}/{idDepartamento}")
    public void reportePaquetesHabilitados(HttpServletResponse response, @PathVariable Integer gestion, @PathVariable Integer mes, @PathVariable Long idDepartamento) throws JRException, IOException, SQLException {
                
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
                
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirlogominsal = Paths.get(rutalogo).resolve("logo_min_salud.jpg").toAbsolutePath();
        Path dirlogosedem = Paths.get(rutalogo).resolve("logo_sedem.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/conciliaciones").resolve("acta.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
                
        String tipo = "pdf";        
        
        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirlogominsal", dirlogominsal.toString());
        datos.put("dirlogosedem", dirlogosedem.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("tipo", tipo);
        datos.put("mes", mes);
        datos.put("mes_literal", formatoMes(mes));
        datos.put("gestion", gestion);
        datos.put("idDepartamento", idDepartamento);
        datos.put("departamento", departamentoService.findById(idDepartamento).getDescripcion());

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            response.setContentType("application/x-pdf");
            response.setHeader("Content-disposition", "inline; filename=acta." + tipo);
            OutputStream outStream = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);

        } catch (JRException | SQLException e) {
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    public String formatoMes (Integer mes){
        String mesLiteral = "";
        switch (mes) {
            case 1:    
                mesLiteral = "ENERO";
                break;
            case 2:                
                mesLiteral = "FEBRERO";
                break;
            case 3:                
                mesLiteral = "MARZO";
                break;
            case 4:                
                mesLiteral = "ABRIL";
                break;
            case 5:                
                mesLiteral = "MAYO";
                break;
            case 6:                
                mesLiteral = "JUNIO";
                break;
            case 7:                
                mesLiteral = "JULIO";
                break;
            case 8:                
                mesLiteral = "AGOSTO";
                break;
            case 9:                
                mesLiteral = "SEPTIEMBRE";
                break;
            case 10:                
                mesLiteral = "OCTUBRE";
                break;
            case 11:                
                mesLiteral = "NOVIEMBRE";
                break;
            case 12:                
                mesLiteral = "DICIEMBRE";
                break;
            default:
                throw new AssertionError();
        }
        return mesLiteral;
    } 
}
