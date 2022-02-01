package bo.gob.presidencia.rrhhbackend.controllers;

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

import bo.gob.presidencia.rrhhbackend.entities.TipoContrato;
import bo.gob.presidencia.rrhhbackend.services.ITipoContratoService;

@RestController
@RequestMapping("/api")
public class TipoContratoRestCtrl {
    
    @Autowired
    private ITipoContratoService tipoContratoService;
    
    @GetMapping("/tipoContrato")
    public List<TipoContrato> index(){
        return tipoContratoService.findAll();
    }

    @GetMapping("/tipoContrato/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoContrato tipoContrato = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoContrato = tipoContratoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoContrato==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoContrato>(tipoContrato, HttpStatus.OK);
    }

    @PostMapping("/tipoContrato")
    public ResponseEntity<?> create(@RequestBody TipoContrato tipoContrato) {
        TipoContrato tipoContratonew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoContratonew = tipoContratoService.save(tipoContrato);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoContrato", tipoContratonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoContrato/{id}")
    public ResponseEntity<?> update(@RequestBody TipoContrato tipoContrato, @PathVariable Long id) {
        
        TipoContrato tipoContratoActual = tipoContratoService.findById(id);
        TipoContrato tipoContratoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoContratoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoContratoActual.setEstado(tipoContrato.getEstado());
            tipoContratoActual.setTipoContrato(tipoContrato.getTipoContrato());
            tipoContratoUpdate = tipoContratoService.save(tipoContratoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoContrato", tipoContratoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoContrato/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoContratoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
