package bo.gob.bja.registrarSistema.controllers;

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

import bo.gob.bja.registrarSistema.entities.Pais;
import bo.gob.bja.registrarSistema.services.IPaisService;

@RestController
@RequestMapping("/api")
public class PaisRestCtrl {
    
    @Autowired
    private IPaisService paisService;
    
    @GetMapping("/pais")
    public List<Pais> index(){
        return paisService.findAll();
    }

    @GetMapping("/pais/habilitados")
    public List<Pais> paisesHabilitados(){
        return paisService.findByEstadoTrue();
    }

    @GetMapping("/pais/page/{page}/{descripcion}")
    public Page<Pais> findByDescripcion(@PathVariable Integer page, @PathVariable String descripcion){
        if( descripcion.equals("*")) {
            descripcion = "%";
        }
        return paisService.findByDescripcion(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/pais/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Pais pais = null;
        Map<String, Object> response = new HashMap<>();

        try {
            pais = paisService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (pais==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Pais>(pais, HttpStatus.OK);
    }

    @PostMapping("/pais")
    public ResponseEntity<?> create(@RequestBody Pais pais) {
        Pais paisNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paisNew = paisService.save(pais);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("pais", paisNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/pais/{id}")
    public ResponseEntity<?> update(@RequestBody Pais pais, @PathVariable Long id) {
        
        Pais paisActual = paisService.findById(id);
        Pais paisUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (paisActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            paisActual.setEstado(pais.getEstado());
            paisActual.setDescripcionPais(pais.getDescripcionPais());

            paisUpdate = paisService.save(paisActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("pais", paisUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/pais/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            paisService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
