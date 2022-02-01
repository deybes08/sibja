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

import bo.gob.presidencia.rrhhbackend.entities.TipoTolerancia;
import bo.gob.presidencia.rrhhbackend.services.ITipoToleranciaService;

@RestController
@RequestMapping("/api")
public class TipoToleranciaRestCtrl {
    
    @Autowired
    private ITipoToleranciaService tipoToleranciaService;
    
    @GetMapping("/tipoTolerancia")
    public List<TipoTolerancia> index(){
        return tipoToleranciaService.findAll();
    }

    @GetMapping("/tipoTolerancia/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoTolerancia tipoTolerancia = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoTolerancia = tipoToleranciaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoTolerancia==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoTolerancia>(tipoTolerancia, HttpStatus.OK);
    }

    @PostMapping("/tipoTolerancia")
    public ResponseEntity<?> create(@RequestBody TipoTolerancia tipoTolerancia) {
        TipoTolerancia tipoTolerancianew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoTolerancianew = tipoToleranciaService.save(tipoTolerancia);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoTolerancia", tipoTolerancianew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoTolerancia/{id}")
    public ResponseEntity<?> update(@RequestBody TipoTolerancia tipoTolerancia, @PathVariable Long id) {
        
        TipoTolerancia tipoToleranciaActual = tipoToleranciaService.findById(id);
        TipoTolerancia tipoToleranciaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoToleranciaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoToleranciaActual.setDescripcion(tipoTolerancia.getDescripcion());
            tipoToleranciaActual.setDuracionMinutos(tipoTolerancia.getDuracionMinutos());
            tipoToleranciaActual.setEstado(tipoTolerancia.getEstado());
            tipoToleranciaUpdate = tipoToleranciaService.save(tipoToleranciaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoTolerancia", tipoToleranciaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoTolerancia/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoToleranciaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
