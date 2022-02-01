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

import bo.gob.presidencia.rrhhbackend.entities.CentroFormacion;
import bo.gob.presidencia.rrhhbackend.services.ICentroFormacionService;

@RestController
@RequestMapping("/api")
public class CentroFormacionRestCtrl {
    
    @Autowired
    private ICentroFormacionService centroFormacionService;
    
    @GetMapping("/centroformacion")
    public List<CentroFormacion> index(){
        return centroFormacionService.findAll();
    }

    @GetMapping("/centroformacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        CentroFormacion centroFormacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            centroFormacion = centroFormacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (centroFormacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<CentroFormacion>(centroFormacion, HttpStatus.OK);
    }

    @PostMapping("/centroformacion")
    public ResponseEntity<?> create(@RequestBody CentroFormacion centroFormacion) {
        CentroFormacion centroFormacionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            centroFormacionNew = centroFormacionService.save(centroFormacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("centroFormacion", centroFormacionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/centroformacion/{id}")
    public ResponseEntity<?> update(@RequestBody CentroFormacion centroFormacion, @PathVariable Long id) {
        
        CentroFormacion centroFormacionActual = centroFormacionService.findById(id);
        CentroFormacion centroFormacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (centroFormacionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            centroFormacionActual.setCentroFormacion(centroFormacion.getCentroFormacion());
            centroFormacionActual.setCiudad(centroFormacion.getCiudad());
            centroFormacionActual.setPais(centroFormacion.getPais());
            
            centroFormacionUpdate = centroFormacionService.save(centroFormacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("centroFormacion", centroFormacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/centroformacion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            centroFormacionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
