package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.Paquete;
import bo.gob.bja.suppv.services.IPaqueteService;

@RestController
@RequestMapping("/api")
public class PaqueteRestCtrl {
    @Autowired
    private IPaqueteService paqueteService;
    
    @GetMapping("/paquete")
    public List<Paquete> index(){
        return paqueteService.findAll();
    }

    @GetMapping("paquete/page/{page}/{descripcion}")
    public Page<Paquete> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return paqueteService.findPaquetes(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/paquete/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Paquete paquete = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paquete = paqueteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paquete == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Paquete>(paquete, HttpStatus.OK);
    }

    @PostMapping("/paquete")
    public ResponseEntity<?> create(@RequestBody Paquete paquete) {

        Paquete paqueteNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteNew = paqueteService.save(paquete);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paquete", paqueteNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/paquete/{id}")
    public ResponseEntity<?> update(@RequestBody Paquete paquete, @PathVariable Long id) {
        
        Paquete paqueteActual = paqueteService.findById(id);
        Paquete paqueteUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (paqueteActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            paqueteActual.setEstadoRegistro(paquete.getEstadoRegistro());
            paqueteActual.setDescripcionPaquete(paquete.getDescripcionPaquete());
            paqueteActual.setEstadoPaquete(paquete.getEstadoPaquete());
            paqueteActual.setTipoPaquete(paquete.getTipoPaquete());
            paqueteActual.setConvenioSedem(paquete.getConvenioSedem());
            paqueteUpdate = paqueteService.save(paqueteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("paquete", paqueteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/paquete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            paqueteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
