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

import bo.gob.bja.rrhhbackend.entities.TipoDocumento;
import bo.gob.bja.rrhhbackend.services.ITipoDocumentoService;

@RestController
@RequestMapping("/api")
public class TipoDocumentoRestCtrl {
    
    @Autowired
    private ITipoDocumentoService tipoDocumentoService;
    
    @GetMapping("/tipodocumento")
    public List<TipoDocumento> index(){
        return tipoDocumentoService.findByEstadoRegistro(Boolean.TRUE);
    }

    @GetMapping("/tipodocumento/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoDocumento tipoDocumento = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoDocumento = tipoDocumentoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoDocumento==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoDocumento>(tipoDocumento, HttpStatus.OK);
    }

    @PostMapping("/tipodocumento")
    public ResponseEntity<?> create(@RequestBody TipoDocumento tipoDocumento) {
        TipoDocumento tipoDocumentoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoDocumentoNew = tipoDocumentoService.save(tipoDocumento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoDocumento", tipoDocumentoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipodocumento/{id}")
    public ResponseEntity<?> update(@RequestBody TipoDocumento tipoDocumento, @PathVariable Long id) {
        
        TipoDocumento tipoDocumentoActual = tipoDocumentoService.findById(id);
        TipoDocumento tipoDocumentoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoDocumentoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoDocumento.setTipoDocumento(tipoDocumento.getTipoDocumento());
            tipoDocumentoUpdate = tipoDocumentoService.save(tipoDocumento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoDocumento", tipoDocumentoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipodocumento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoDocumentoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
