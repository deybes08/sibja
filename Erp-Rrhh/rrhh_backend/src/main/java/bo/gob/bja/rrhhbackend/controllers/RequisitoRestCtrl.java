package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.Requisito;
import bo.gob.bja.rrhhbackend.services.IRequisitoService;

@RestController
@RequestMapping("/api")
public class RequisitoRestCtrl {
    
    @Autowired
    private IRequisitoService requisitoService;
    
    @GetMapping("/requisito")
    public List<Requisito> index(){
        return requisitoService.findAll();
    }

    @GetMapping("/requisito/{page}/{descripcion}")
    public Page<Requisito> index(@PathVariable Integer page, @PathVariable String descripcion){

        if( descripcion.isEmpty() || descripcion.equals("*") ){
            descripcion = "%";
        }
        Page<Requisito> requisito = requisitoService.findByDescripcion(descripcion, PageRequest.of(page, 10));

        if(requisito.isEmpty() && page!=0){
            requisito = requisitoService.findByDescripcion(descripcion, PageRequest.of(0, 10));
        }
        
        return requisito;
    }

    @GetMapping("/requisito/sinAsignar/{idGestion}")
    public List<Requisito> findByGestionSinAsignar(@PathVariable Long idGestion){
        return requisitoService.findByGestionSinAsignar(idGestion);
    }

    @GetMapping("/requisito/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Requisito requisito = null;
        Map<String, Object> response = new HashMap<>();

        try {
            requisito = requisitoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (requisito==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Requisito>(requisito, HttpStatus.OK);
    }

    @PostMapping("/requisito")
    public ResponseEntity<?> create(@RequestBody Requisito requisito) {
        Requisito requisitoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            requisitoNew = requisitoService.save(requisito);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("requisito", requisitoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/requisito/{id}")
    public ResponseEntity<?> update(@RequestBody Requisito requisito, @PathVariable Long id) {
        
        Requisito requisitoActual = requisitoService.findById(id);
        Requisito requisitoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (requisitoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            requisitoActual.setAbreviatura(requisito.getAbreviatura());
            requisitoActual.setDescripcion(requisito.getDescripcion());
            requisitoActual.setEstado(requisito.getEstado());
            
            requisitoUpdate = requisitoService.save(requisitoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("requisito", requisitoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/requisito/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            requisitoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
