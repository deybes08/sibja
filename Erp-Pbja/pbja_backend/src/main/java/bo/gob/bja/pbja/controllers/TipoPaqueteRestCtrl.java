package bo.gob.bja.pbja.controllers;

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

import bo.gob.bja.pbja.entities.TipoPaquete;
import bo.gob.bja.pbja.services.ITipoPaqueteService;

@RestController
@RequestMapping("/api")
public class TipoPaqueteRestCtrl {
    
    @Autowired
    private ITipoPaqueteService tipoPaqueteService;
    
    @GetMapping("/tipoPaquete")
    public List<TipoPaquete> index(){
        return tipoPaqueteService.findAll();
    }

    @GetMapping("tipoPaquete/page/{page}/{descripcion}")
    public Page<TipoPaquete> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return tipoPaqueteService.findTipoPaquetes(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/tipoPaquete/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoPaquete tipoPaquete = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoPaquete = tipoPaqueteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoPaquete == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoPaquete>(tipoPaquete, HttpStatus.OK);
    }

    @PostMapping("/tipoPaquete")
    public ResponseEntity<?> create(@RequestBody TipoPaquete tipoPaquete) {

        TipoPaquete tipoPaqueteNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoPaqueteNew = tipoPaqueteService.save(tipoPaquete);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoPaquete", tipoPaqueteNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoPaquete/{id}")
    public ResponseEntity<?> update(@RequestBody TipoPaquete tipoPaquete, @PathVariable Long id) {
        
        TipoPaquete tipoPaqueteActual = tipoPaqueteService.findById(id);
        TipoPaquete tipoPaqueteUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoPaqueteActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoPaqueteActual.setEstado(tipoPaquete.getEstado());
            tipoPaqueteActual.setDiasLimiteRecojo(tipoPaquete.getDiasLimiteRecojo());
            tipoPaqueteActual.setDescripcionTipoPaquete(tipoPaquete.getDescripcionTipoPaquete());

            tipoPaqueteUpdate = tipoPaqueteService.save(tipoPaqueteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoPaquete", tipoPaqueteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoPaquete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoPaqueteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
