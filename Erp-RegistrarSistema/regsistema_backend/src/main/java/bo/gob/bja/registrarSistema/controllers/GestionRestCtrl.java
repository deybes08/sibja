package bo.gob.bja.registrarSistema.controllers;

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

import bo.gob.bja.registrarSistema.entities.Gestion;
import bo.gob.bja.registrarSistema.services.IGestionService;

@RestController
@RequestMapping("/api")
public class GestionRestCtrl {
    
    @Autowired
    private IGestionService gestionService;
    
    @GetMapping("/gestion")
    public List<Gestion> index(){
        return gestionService.findAll();
    }

    @GetMapping("/gestion/orderDesc")
    public List<Gestion> listOrderByDesc(){
        return gestionService.listGestionOrderByDesc();
    }

    @GetMapping("/gestion/vigente")
    public Gestion gestionVigente(){
        return gestionService.findByEstado();
    }

    @GetMapping("/gestion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Gestion gestion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            gestion = gestionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (gestion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Gestion>(gestion, HttpStatus.OK);
    }

    @PostMapping("/gestion")
    public ResponseEntity<?> create(@RequestBody Gestion gestion) {
        Gestion gestionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            gestionNew = gestionService.save(gestion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("gestion", gestionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/gestion/{id}")
    public ResponseEntity<?> update(@RequestBody Gestion gestion, @PathVariable Long id) {
        
        Gestion gestionActual = gestionService.findById(id);
        Gestion gestionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (gestionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            gestionActual.setEstado(gestion.getEstado());
            gestionActual.setGestion(gestion.getGestion());

            gestionUpdate = gestionService.save(gestionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("gestion", gestionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/gestion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            gestionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
