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

import bo.gob.presidencia.rrhhbackend.entities.TipoSancion;
import bo.gob.presidencia.rrhhbackend.services.ITipoSancionService;

@RestController
@RequestMapping("/api")
public class TipoSancionRestCtrl {
    
    @Autowired
    private ITipoSancionService tipoSancionService;
    
    @GetMapping("/tipoSancion")
    public List<TipoSancion> index(){
        return tipoSancionService.findAll();
    }

    @GetMapping("/tipoSancion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoSancion tipoSancion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoSancion = tipoSancionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoSancion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoSancion>(tipoSancion, HttpStatus.OK);
    }

    @PostMapping("/tipoSancion")
    public ResponseEntity<?> create(@RequestBody TipoSancion tipoSancion) {
        TipoSancion tipoSancionnew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoSancionnew = tipoSancionService.save(tipoSancion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoSancion", tipoSancionnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoSancion/{id}")
    public ResponseEntity<?> update(@RequestBody TipoSancion tipoSancion, @PathVariable Long id) {
        
        TipoSancion tipoSancionActual = tipoSancionService.findById(id);
        TipoSancion tipoSancionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoSancionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoSancionActual.setDescripcion(tipoSancion.getDescripcion());
            tipoSancionActual.setDiasHaber(tipoSancion.getDiasHaber());
            tipoSancionActual.setEstado(tipoSancion.getEstado());
            tipoSancionActual.setTipoInfraccion(tipoSancion.getTipoInfraccion());
            tipoSancionUpdate = tipoSancionService.save(tipoSancionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoSancion", tipoSancionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoSancion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoSancionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
