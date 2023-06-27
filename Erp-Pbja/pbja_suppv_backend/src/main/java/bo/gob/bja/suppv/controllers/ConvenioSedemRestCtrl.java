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

import bo.gob.bja.suppv.entities.ConvenioSedem;
import bo.gob.bja.suppv.services.IConvenioSedemService;

@RestController
@RequestMapping("/api")
public class ConvenioSedemRestCtrl {
    
    @Autowired
    private IConvenioSedemService convenioSedemService;
    
    @GetMapping("/convenioSedem")
    public List<ConvenioSedem> index(){
        return convenioSedemService.findAll();
    }

    @GetMapping("convenioSedem/page/{page}/{descripcion}")
    public Page<ConvenioSedem> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return convenioSedemService.findConveniosSedem(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/convenioSedem/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        ConvenioSedem convenioSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            convenioSedem = convenioSedemService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (convenioSedem == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<ConvenioSedem>(convenioSedem, HttpStatus.OK);
    }

    @PostMapping("/convenioSedem")
    public ResponseEntity<?> create(@RequestBody ConvenioSedem convenioSedem) {

        ConvenioSedem convenioSedemNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            convenioSedemNew = convenioSedemService.save(convenioSedem);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("convenioSedem", convenioSedemNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/convenioSedem/{id}")
    public ResponseEntity<?> update(@RequestBody ConvenioSedem convenioSedem, @PathVariable Long id) {
        
        ConvenioSedem convenioSedemActual = convenioSedemService.findById(id);
        ConvenioSedem convenioSedemUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (convenioSedemActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            convenioSedemActual.setEstadoRegistro(convenioSedem.getEstadoRegistro());
            convenioSedemActual.setDescripcionConvenio(convenioSedem.getDescripcionConvenio());

            convenioSedemUpdate = convenioSedemService.save(convenioSedemActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("conveioSedem", convenioSedemUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/convenioSedem/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            convenioSedemService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
