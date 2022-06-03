package bo.gob.bja.pbja.controllers;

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

import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.services.IControlSubsidioService;

@RestController
@RequestMapping("/api")
public class ControlSubsidioRestCtrl {
    
    @Autowired
    private IControlSubsidioService controlSubsidioService;
    
    @GetMapping("/controlSubsidio")
    public List<ControlSubsidio> index(){
        return controlSubsidioService.findAll();
    }

    @GetMapping("/controlSubsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        ControlSubsidio controlSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            controlSubsidio = controlSubsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (controlSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<ControlSubsidio>(controlSubsidio, HttpStatus.OK);
    }

    @PostMapping("/controlSubsidio")
    public ResponseEntity<?> create(@RequestBody ControlSubsidio controlSubsidio) {

        ControlSubsidio controlSubsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            controlSubsidioNew = controlSubsidioService.save(controlSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("controlSubsidio", controlSubsidioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/controlSubsidio/{id}")
    public ResponseEntity<?> update(@RequestBody ControlSubsidio controlSubsidio, @PathVariable Long id) {
        
        ControlSubsidio controlSubsidioActual = controlSubsidioService.findById(id);
        ControlSubsidio controlSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (controlSubsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            controlSubsidioActual.setControlMadre(controlSubsidio.getControlMadre());
            controlSubsidioActual.setSubsidio(controlSubsidio.getSubsidio());

            controlSubsidioUpdate = controlSubsidioService.save(controlSubsidioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleCausa", controlSubsidioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/controlSubsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            controlSubsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @GetMapping("/controlSubsidio/subsidio/{Subsidio}")
    public List<Subsidio> listaProductoCausa(@PathVariable Subsidio subsidio){
        return controlSubsidioService.findBySubsidio(subsidio);
    }

}
