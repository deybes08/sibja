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

import bo.gob.presidencia.rrhhbackend.entities.TipoInfraccion;
import bo.gob.presidencia.rrhhbackend.services.ITipoInfraccionService;

@RestController
@RequestMapping("/api")
public class TipoInfraccionRestCtrl {
    
    @Autowired
    private ITipoInfraccionService tipoInfraccionService;
    
    @GetMapping("/tipoInfraccion")
    public List<TipoInfraccion> index(){
        return tipoInfraccionService.findAll();
    }

    @GetMapping("/tipoInfraccion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoInfraccion tipoInfraccion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoInfraccion = tipoInfraccionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoInfraccion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoInfraccion>(tipoInfraccion, HttpStatus.OK);
    }

    @PostMapping("/tipoInfraccion")
    public ResponseEntity<?> create(@RequestBody TipoInfraccion tipoInfraccion) {
        TipoInfraccion tipoInfraccionnew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoInfraccionnew = tipoInfraccionService.save(tipoInfraccion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoInfraccion", tipoInfraccionnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoInfraccion/{id}")
    public ResponseEntity<?> update(@RequestBody TipoInfraccion tipoInfraccion, @PathVariable Long id) {
        
        TipoInfraccion tipoInfraccionActual = tipoInfraccionService.findById(id);
        TipoInfraccion tipoInfraccionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoInfraccionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoInfraccionActual.setContinuidad(tipoInfraccion.getContinuidad());
            tipoInfraccionActual.setDescripcion(tipoInfraccion.getDescripcion());
            tipoInfraccionActual.setDesdeMin(tipoInfraccion.getDesdeMin());
            tipoInfraccionActual.setDias(tipoInfraccion.getDias());
            tipoInfraccionActual.setHastaMin(tipoInfraccion.getHastaMin());
            tipoInfraccionActual.setNroRepeticiones(tipoInfraccion.getNroRepeticiones());
            tipoInfraccionActual.setTipoSancion(tipoInfraccion.getTipoSancion());
            tipoInfraccionUpdate = tipoInfraccionService.save(tipoInfraccionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoInfraccion", tipoInfraccionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoInfraccion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoInfraccionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
