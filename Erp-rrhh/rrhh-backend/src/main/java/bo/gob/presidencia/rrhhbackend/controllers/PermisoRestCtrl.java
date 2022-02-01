package bo.gob.presidencia.rrhhbackend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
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
import org.springframework.format.annotation.DateTimeFormat;

import bo.gob.presidencia.rrhhbackend.entities.Permiso;
import bo.gob.presidencia.rrhhbackend.services.IPermisoService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.text.SimpleDateFormat;

@RestController
@RequestMapping("/api")
public class PermisoRestCtrl {
    
    @Autowired
    private IPermisoService permisoService;
    
    @GetMapping("/permiso")
    public List<Permiso> index(){
        return permisoService.findAll();
    }

    @GetMapping("/permiso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Permiso permiso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permiso = permisoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (permiso==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Permiso>(permiso, HttpStatus.OK);
    }

    @GetMapping("/permiso/usuario/{idusuario}")
    public List<Permiso> buscar(@PathVariable Long idusuario){
        return permisoService.findByUsuario(idusuario);
    }

    @GetMapping("/permiso/estado/{valorListaEstado}/{idusuario}")
    public List<Permiso> buscar(@PathVariable String valorListaEstado, @PathVariable Long idusuario){
        return permisoService.findByEstado(valorListaEstado, idusuario);
    }

    @GetMapping("/permiso/filepersonal/{idusuario}")
    public List<Permiso> buscar2(@PathVariable Long idusuario){
        return permisoService.findFilePersonal(idusuario);
    }

    @GetMapping("/permiso/verificacionpermisopersonal/{idusuario}/{fechaInicioPeriodo}/{fechaTerminoPeriodo}")
    public Integer verificarpermiso(@PathVariable Long idusuario, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicioPeriodo, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTerminoPeriodo){
        return permisoService.consultaVerificarPermiso(idusuario, fechaInicioPeriodo, fechaTerminoPeriodo);
    }
    
    /****************************************************************/
    @GetMapping("/permiso/filepersonal/{page}/{idusuario}/{fechaInicio}/{fechaTermino}/{horaInicio}/{horaTermino}")
    public Page<Permiso> buscarFilePersonalFechasHoras(@PathVariable Integer page, @PathVariable Long idusuario,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTermino,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaTermino){
        return permisoService.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, "Eliminado", fechaInicio, fechaTermino, horaInicio, horaTermino, PageRequest.of(page, 10));
    }
    
    @GetMapping("/permiso/filepersonal/{page}/{idusuario}/{estado}/{fechaInicio}/{fechaTermino}/{horaInicio}/{horaTermino}")
    public Page<Permiso> buscarFilePersonalEstadoFechasHoras(@PathVariable Integer page, @PathVariable Long idusuario, @PathVariable String estado,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTermino,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaTermino){
        return permisoService.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estado, "Eliminado", fechaInicio, fechaTermino, horaInicio, horaTermino, PageRequest.of(page, 10));
    }
    /****************************************************************/

    @PostMapping("/permiso")
    public ResponseEntity<?> create(@RequestBody Permiso permiso) {
        Permiso permisonew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            if(permiso.getHoraInicio() == null){
                permiso.setHoraInicio(LocalTime.parse("00:00:00"));
            }

            if(permiso.getHoraTermino() == null){
                permiso.setHoraTermino(LocalTime.parse("23:59:00"));
            }
            permisonew = permisoService.save(permiso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permiso", permisonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permiso/{id}")
    public ResponseEntity<?> update(@RequestBody Permiso permiso, @PathVariable Long id) {
        
        Permiso permisoActual = permisoService.findById(id);
        Permiso permisoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            permisoActual.setConcepto(permiso.getConcepto());
            permisoActual.setEstadoJustificacion(permiso.getEstadoJustificacion());
            permisoActual.setFechaInicio(permiso.getFechaInicio());
            permisoActual.setFechaSolicitud(permiso.getFechaSolicitud());
            permisoActual.setFechaTermino(permiso.getFechaTermino());
            permisoActual.setHoraInicio(permiso.getHoraInicio());
            permisoActual.setHoraTermino(permiso.getHoraTermino());
            permisoActual.setMotivo(permiso.getMotivo());
            permisoUpdate = permisoService.save(permisoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permiso", permisoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permiso/eliminar/{id}")
    public ResponseEntity<?> eliminadoLogico(@PathVariable Long id, @RequestBody Permiso permiso) {
        
        Permiso permisoActual = permisoService.findById(id);
        Permiso permisoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            permisoActual.setEstadoJustificacion("Eliminado");
            permisoUpdate = permisoService.save(permisoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permiso", permisoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/permiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            permisoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}