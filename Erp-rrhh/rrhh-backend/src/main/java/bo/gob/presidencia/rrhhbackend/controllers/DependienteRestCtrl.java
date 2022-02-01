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

import bo.gob.presidencia.rrhhbackend.entities.Dependiente;
import bo.gob.presidencia.rrhhbackend.services.IDependienteService;

@RestController
@RequestMapping("/api")
public class DependienteRestCtrl {
    
    @Autowired
    private IDependienteService dependienteService;
    
    @GetMapping("/dependiente")
    public List<Dependiente> index(){
        return dependienteService.findAll();
    }

    @GetMapping("/dependiente/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Dependiente dependiente = null;
        Map<String, Object> response = new HashMap<>();

        try {
            dependiente = dependienteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (dependiente==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Dependiente>(dependiente, HttpStatus.OK);
    }

    @PostMapping("/dependiente")
    public ResponseEntity<?> create(@RequestBody Dependiente dependiente) {
        Dependiente dependientenew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            dependientenew = dependienteService.save(dependiente);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("dependiente", dependientenew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/dependiente/{id}")
    public ResponseEntity<?> update(@RequestBody Dependiente dependiente, @PathVariable Long id) {
        
        Dependiente dependienteActual = dependienteService.findById(id);
        Dependiente dependienteUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (dependienteActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            dependienteActual.setApellidos(dependiente.getApellidos());
            dependienteActual.setFechaNacimiento(dependiente.getFechaNacimiento());
            dependienteActual.setNombres(dependiente.getNombres());
            dependienteActual.setParentesco(dependiente.getParentesco());
            dependienteUpdate = dependienteService.save(dependienteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("dependiente", dependienteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/dependiente/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            dependienteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
