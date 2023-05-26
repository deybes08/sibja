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

import bo.gob.bja.suppv.entities.Causa;
import bo.gob.bja.suppv.services.ICausaService;

@RestController
@RequestMapping("/api")
public class CausaRestCtrl {
    
    @Autowired
    private ICausaService causaService;
    
    @GetMapping("/causa")
    public List<Causa> index(){
        return causaService.findAll();
    }

    @GetMapping("/causa/activos/{tipo}")
    public List<Causa> findCausaActivos(@PathVariable String tipo){
        return causaService.findByEstadoTrueAndTipo(tipo);
    }

    @GetMapping("causa/page/{page}/{descripcion}")
    public Page<Causa> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return causaService.findAllCausasWithPagination(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/causa/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Causa causa = null;
        Map<String, Object> response = new HashMap<>();

        try {
            causa = causaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (causa == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Causa>(causa, HttpStatus.OK);
    }

    @PostMapping("/causa")
    public ResponseEntity<?> create(@RequestBody Causa causa) {

        Causa causaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            causaNew = causaService.save(causa);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("causa", causaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/causa/{id}")
    public ResponseEntity<?> update(@RequestBody Causa causa, @PathVariable Long id) {
        
        Causa causaActual = causaService.findById(id);
        Causa causaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (causaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            causaActual.setAbreviatura(causa.getAbreviatura());
            causaActual.setDescripcion(causa.getDescripcion());
            causaActual.setEstado(causa.getEstado());
            causaActual.setTipo(causa.getTipo());

            causaUpdate = causaService.save(causaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("causa", causaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/causa/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            causaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
