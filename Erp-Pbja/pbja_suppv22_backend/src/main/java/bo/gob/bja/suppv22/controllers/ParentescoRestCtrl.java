package bo.gob.bja.suppv22.controllers;

import java.util.HashMap;
import java.util.List;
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

import bo.gob.bja.suppv22.entities.Parentesco;
import bo.gob.bja.suppv22.services.IParentescoService;

@RestController
@RequestMapping("/api")
public class ParentescoRestCtrl {
    
    @Autowired
    private IParentescoService parentescoService;
    
    @GetMapping("/parentesco")
    public List<Parentesco> index(){
        return parentescoService.findAll();
    }

    @GetMapping("parentesco/page/{page}/{descripcion}")
    public Page<Parentesco> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return parentescoService.findParentescos(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/parentesco/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Parentesco parentesco = null;
        Map<String, Object> response = new HashMap<>();

        try {
            parentesco = parentescoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (parentesco == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Parentesco>(parentesco, HttpStatus.OK);
    }

    @PostMapping("/parentesco")
    public ResponseEntity<?> create(@RequestBody Parentesco parentesco) {

        Parentesco parentescoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            parentescoNew = parentescoService.save(parentesco);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("parentesco", parentescoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/parentesco/{id}")
    public ResponseEntity<?> update(@RequestBody Parentesco parentesco, @PathVariable Long id) {
        
        Parentesco parentescoActual = parentescoService.findById(id);
        Parentesco parentescoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (parentescoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            parentescoActual.setEstado(parentesco.getEstado());
            parentescoActual.setDescripcionParentesco(parentesco.getDescripcionParentesco());

            parentescoUpdate = parentescoService.save(parentescoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("parentesco", parentescoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/parentesco/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            parentescoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
