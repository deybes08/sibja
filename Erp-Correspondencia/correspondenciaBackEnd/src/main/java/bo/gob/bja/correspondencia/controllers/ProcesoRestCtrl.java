package bo.gob.presidencia.correspondencia.controllers;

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

import bo.gob.presidencia.correspondencia.entities.Proceso;
import bo.gob.presidencia.correspondencia.services.IProcesoService;

@RestController
@RequestMapping("/api")
public class ProcesoRestCtrl {
    
    @Autowired
    private IProcesoService procesoService;
    
    @GetMapping("/proceso")
    public List<Proceso> index(){
        return procesoService.findAll();
    }

    @GetMapping("/proceso/{page}/{proceso}")
    public Page<Proceso> buscarProceso(@PathVariable Integer page, @PathVariable String proceso){
        return procesoService.buscarProceso(proceso, PageRequest.of(page, 10));
    }

    @GetMapping("/proceso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Proceso proceso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            proceso = procesoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (proceso==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Proceso>(proceso, HttpStatus.OK);
    }

    @PostMapping("/proceso")
    public ResponseEntity<?> create(@RequestBody Proceso proceso) {

        Proceso procesoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            procesoNew = procesoService.save(proceso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("proceso", procesoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/proceso/{id}")
    public ResponseEntity<?> update(@RequestBody Proceso proceso, @PathVariable Long id) {
        
        Proceso procesoActual = procesoService.findById(id);
        Proceso procesoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (procesoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            procesoActual.setProceso(proceso.getProceso()); 
            procesoActual.setEstado(proceso.getEstado());
            procesoActual.setEstadoRegistro(proceso.getEstadoRegistro());      
            
            procesoUpdate = procesoService.save(procesoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("proceso", procesoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/proceso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        
        Map<String, Object> response = new HashMap<>();
        try {
            procesoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
