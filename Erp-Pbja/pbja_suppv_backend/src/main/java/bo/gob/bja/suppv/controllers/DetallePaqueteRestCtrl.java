package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.DetallePaquete;
import bo.gob.bja.suppv.entities.Paquete;
import bo.gob.bja.suppv.services.IDetallePaqueteService;

@RestController
@RequestMapping("/api")
public class DetallePaqueteRestCtrl {
    
    @Autowired
    private IDetallePaqueteService detallePaqueteService;
    
    @GetMapping("/detallePaquete")
    public List<DetallePaquete> index(){
        return detallePaqueteService.findAll();
    }

    //@GetMapping("detallePaquete/page/{page}/{idPaquete}")
    //public Page<DetallePaquete> index(@PathVariable Integer page, @PathVariable String idPaquete){  
    //    if(idPaquete.isEmpty()){
    //        idPaquete="0";
    //    }      
    //    return detallePaqueteService.findDetallePaquete_IdPaquete(idPaquete, PageRequest.of(page, 10));
    //}
    
    @GetMapping("/detallePaquete/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DetallePaquete detallePaquete = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detallePaquete = detallePaqueteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detallePaquete == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<DetallePaquete>(detallePaquete, HttpStatus.OK);
    }

    @PostMapping("/detallePaquete")
    public ResponseEntity<?> create(@RequestBody DetallePaquete detallePaquete) {

        DetallePaquete detallePaqueteNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detallePaqueteNew = detallePaqueteService.save(detallePaquete);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detallePaquete", detallePaqueteNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detallePaquete/{id}")
    public ResponseEntity<?> update(@RequestBody DetallePaquete detallePaquete, @PathVariable Long id) {
        
        DetallePaquete detallePaqueteActual = detallePaqueteService.findById(id);
        DetallePaquete detallePaqueteUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (detallePaqueteActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            detallePaqueteActual.setEstadoRegistro(detallePaquete.getEstadoRegistro());
            detallePaqueteActual.setCantidad(detallePaquete.getCantidad());

            detallePaqueteUpdate = detallePaqueteService.save(detallePaqueteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detallePaquete", detallePaqueteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/detallePaquete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            detallePaqueteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/detallePaquete/listaProductoPaquete/{paquete}")
    public List<DetallePaquete> listaProductoPaquete(@PathVariable Paquete paquete){
        return detallePaqueteService.findByPaquete(paquete);
    }
}
