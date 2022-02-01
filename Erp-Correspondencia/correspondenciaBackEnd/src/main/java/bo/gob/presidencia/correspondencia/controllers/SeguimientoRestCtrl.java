package bo.gob.presidencia.correspondencia.controllers;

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

import bo.gob.presidencia.correspondencia.entities.Seguimiento;
import bo.gob.presidencia.correspondencia.services.ISeguimientoService;

@RestController
@RequestMapping("/api")
public class SeguimientoRestCtrl {
    
    @Autowired
    private ISeguimientoService seguimientoService;
    
    @GetMapping("/seguimiento")
    public List<Seguimiento> index(){
        return seguimientoService.findAll();
    }

    @GetMapping("/seguimiento/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Seguimiento seguimiento = null;
        Map<String, Object> response = new HashMap<>();

        try {
            seguimiento = seguimientoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (seguimiento==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Seguimiento>(seguimiento, HttpStatus.OK);
    }

    @PostMapping("/seguimiento")
    public ResponseEntity<?> create(@RequestBody Seguimiento seguimiento) {

        Seguimiento seguimientoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            seguimientoNew = seguimientoService.save(seguimiento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("seguimiento", seguimientoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/seguimiento/{id}")
    public ResponseEntity<?> update(@RequestBody Seguimiento seguimiento, @PathVariable Long id) {
        
        Seguimiento seguimientoActual = seguimientoService.findById(id);
        Seguimiento seguimientoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (seguimientoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            seguimientoActual.setEstado(seguimiento.getEstado());    
            
            seguimientoUpdate = seguimientoService.save(seguimientoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("seguimiento", seguimientoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/seguimiento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        
        Map<String, Object> response = new HashMap<>();
        try {
            seguimientoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
