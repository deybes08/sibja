package bo.gob.presidencia.rrhhbackend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

import bo.gob.presidencia.rrhhbackend.entities.Empleado;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.entities.Vacacion;
import bo.gob.presidencia.rrhhbackend.services.IFilePersonalService;
import bo.gob.presidencia.rrhhbackend.services.IVacacionService;

@RestController
@RequestMapping("/api")
public class VacacionRestCtrl {
    
    @Autowired
    private IVacacionService vacacionService;

    @Autowired
    private IFilePersonalService filePersonalService;
    
    @GetMapping("/vacacion")
    public List<Vacacion> index(){
        return vacacionService.findAll();
    }

    @GetMapping("/vacacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Vacacion vacacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            vacacion = vacacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (vacacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Vacacion>(vacacion, HttpStatus.OK);
    }

    @PostMapping("/vacacion")
    public ResponseEntity<?> create(@RequestBody Vacacion vacacion) {

        Vacacion vacacionNew = null;

        Map<String, Object> response = new HashMap<>();

        try {
            vacacionNew = vacacionService.save(vacacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("vacacion", vacacionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/vacacion/{id}")
    public ResponseEntity<?> update(@RequestBody Vacacion vacacion, @PathVariable Long id) {
        
        Vacacion vacacionActual = vacacionService.findById(id);
        Vacacion vacacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (vacacionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            vacacionActual.setEstadoJustificacion(vacacion.getEstadoJustificacion());
            vacacionActual.setFechaInicio(vacacion.getFechaInicio());
            vacacionActual.setFechaSolicitud(vacacion.getFechaSolicitud());
            vacacionActual.setFechaTermino(vacacion.getFechaTermino());
            vacacionActual.setSaldoActual(vacacion.getSaldoActual());
            vacacionActual.setSaldoAnterior(vacacion.getSaldoAnterior());
            vacacionUpdate = vacacionService.save(vacacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("vacacion", vacacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/vacacion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            vacacionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/vacacion/filepersonal/{empleado}")
    public ResponseEntity<?> show(@PathVariable Empleado empleado){
        
        FilePersonal filePersonal = null;
        Map<String, Object> response = new HashMap<>();

        try {
            filePersonal = filePersonalService.findByEmpleado(empleado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (filePersonal==null) {
            response.put("mensaje", "El ID: ".concat(empleado.getIdpersona().toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<FilePersonal>(filePersonal, HttpStatus.OK);
    }
}
