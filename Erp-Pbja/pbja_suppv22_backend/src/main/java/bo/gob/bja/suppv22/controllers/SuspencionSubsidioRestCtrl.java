package bo.gob.bja.suppv22.controllers;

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

import bo.gob.bja.suppv22.entities.Subsidio;
import bo.gob.bja.suppv22.entities.SuspencionSubsidio;
import bo.gob.bja.suppv22.services.ISuspencionSubsidioService;

@RestController
@RequestMapping("/api")
public class SuspencionSubsidioRestCtrl {
    
    @Autowired
    private ISuspencionSubsidioService suspencionSubsidioService;
    
    @GetMapping("/suspencionSubsidio")
    public List<SuspencionSubsidio> index(){
        return suspencionSubsidioService.findAll();
    }

    @GetMapping("/suspencionSubsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        SuspencionSubsidio suspencionSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            suspencionSubsidio = suspencionSubsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (suspencionSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<SuspencionSubsidio>(suspencionSubsidio, HttpStatus.OK);
    }

    @PostMapping("/suspencionSubsidio")
    public ResponseEntity<?> create(@RequestBody SuspencionSubsidio suspencionSubsidio) {

        SuspencionSubsidio suspencionSubsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            suspencionSubsidioNew = suspencionSubsidioService.save(suspencionSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("suspencionSubsidio", suspencionSubsidioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/suspencionSubsidio/{id}")
    public ResponseEntity<?> update(@RequestBody SuspencionSubsidio suspencionSubsidio, @PathVariable Long id) {
        
        SuspencionSubsidio suspencionSubsidioActual = suspencionSubsidioService.findById(id);
        SuspencionSubsidio suspencionSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (suspencionSubsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            suspencionSubsidioActual.setFechaSuspencion(suspencionSubsidio.getFechaSuspencion());
            suspencionSubsidioActual.setComprobanteCausal(suspencionSubsidio.getComprobanteCausal());
            suspencionSubsidioActual.setSubsidio(suspencionSubsidio.getSubsidio());

            suspencionSubsidioUpdate = suspencionSubsidioService.save(suspencionSubsidioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("suspencionSubsidio", suspencionSubsidioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/suspencionSubsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            suspencionSubsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @GetMapping("/suspencionSubsidio/subsidio/{subsidio}")
    public ResponseEntity<?> getSuspencionSubsidioPorSubsidio(@PathVariable Subsidio subsidio){
        
        SuspencionSubsidio suspencionSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            suspencionSubsidio = suspencionSubsidioService.findBySubsidio(subsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "OK");
        response.put("suspencionSubsidio", suspencionSubsidio);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
