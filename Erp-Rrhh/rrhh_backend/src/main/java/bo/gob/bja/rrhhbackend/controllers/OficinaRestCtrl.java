package bo.gob.bja.rrhhbackend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.Oficina;
import bo.gob.bja.rrhhbackend.entities.ParametroReporteOficina;
import bo.gob.bja.rrhhbackend.entities.Piso;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IOficinaService;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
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
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.ResourceUtils;

@RestController
@RequestMapping("/api")
public class OficinaRestCtrl {

    @Autowired
    private IOficinaService oficinaService;
    
    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportePersonalRestCtrl.class);

    @GetMapping("/oficina")
    public List<Oficina> index() {
        return oficinaService.findAll();
    }

    @GetMapping("/oficina/vigentes/{piso}")
    public List<Oficina> listaOficinaVigentes(@PathVariable Piso piso) {
        return oficinaService.findByPisoAndEstadoTrue(piso);
    }

    @GetMapping("/oficina/{page}/{piso}")
    public Page<Oficina> index(@PathVariable Integer page, @PathVariable Piso piso) {
        return oficinaService.findByPisoAndEstadoTrue(piso, PageRequest.of(page, 10));
    }

    @GetMapping("/oficina/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Oficina oficina = null;
        Map<String, Object> response = new HashMap<>();

        try {
            oficina = oficinaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (oficina == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Oficina>(oficina, HttpStatus.OK);
    }

    @PostMapping("/oficina")
    public ResponseEntity<?> create(@RequestBody Oficina oficina) {

        Oficina oficinaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            oficinaNew = oficinaService.save(oficina);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("oficina", oficinaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/oficina/{id}")
    public ResponseEntity<?> update(@RequestBody Oficina oficina, @PathVariable Long id) {

        Oficina oficinaActual = oficinaService.findById(id);
        Oficina oficinaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (oficinaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            oficinaActual.setDescripcion(oficina.getDescripcion());
            oficinaActual.setEstado(oficina.getEstado());
            oficinaActual.setPiso(oficina.getPiso());

            oficinaUpdate = oficinaService.save(oficinaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("oficina", oficinaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/oficina/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            oficinaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

    @PostMapping("/oficina/reporte")
    public void reportePersonalMedico(HttpServletResponse response, @RequestBody ParametroReporteOficina parametroReporteOficina) throws JRException, IOException, SQLException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        System.out.println("id infra: "+ parametroReporteOficina.getIdInfraestructura());
        System.out.println("id piso: "+ parametroReporteOficina.getIdPiso());
        System.out.println("tipo: "+ parametroReporteOficina.getTipo());
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/oficinas").resolve("reporteOficinas.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", parametroReporteOficina.getTipo());
        datos.put("usuario", usuario.getUsuario());
        datos.put("idInfraestructura", parametroReporteOficina.getIdInfraestructura());
        datos.put("idPiso", parametroReporteOficina.getIdPiso());

        System.out.println("datos" + datos);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (parametroReporteOficina.getTipo().equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reporteOficinas." + parametroReporteOficina.getTipo());

            OutputStream outStream = response.getOutputStream();

            if (parametroReporteOficina.getTipo().equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (parametroReporteOficina.getTipo().equals("xlsx")) {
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
