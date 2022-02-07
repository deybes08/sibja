
package bo.gob.presidencia.appeo.controllers;

import bo.gob.presidencia.appeo.entities.Entidad;
import bo.gob.presidencia.appeo.services.IEntidadService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EntidadRestCtrl {
    
    @Autowired
    private IEntidadService entidadService;
    
    @GetMapping("/entidad")
    public List<Entidad> index(){
        return entidadService.findByEstadoRegistro();
    }
    
    @GetMapping("entidad/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Entidad entidad = null;
        Map<String, Object> response = new HashMap<>();
        try {
            entidad = entidadService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (entidad == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Entidad>(entidad, HttpStatus.OK);
    }
    

    @PostMapping("/entidad")
    public ResponseEntity<?> create(@RequestBody Entidad entidad) {
        Entidad entidadnew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            entidadnew = entidadService.save(entidad);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Entidad", entidadnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/entidad/{id}")
    public ResponseEntity<?> update (@RequestBody Entidad entidad, @PathVariable Long id){
        
        Entidad entidadActual = entidadService.findById(id);
        Entidad entidadUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (entidadActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            entidadActual.setCodigo(entidad.getCodigo());
            entidadActual.setSigla(entidad.getSigla());
            entidadActual.setDescripcion(entidad.getDescripcion());            
            entidadActual.setEstadoRegistro(entidad.getEstadoRegistro());
            entidadUpdate = entidadService.save(entidadActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Entidad", entidadUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    
}
