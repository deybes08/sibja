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

import bo.gob.bja.suppv22.entities.EntregaPaquete;
import bo.gob.bja.suppv22.entities.PaqueteHabilitado;
import bo.gob.bja.suppv22.services.IEntregaPaqueteService;

@RestController
@RequestMapping("/api")
public class EntregaPaqueteRestCtrl {
    
    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;
    
    @GetMapping("/entregaPaquete")
    public List<EntregaPaquete> index(){
        return entregaPaqueteService.findAll();
    }

    @GetMapping("/entregaPaquete/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        EntregaPaquete entregaPaquete = null;
        Map<String, Object> response = new HashMap<>();

        try {
            entregaPaquete = entregaPaqueteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (entregaPaquete == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<EntregaPaquete>(entregaPaquete, HttpStatus.OK);
    }

    @PostMapping("/entregaPaquete")
    public ResponseEntity<?> create(@RequestBody EntregaPaquete entregaPaquete) {

        EntregaPaquete entregaPaqueteNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            entregaPaqueteNew = entregaPaqueteService.save(entregaPaquete);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("entregaPaquete", entregaPaqueteNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/entregaPaquete/{id}")
    public ResponseEntity<?> update(@RequestBody EntregaPaquete entregaPaquete, @PathVariable Long id) {
        
        EntregaPaquete entregaPaqueteActual = entregaPaqueteService.findById(id);
        EntregaPaquete entregaPaqueteUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (entregaPaqueteActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            entregaPaqueteActual.setFechaEntrega(entregaPaquete.getFechaEntrega());
            entregaPaqueteActual.setHoraEntrega(entregaPaquete.getHoraEntrega());
            entregaPaqueteActual.setNroDistribucion(entregaPaquete.getNroDistribucion());
            entregaPaqueteActual.setEntregadoBrigada(entregaPaquete.getEntregadoBrigada());
            entregaPaqueteActual.setPaqueteHabilitado(entregaPaquete.getPaqueteHabilitado());
            entregaPaqueteActual.setPuntoDistribucionSedem(entregaPaquete.getPuntoDistribucionSedem());

            entregaPaqueteUpdate = entregaPaqueteService.save(entregaPaqueteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("entregaPaquete", entregaPaqueteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/entregaPaquete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            entregaPaqueteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/entregaPaquete/paqueteHabilitado/{idPaqueteHabilitado}")
    public ResponseEntity<?> findByPaqueteHabilitado(@PathVariable Long idPaqueteHabilitado){
        
        EntregaPaquete entregaPaquete = null;
        Map<String, Object> response = new HashMap<>();

        try {
            entregaPaquete = entregaPaqueteService.findByPaqueteHabilitado(idPaqueteHabilitado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (entregaPaquete == null) {
            response.put("mensaje", "El Id: ".concat(idPaqueteHabilitado.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } 

        response.put("mensaje", "OK");
        response.put("entregaPaquete", entregaPaquete);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
