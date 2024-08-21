package bo.gob.bja.rrhhbackend.controllers;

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

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;
import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.entities.MemorandumDesignacion;
import bo.gob.bja.rrhhbackend.services.IAsignacionCentroSaludService;
import bo.gob.bja.rrhhbackend.services.IAsignacionMunicipioService;
import bo.gob.bja.rrhhbackend.services.IDocumentoAsignacionService;
import bo.gob.bja.rrhhbackend.services.IMemorandumDesignacionService;
import bo.gob.bja.rrhhbackend.services.IMemorandumService;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@RestController
@RequestMapping("/api")
public class MemorandumDesignacionRestCtrl {

    @Autowired
    private IMemorandumDesignacionService memorandumDesignacionService;

    @Autowired
    private IAsignacionMunicipioService asignacionMunicipioService;

    @Autowired
    private IAsignacionCentroSaludService asignacionCentroSaludService;

    @Autowired
    private IDocumentoAsignacionService documentoAsignacionService;

    @Autowired
    private IMemorandumService memorandumService;

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportePersonalRestCtrl.class);

    @GetMapping("/memorandumDesignacion")
    public List<MemorandumDesignacion> index() {
        return memorandumDesignacionService.findAll();
    }

    @GetMapping("/memorandumDesignacion/comisiones/{fechaFin}")
    public List<MemorandumDesignacion> listComisionesActivos(@PathVariable String fechaFin) {
        return memorandumDesignacionService.memorandumsComision(LocalDate.parse(fechaFin));
    }

    @GetMapping("/memorandumDesignacion/municipiosActivos/{idMemorandum}")
    public List<AsignacionMunicipio> findMunicipiosActivos(@PathVariable Long idMemorandum) {
        return asignacionMunicipioService.getMunicipiosActivos(idMemorandum);
    }

    @GetMapping("/memorandumDesignacion/activo/{idPersona}")
    public MemorandumDesignacion memorandumDesignacionActivo(@PathVariable Long idPersona) {
        return memorandumDesignacionService.findByEmpleadoIdpersonaAndActivoTrue(idPersona);
    }

    @GetMapping("/memorandumDesignacion/page/{page}/{idTipoMemorandum}/{idFilePersonal}/{nroMemorandum}")
    public Page<MemorandumDesignacion> findMemorandumDesignacion(@PathVariable Integer page,
            @PathVariable Long idTipoMemorandum, @PathVariable String nroMemorandum,
            @PathVariable Long idFilePersonal) {

        if (nroMemorandum.equals("*")) {
            nroMemorandum = "%";
        }

        return memorandumDesignacionService.findByTipoMemorandumDesignacionAndFilePersonal(idTipoMemorandum,
                idFilePersonal, nroMemorandum.toUpperCase(), PageRequest.of(page, 12));
    }

    @GetMapping("/memorandumDesignacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        MemorandumDesignacion memorandumDesignacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandumDesignacion = memorandumDesignacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (memorandumDesignacion == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Memorandum>(memorandumDesignacion, HttpStatus.OK);
    }

    @PostMapping("/memorandumDesignacion")
    public ResponseEntity<?> create(@RequestBody MemorandumDesignacion memorandumDesignacion) {

        MemorandumDesignacion memorandumDesignacionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandumDesignacion.setMemorandumActivo(Boolean.TRUE);
            memorandumDesignacion.setCerrado(Boolean.FALSE);
            memorandumDesignacion.setEstadoRegistro(Boolean.TRUE);
            memorandumDesignacion.setFechaRegistro(LocalDate.now());

            memorandumDesignacionNew = memorandumDesignacionService.save(memorandumDesignacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("memorandumDesignacion", memorandumDesignacionNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/memorandumDesignacion/documento/{id}")
    public ResponseEntity<?> obtenerUnRegistro(@PathVariable Long id) {

        DocumentoAsignacion documentoAsignacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            documentoAsignacion = documentoAsignacionService.findByMemorandumIdMemorandum(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (documentoAsignacion == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<DocumentoAsignacion>(documentoAsignacion, HttpStatus.OK);
    }

    @PutMapping("/memorandumDesignacion/baja/{id}")
    public ResponseEntity<?> updateBajaMemorandum(@RequestBody MemorandumDesignacion memorandumDesignacion,
            @PathVariable Long id) {

        MemorandumDesignacion memorandumDesignacionActual = memorandumDesignacionService.findById(id);

        MemorandumDesignacion memorandunDesignacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (memorandumDesignacionActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            DocumentoAsignacion documentoAsignacionActual = documentoAsignacionService
                .findByMemorandumIdMemorandumAndActivoTrue(memorandumDesignacionActual.getIdMemorandum());
                
            memorandumDesignacionActual.setFechaFin(memorandumDesignacion.getFechaFin());
            memorandumDesignacionActual.setMotivoFinalizacion(memorandumDesignacion.getMotivoFinalizacion());
            memorandumDesignacionActual.setMemorandumActivo(false);

            memorandunDesignacionUpdate = memorandumDesignacionService.save(memorandumDesignacionActual);

            if(documentoAsignacionActual != null) {
                documentoAsignacionActual.setActivo(false);
                documentoAsignacionService.save(documentoAsignacionActual);
            }
                
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("memorandumDesignacion", memorandunDesignacionUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/memorandumDesignacion/{id}")
    public ResponseEntity<?> update(@RequestBody MemorandumDesignacion memorandumDesignacion, @PathVariable Long id) {

        MemorandumDesignacion memorandumDesignacionActual = memorandumDesignacionService.findById(id);
        MemorandumDesignacion memorandunDesignacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (memorandumDesignacionActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            memorandumDesignacionActual.setTipoMemorandum(memorandumDesignacion.getTipoMemorandum());
            memorandumDesignacionActual.setFechaRecepcion(memorandumDesignacion.getFechaRecepcion());
            memorandumDesignacionActual.setNroMemorandum(memorandumDesignacion.getNroMemorandum());
            memorandumDesignacionActual.setResumen(memorandumDesignacion.getResumen());
            memorandumDesignacionActual.setInfraestructura(memorandumDesignacion.getInfraestructura());

            memorandunDesignacionUpdate = memorandumDesignacionService.save(memorandumDesignacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("memorandumDesignacion", memorandunDesignacionUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/memorandumDesignacion/asignacionMunicipio")
    public ResponseEntity<?> createAsignacion(@RequestBody AsignacionMunicipio asignacionMunicipio) {

        AsignacionMunicipio asignacionMunicipioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionMunicipioNew = asignacionMunicipioService.save(asignacionMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionMunicipio", asignacionMunicipioNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/memorandumDesignacion/asignacionMunicipio/{id}")
    public ResponseEntity<?> updateAsignacion(@RequestBody AsignacionMunicipio asignacionMunicipio,
            @PathVariable Long id) {

        AsignacionMunicipio asignacionMunicipioActual = asignacionMunicipioService.findById(id);
        AsignacionMunicipio asignacionMunicipioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionMunicipioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        Long idMedico = 0L;
        Long idMunicipio = 0L;

        try {
            // baja logica de centro de salud por id municipio asignados al medico actual
            if (asignacionMunicipioActual.getMemorandumDesignacion().getEmpleado().getIdpersona() != null) {
                idMedico = asignacionMunicipioActual.getMemorandumDesignacion().getEmpleado().getIdpersona();
            }

            if (asignacionMunicipioActual.getMunicipio().getIdMunicipio() != null) {
                idMunicipio = asignacionMunicipioActual.getMunicipio().getIdMunicipio();
            }

            asignacionCentroSaludService.bajaCentrosDeSaludPorIdMunicipio(idMunicipio, idMedico);
            //
            asignacionMunicipioActual.setActivo(asignacionMunicipio.getActivo());

            asignacionMunicipioUpdate = asignacionMunicipioService.save(asignacionMunicipioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionMunicipio", asignacionMunicipioUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/memorandumDesignacion/municipiosAsignados/{idMemorandum}")
    public List<AsignacionMunicipio> municipiosAsignados(@PathVariable Long idMemorandum) {
        return asignacionMunicipioService.findMunicipiosAsignadosMemorandum(idMemorandum);
    }

    @GetMapping("/memorandumDesignacion/reporte/{id}")
    public void reporte(HttpServletResponse response, @PathVariable Long id)
            throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path reporte = Paths.get(rutareporte + "/asignaciones_municipios").resolve("reporteAsignacionMunicipios.jrxml")
                .toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", "pdf");
        datos.put("usuario", "us");
        datos.put("idmemorandum", id);
        datos.put("tipo", "pdf");

        try (Connection conexion = primaryDataSource.getConnection();) {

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

    @GetMapping("/memorandumDesignacion/cerrar/{id}")
    public ResponseEntity<?> cerrar(@PathVariable Long id) {

        MemorandumDesignacion memorandumDesignacionActual = memorandumDesignacionService.findById(id);
        MemorandumDesignacion memorandunDesignacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (memorandumDesignacionActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            memorandumDesignacionActual.setCerrado(Boolean.TRUE);

            memorandunDesignacionUpdate = memorandumDesignacionService.save(memorandumDesignacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("memorandumDesignacion", memorandunDesignacionUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/memorandumDesignacion/page/{page}/{idFilePersonal}/{nroMemorandum}")
    public Page<MemorandumDesignacion> findMemorandumsDesignacion(@PathVariable Integer page,
            @PathVariable String nroMemorandum,
            @PathVariable Long idFilePersonal) {

        if (nroMemorandum.equals("*")) {
            nroMemorandum = "%";
        }

        return memorandumDesignacionService.findByMemorandumsDesignacionByFilePersonal(idFilePersonal,
                nroMemorandum.toUpperCase(), PageRequest.of(page, 12));
    }

    @PutMapping("/memorandumDesignacion/habilitar/{id}")
    public ResponseEntity<?> activarMemorandumDesignacion(@PathVariable Long id) {

        Memorandum memorandumUpdate = null;
        Memorandum memorandumActual = memorandumService.findByMemorandumActivoTrueAndEmpleadoIdpersona(id);
        
        Map<String, Object> response = new HashMap<>();

        if (memorandumActual != null) {
            /* 204 El servidor cumplió con la solicitud, pero no necesita devolver un cuerpo de entidad. */ 
            response.put("status", 200);
            response.put("mensaje",
                    "No es posible habilitar el memorándum, por que ya tiene un memorándum habilitado");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {

            try {
                Memorandum memorandumUltimo = memorandumService.findUltimoMemorandum(id);
                memorandumUltimo.setMemorandumActivo(true);
    
                DocumentoAsignacion documentoAsignacion = documentoAsignacionService.findUltimoDocumentoAsignacion(memorandumUltimo.getIdMemorandum());
                
                if( documentoAsignacion != null) {
                    documentoAsignacion.setActivo(true);
                    documentoAsignacionService.save(documentoAsignacion);
                }
    
                memorandumUpdate = memorandumService.save(memorandumUltimo);
                
                response.put("status", 201);
                response.put("mensaje", "Se ha habilitado correctamente en la Base de Datos");
                response.put("memorandum", memorandumUpdate);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al actualizar en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
    }

    @GetMapping("/memorandumDesignacion/activo/activo/{id}")
    public ResponseEntity<?> findMemorandumActivMemorandumDesignacion(@PathVariable Long id) {

        Memorandum memorandumUltimo = memorandumService.findUltimoMemorandum(id);

        Map<String, Object> response = new HashMap<>();

        response.put("status", 201);
        response.put("mensaje", "busqueda exitosa");
        response.put("memorandum", memorandumUltimo);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
