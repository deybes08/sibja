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

import bo.gob.bja.suppv22.entities.TipoBeneficiario;
import bo.gob.bja.suppv22.services.ITipoBeneficiarioService;

@RestController
@RequestMapping("/api")
public class TipoBeneficiarioRestCtrl {
    
    @Autowired
    private ITipoBeneficiarioService tipoBeneficiarioService;
    
    @GetMapping("/tipoBeneficiario")
    public List<TipoBeneficiario> index(){
        return tipoBeneficiarioService.findAll();
    }

    @GetMapping("tipoBeneficiario/page/{page}/{descripcion}")
    public Page<TipoBeneficiario> index(@PathVariable Integer page, @PathVariable String descripcion){
        if( descripcion.equals("*")) {
            descripcion = "%";
        }
        return tipoBeneficiarioService.findTipoBeneficiarioByDescripcion(descripcion.toUpperCase(), PageRequest.of(page, 10));
    }

    @GetMapping("/tipoBeneficiario/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoBeneficiario tipoBeneficiario = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoBeneficiario = tipoBeneficiarioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoBeneficiario == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoBeneficiario>(tipoBeneficiario, HttpStatus.OK);
    }

    @PostMapping("/tipoBeneficiario")
    public ResponseEntity<?> create(@RequestBody TipoBeneficiario tipoBeneficiario) {

        TipoBeneficiario tipoBeneficiarioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoBeneficiarioNew = tipoBeneficiarioService.save(tipoBeneficiario);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoBeneficiario", tipoBeneficiarioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoBeneficiario/{id}")
    public ResponseEntity<?> update(@RequestBody TipoBeneficiario tipoBeneficiario, @PathVariable Long id) {
        
        TipoBeneficiario tipoBeneficiarioActual = tipoBeneficiarioService.findById(id);
        TipoBeneficiario tipoBeneficiarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoBeneficiarioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoBeneficiarioActual.setAbreviatura(tipoBeneficiario.getAbreviatura());
            tipoBeneficiarioActual.setDescripcion(tipoBeneficiario.getDescripcion());
            tipoBeneficiarioActual.setEstado(tipoBeneficiario.getEstado());

            tipoBeneficiarioUpdate = tipoBeneficiarioService.save(tipoBeneficiarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoBeneficiario", tipoBeneficiarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoBeneficiario/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoBeneficiarioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
