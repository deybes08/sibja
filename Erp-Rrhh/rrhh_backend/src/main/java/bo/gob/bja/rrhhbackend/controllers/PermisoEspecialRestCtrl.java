package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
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
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PermisoEspecialRestCtrl {

    @Autowired
    private IPermisoEspecialService permisoEspecialService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private IFilePersonalService fllePersonalService;

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportePersonalRestCtrl.class);

    @GetMapping("/permisoEspecial/mes/{mes}")
    public Page<PermisoEspecial> index(@PathVariable Integer mes) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        return permisoEspecialService.findAll(mes, usuario.getIdusuario(), PageRequest.of(0, 10));
    }

    @GetMapping("/permisoEspecial/atendidos")
    public List<PermisoEspecial> listarAtendidos() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        return permisoEspecialService.findAtendidos(usuario.getIdusuario());
    }
    
    @GetMapping("/permisoEspecial/revision/{tipo}/{inicio}/{fin}")
    public Page<PermisoEspecial> revisionPendientes(@PathVariable String tipo, @PathVariable String inicio, @PathVariable String fin) {
        if("TODOS".equals(tipo)){
            tipo = "%";
        }
        PermisoEspecial permiso = new PermisoEspecial();        
        return permisoEspecialService.findByEstadoJustificacion(tipo, inicio, fin, PageRequest.of(0, 10));
                
    }

    @GetMapping("/permisoEspecial/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        PermisoEspecial permisoEspecial = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permisoEspecial = permisoEspecialService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (permisoEspecial == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(permisoEspecial, HttpStatus.OK);
    }

    @PostMapping("/permisoEspecial")
    public ResponseEntity<?> create(@RequestBody PermisoEspecial permisoEspecial) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        FilePersonal filePersonal = fllePersonalService.findbyIdUsuario(usuario.getIdusuario());

        PermisoEspecial permisoEspecialNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate now = LocalDate.now();
        //        
        Integer mes = permisoEspecial.getFechaInicio().getMonthValue();        
        
        Page<PermisoEspecial> permisosAnteriores = permisoEspecialService.findAll(mes, usuario.getIdusuario(), PageRequest.of(0, 10));
        int totalHoras = 0;
        for (int i = 0; i < permisosAnteriores.getTotalElements(); i++) {
            if(!"NO AUTORIZADO".equals(permisosAnteriores.getContent().get(i).getEstadoJustificacion())){
                totalHoras = totalHoras + permisosAnteriores.getContent().get(i).getCantidadHoras();
            }
        }
        int valorMaximo = 8 - totalHoras;        
        //

        try {
            if (permisoEspecial.getCantidadHoras() <= valorMaximo) {
                permisoEspecial.setEstadoJustificacion("PENDIENTE");
                permisoEspecial.setFechaSolicitud(now);
                permisoEspecial.setAprobadoRrhh(Boolean.FALSE);
                permisoEspecial.setAprobadoSuperior(Boolean.FALSE);
                permisoEspecial.setCompletado(Boolean.FALSE);
                permisoEspecial.setFilePersonal(filePersonal);
                permisoEspecial.setNroFormulario("");
                permisoEspecialNew = permisoEspecialService.save(permisoEspecial);
            } else {
                response.put("mensaje", "Limite de horas permitidas superado para el mes solicitado");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permisoEspecial/{id}")
    public ResponseEntity<?> update(@RequestBody PermisoEspecial permisoEspecial, @PathVariable Long id) {

        PermisoEspecial permisoEspecialActual = permisoEspecialService.findById(id);

        PermisoEspecial permisoEspecialUpdate;
        Map<String, Object> response = new HashMap<>();

        if (permisoEspecialActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            permisoEspecialActual.setCite(permisoEspecial.getCite());
            permisoEspecialActual.setHr(permisoEspecial.getHr());

            permisoEspecialUpdate = permisoEspecialService.save(permisoEspecialActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/permisoEspecial/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        PermisoEspecial permisoEspecialActual = permisoEspecialService.findById(id);

        Map<String, Object> response = new HashMap<>();
        try {
            permisoEspecialActual.setEstadoRegistro(Boolean.FALSE);
            permisoEspecialService.save(permisoEspecialActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/permisoEspecial/reporte/{id}")
    public void reporte(HttpServletResponse response, @PathVariable Long id) throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/personal").resolve("reportePermisoEspecial.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", "pdf");
        datos.put("usuario", "us");
        datos.put("idjustificacion", id);
        datos.put("tipo", "pdf");

        System.out.println("datos" + datos);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);
            response.setContentType("application/x-pdf");
            response.setHeader("Content-disposition", "inline; filename=reportePermisoEspecial.pdf");
            OutputStream outStream = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    
    @PutMapping("/permisoEspecial/autorizar/{id}")
    public ResponseEntity<?> autorizar(@RequestBody PermisoEspecial permisoEspecial, @PathVariable Long id) {

        PermisoEspecial permisoEspecialActual = permisoEspecialService.findById(id);

        PermisoEspecial permisoEspecialUpdate;
        Map<String, Object> response = new HashMap<>();

        if (permisoEspecialActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        
        String observacion = permisoEspecial.getObservacion();
        
        if("AUTORIZADO".equals(permisoEspecial.getEstadoJustificacion())){
            observacion= "";
            permisoEspecialActual.setAprobadoRrhh(Boolean.TRUE);
            permisoEspecialActual.setAprobadoSuperior(Boolean.TRUE);
        }
        
        try {
            permisoEspecialActual.setObservacion(observacion);
            permisoEspecialActual.setEstadoJustificacion(permisoEspecial.getEstadoJustificacion());

            permisoEspecialUpdate = permisoEspecialService.save(permisoEspecialActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
