package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Actividad;
import bo.gob.bja.suppv.services.IActividadService;
import java.time.LocalDate;
import java.util.HashMap;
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

@RestController
@RequestMapping("/api")
public class ActividadRestCtrl {

    @Autowired
    private IActividadService actividadService;

    @GetMapping("/actividad/{page}/{mes}/{departamento}/{gestion}")
    public Page<Actividad> index(@PathVariable Integer page, @PathVariable String mes, @PathVariable String departamento, @PathVariable Integer gestion) {
        return actividadService.findAllActividadWithPagination(mes, departamento, PageRequest.of(page, 10), gestion);
    }
    
    @GetMapping("/actividad/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Actividad actividad = null;
        Map<String, Object> response = new HashMap<>();

        try {
            actividad = actividadService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (actividad == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(actividad, HttpStatus.OK);
    }

    @PostMapping("/actividad")
    public ResponseEntity<?> create(@RequestBody Actividad actividad) {

        Actividad actividadNew = null;
        Map<String, Object> response = new HashMap<>();
        
        if(actividad.getDesde().compareTo(actividad.getHasta())>0){
            response.put("mensaje", "La fecha final no puede ser mayor a la fecha inicial");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        LocalDate localDate = LocalDate.now();
        int year = localDate.getYear();
                
        actividad.setGestion(year);
        
        try {
            actividadNew = actividadService.save(actividad);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("causa", actividadNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/actividad/{id}")
    public ResponseEntity<?> update(@RequestBody Actividad actividad, @PathVariable Long id) {

        Actividad actividadActual = actividadService.findById(id);
        Actividad actividadUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (actividadActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        
        actividadActual.setEstadoActividad("FINALIZADO");

        try {

            actividadUpdate = actividadService.save(actividadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("causa", actividadUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/actividad/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            actividadService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
