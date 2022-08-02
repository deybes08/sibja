package bo.gob.bja.pbja.controllers;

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

import bo.gob.bja.pbja.entities.Inscripcion;
import bo.gob.bja.pbja.services.IInscripcionService;

@RestController
@RequestMapping("/api")
public class InscripcionRestCtrl {
    
    @Autowired
    private IInscripcionService inscripcionService;
    
    @GetMapping("/inscripcion")
    public List<Inscripcion> index(){
        return inscripcionService.findAll();
    }

    @GetMapping("/inscripcion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Inscripcion inscripcion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            inscripcion = inscripcionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (inscripcion == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Inscripcion>(inscripcion, HttpStatus.OK);
    }

    @PostMapping("/inscripcion")
    public ResponseEntity<?> create(@RequestBody Inscripcion inscripcion) {

        Inscripcion inscripcionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            inscripcionNew = inscripcionService.save(inscripcion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("inscripcion", inscripcionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/inscripcion/{id}")
    public ResponseEntity<?> update(@RequestBody Inscripcion inscripcion, @PathVariable Long id) {
        
        Inscripcion inscripcionActual = inscripcionService.findById(id);
        Inscripcion inscripcionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (inscripcionActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            inscripcionActual.setFechaInscripcion(inscripcion.getFechaInscripcion());
            inscripcionActual.setBeneficioCompleto(inscripcion.getBeneficioCompleto());
            inscripcionActual.setEstado(inscripcion.getEstado());

            inscripcionUpdate = inscripcionService.save(inscripcionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("inscripcion", inscripcionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/inscripcion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            inscripcionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
