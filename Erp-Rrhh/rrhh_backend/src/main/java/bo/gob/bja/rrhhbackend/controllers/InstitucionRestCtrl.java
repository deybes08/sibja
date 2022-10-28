package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.Institucion;
import bo.gob.bja.rrhhbackend.services.IInstitucionService;

@RestController
@RequestMapping("/api")
public class InstitucionRestCtrl {
    
    @Autowired
    private IInstitucionService institucionService;
    
    @GetMapping("/institucion")
    public List<Institucion> index(){
        return institucionService.findAll();
    }

    @GetMapping("/institucion/page/{page}/{descripcion}")
    public Page<Institucion> findByDescripcion(@PathVariable Integer page, @PathVariable String descripcion){

        if( descripcion.equals("*") ){
            descripcion = "%";
        }

        Page<Institucion> institucion = institucionService.findByDescripcion(descripcion, PageRequest.of(page, 10));

        if (institucion.isEmpty() && page != 0) {
            institucion = institucionService.findByDescripcion(descripcion, PageRequest.of(0, 10));
        }
        return institucion;
    }

    @GetMapping("/institucion/centroFormacion")
    public List<Institucion> centroFormacion(){
        return institucionService.findByCentroFormacionTrue();
    }

    @GetMapping("/institucion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Institucion institucion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            institucion = institucionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (institucion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Institucion>(institucion, HttpStatus.OK);
    }

    @PostMapping("/institucion")
    public ResponseEntity<?> create(@RequestBody Institucion institucion) {
        Institucion institucionnew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            institucionnew = institucionService.save(institucion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("institucion", institucionnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/institucion/{id}")
    public ResponseEntity<?> update(@RequestBody Institucion institucion, @PathVariable Long id) {
        
        Institucion institucionActual = institucionService.findById(id);
        Institucion institucionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (institucionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            institucionActual.setInstitucion(institucion.getInstitucion());
            institucionActual.setCentroFormacion(institucion.getCentroFormacion());
            institucionActual.setPais(institucion.getPais());

            institucionUpdate = institucionService.save(institucionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("institucion", institucionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/institucion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            institucionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
