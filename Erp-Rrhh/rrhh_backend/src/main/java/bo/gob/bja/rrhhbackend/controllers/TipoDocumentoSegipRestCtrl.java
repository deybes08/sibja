package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.TipoDocumentoSegip;
import bo.gob.bja.rrhhbackend.services.ITipoDocumentoSegipService;

@RestController
@RequestMapping("/api")
public class TipoDocumentoSegipRestCtrl {
    
    @Autowired
    private ITipoDocumentoSegipService tipoDocumentoSegipService;
    
    @GetMapping("/tipoDocumentoSegip")
    public List<TipoDocumentoSegip> index(){
        return tipoDocumentoSegipService.findAll();
    }

    @GetMapping("/tipoDocumentoSegip/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoDocumentoSegip tipoDocumentoSegip = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoDocumentoSegip = tipoDocumentoSegipService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoDocumentoSegip==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoDocumentoSegip>(tipoDocumentoSegip, HttpStatus.OK);
    }

    @PostMapping("/tipoDocumentoSegip")
    public ResponseEntity<?> create(@RequestBody TipoDocumentoSegip tipoDocumentoSegip) {
        TipoDocumentoSegip tipoDocumentoSegipNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoDocumentoSegipNew = tipoDocumentoSegipService.save(tipoDocumentoSegip);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoDocumentoSegip", tipoDocumentoSegipNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoDocumentoSegip/{id}")
    public ResponseEntity<?> update(@RequestBody TipoDocumentoSegip tipoDocumentoSegip, @PathVariable Long id) {
        
        TipoDocumentoSegip tipoDocumentoSegipActual = tipoDocumentoSegipService.findById(id);
        TipoDocumentoSegip tipoDocumentoSegipUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoDocumentoSegipActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoDocumentoSegipActual.setAbreviatura(tipoDocumentoSegip.getAbreviatura());
            tipoDocumentoSegipActual.setDescripcion(tipoDocumentoSegip.getDescripcion());
            tipoDocumentoSegipActual.setEstado(tipoDocumentoSegip.getEstado());
            tipoDocumentoSegipUpdate = tipoDocumentoSegipService.save(tipoDocumentoSegipActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoDocumentoSegip", tipoDocumentoSegipUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoDocumentoSegip/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoDocumentoSegipService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
