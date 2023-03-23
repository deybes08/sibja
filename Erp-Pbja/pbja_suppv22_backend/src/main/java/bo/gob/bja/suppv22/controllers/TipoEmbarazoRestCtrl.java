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

import bo.gob.bja.suppv22.entities.TipoEmbarazo;
import bo.gob.bja.suppv22.services.ITipoEmbarazoService;

@RestController
@RequestMapping("/api")
public class TipoEmbarazoRestCtrl {
    
    @Autowired
    private ITipoEmbarazoService tipoEmbarazoService;
    
    @GetMapping("/tipoEmbarazo")
    public List<TipoEmbarazo> index(){
        return tipoEmbarazoService.findAll();
    }

    @GetMapping("/tipoEmbarazo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoEmbarazo tipoEmbarazo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoEmbarazo = tipoEmbarazoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoEmbarazo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoEmbarazo>(tipoEmbarazo, HttpStatus.OK);
    }

    @PostMapping("/tipoEmbarazo")
    public ResponseEntity<?> create(@RequestBody TipoEmbarazo tipoEmbarazo) {

        TipoEmbarazo tipoEmbarazoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoEmbarazoNew = tipoEmbarazoService.save(tipoEmbarazo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoEmbarazo", tipoEmbarazoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoEmbarazo/{id}")
    public ResponseEntity<?> update(@RequestBody TipoEmbarazo tipoEmbarazo, @PathVariable Long id) {
        
        TipoEmbarazo tipoEmbarazoActual = tipoEmbarazoService.findById(id);
        TipoEmbarazo tipoEmbarazoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoEmbarazoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoEmbarazoActual.setAbreviatura(tipoEmbarazo.getAbreviatura());
            tipoEmbarazoActual.setDescripcion(tipoEmbarazo.getDescripcion());
            tipoEmbarazoActual.setEstado(tipoEmbarazo.getEstado());

            tipoEmbarazoUpdate = tipoEmbarazoService.save(tipoEmbarazoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoEmbarazo", tipoEmbarazoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoEmbarazo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoEmbarazoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("tipoEmbarazo/page/{page}/{descripcion}")
    public Page<TipoEmbarazo> index(@PathVariable Integer page, @PathVariable String descripcion){
        if( descripcion.equals("*")) {
            descripcion = "%";
        }
        return tipoEmbarazoService.findTipoEmbarazoByDescripcion(descripcion.toUpperCase(), PageRequest.of(page, 10));
    }
}
