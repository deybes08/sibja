package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import bo.gob.bja.suppv.entities.DetalleActivacion;
import bo.gob.bja.suppv.services.IDetalleActivacionService;

@Service
public class DetalleActivacionRestCtrl {
    
    @Autowired
    private IDetalleActivacionService detalleActivacionService;

    @GetMapping("/detalleActivacion")
    public List<DetalleActivacion> index() {
        return detalleActivacionService.findAll();
    }
    
    @GetMapping("/detalleActivacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        DetalleActivacion detalleActivacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleActivacion = detalleActivacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detalleActivacion == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(detalleActivacion, HttpStatus.OK);
    }

    @PostMapping("/detalleActivacion")
    public ResponseEntity<?> create(@RequestBody DetalleActivacion detalleActivacion) {

        DetalleActivacion detalleActivacionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleActivacionNew = detalleActivacionService.save(detalleActivacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detalleActivacion", detalleActivacionNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detalleActivacion/{id}")
    public ResponseEntity<?> update(@RequestBody DetalleActivacion detalleActivacion, @PathVariable Long id) {

        DetalleActivacion detalleActivacionActual = detalleActivacionService.findById(id);
        DetalleActivacion detalleActivacionUpdate = null;
        
        Map<String, Object> response = new HashMap<>();

        if (detalleActivacionActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {

            detalleActivacionUpdate = detalleActivacionService.save(detalleActivacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleActivacion", detalleActivacionUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/detalleActivacion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            detalleActivacionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
