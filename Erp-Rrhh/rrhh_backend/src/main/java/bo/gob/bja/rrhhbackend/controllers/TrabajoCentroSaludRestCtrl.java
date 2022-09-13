package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.TrabajoCentroSalud;
import bo.gob.bja.rrhhbackend.services.ITrabajoCentroSaludService;

@RestController
@RequestMapping("/api")
public class TrabajoCentroSaludRestCtrl {
    
    @Autowired
    private ITrabajoCentroSaludService trabajoCentroSaludService;
    
    @GetMapping("/trabajoCentroSalud")
    public List<TrabajoCentroSalud> index(){
        return trabajoCentroSaludService.findAll();
    }

    @GetMapping("/trabajoCentroSalud/asignados/{idAsignacionCentroSalud}")
    public List<TrabajoCentroSalud> getCentrosSaludAsignados(@PathVariable Long idAsignacionCentroSalud){
        return trabajoCentroSaludService.findCentroSaludAsignados(idAsignacionCentroSalud);
    }

    @GetMapping("/trabajoCentroSalud/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TrabajoCentroSalud trabajoCentroSalud = null;
        Map<String, Object> response = new HashMap<>();

        try {
            trabajoCentroSalud = trabajoCentroSaludService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (trabajoCentroSalud==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TrabajoCentroSalud>(trabajoCentroSalud, HttpStatus.OK);
    }

    @PostMapping("/trabajoCentroSalud")
    public ResponseEntity<?> create(@RequestBody TrabajoCentroSalud trabajoCentroSalud) {

        TrabajoCentroSalud trabajoCentroSaludNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            trabajoCentroSaludNew = trabajoCentroSaludService.save(trabajoCentroSalud);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("trabajoCentroSalud", trabajoCentroSaludNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/trabajoCentroSalud/{id}")
    public ResponseEntity<?> update(@RequestBody TrabajoCentroSalud trabajoCentroSalud, @PathVariable Long id) {
        
        TrabajoCentroSalud trabajoCentroSaludActual = trabajoCentroSaludService.findById(id);
        TrabajoCentroSalud trabajoCentroSaludUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (trabajoCentroSaludActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            trabajoCentroSaludActual.setActivo(trabajoCentroSalud.getActivo());
            
            trabajoCentroSaludUpdate = trabajoCentroSaludService.save(trabajoCentroSalud);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("trabajoCentroSalud", trabajoCentroSaludUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/trabajoCentroSalud/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            trabajoCentroSaludService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
