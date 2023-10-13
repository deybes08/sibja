package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.TipoActividad;
import bo.gob.bja.suppv.services.ITipoActividadService;

@RestController
@RequestMapping("/api")
public class TipoActividadRestCtrl {
    
    @Autowired
    private ITipoActividadService tipoActividadService;
    
    @GetMapping("/tipoActividad")
    public List<TipoActividad> index(){
        return tipoActividadService.findAll();
    }

    @GetMapping("/tipoActividad/enable")
    public List<TipoActividad> tipoActividadEnable(){

        List<TipoActividad> tipoActividades = tipoActividadService.findByEstadoTrueAndEstadoRegistroTrue();
        TipoActividad tipoActividad = new TipoActividad();

        tipoActividad.setAbreviatura("T");
        tipoActividad.setDescripcion("Todos");
        tipoActividad.setIdParametrica(0L);

        tipoActividades.add(0, tipoActividad);

        return tipoActividades;
    }

    @GetMapping("/tipoActividad/enable/edith")
    public List<TipoActividad> tipoActividadEnableEdith(){
        return tipoActividadService.findByEstadoTrueAndEstadoRegistroTrue();
    }

    @GetMapping("/tipoActividad/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoActividad tipoActividad = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoActividad = tipoActividadService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoActividad == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoActividad>(tipoActividad, HttpStatus.OK);
    }

    @PostMapping("/tipoActividad")
    public ResponseEntity<?> create(@RequestBody TipoActividad tipoActividad) {

        TipoActividad tipoActividadNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoActividadNew = tipoActividadService.save(tipoActividad);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoActividad", tipoActividadNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoActividad/{id}")
    public ResponseEntity<?> update(@RequestBody TipoActividad tipoActividad, @PathVariable Long id) {
        
        TipoActividad tipoActividadActual = tipoActividadService.findById(id);
        TipoActividad tipoActividadUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoActividadActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoActividadActual.setAbreviatura(tipoActividad.getAbreviatura());
            tipoActividadActual.setDescripcion(tipoActividad.getDescripcion());

            tipoActividadUpdate = tipoActividadService.save(tipoActividadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoActividad", tipoActividadUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoActividad/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoActividadService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
