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

import bo.gob.bja.rrhhbackend.entities.Modalidad;
import bo.gob.bja.rrhhbackend.services.IModalidadService;

@RestController
@RequestMapping("/api")
public class ModalidadRestCtrl {
    
    @Autowired
    private IModalidadService modalidadService;
    
    @GetMapping("/modalidad")
    public List<Modalidad> index(){
        return modalidadService.findAll();
    }

    @GetMapping("/modalidad/activos")
    public List<Modalidad> findModalidadActivos(){
        return modalidadService.findByEstadoTrue();
    }

    @GetMapping("/modalidad/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Modalidad modalidad = null;
        Map<String, Object> response = new HashMap<>();

        try {
            modalidad = modalidadService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (modalidad==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Modalidad>(modalidad, HttpStatus.OK);
    }

    @GetMapping("/modalidad/page/{page}/{descripcion}")
    public Page<Modalidad> findByDescripcion(@PathVariable Integer page, @PathVariable String descripcion){

        if( descripcion.equals("*") ){
            descripcion = "%";
        }

        Page<Modalidad> modalidad = modalidadService.findByDescripcion(descripcion, PageRequest.of(page, 10));

        if (modalidad.isEmpty() && page != 0) {
            modalidad = modalidadService.findByDescripcion(descripcion, PageRequest.of(0, 10));
        }
        return modalidad;
    }

    @PostMapping("/modalidad")
    public ResponseEntity<?> create(@RequestBody Modalidad modalidad) {
        
        Modalidad modalidadNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            modalidadNew = modalidadService.save(modalidad);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("modalidad", modalidadNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/modalidad/{id}")
    public ResponseEntity<?> update(@RequestBody Modalidad modalidad, @PathVariable Long id) {
        
        Modalidad modalidadActual = modalidadService.findById(id);
        Modalidad modalidadUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (modalidadActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            modalidadActual.setAbreviatura(modalidad.getAbreviatura());
            modalidadActual.setDescripcion(modalidad.getDescripcion());
            modalidadActual.setEstado(modalidad.getEstado());

            modalidadUpdate = modalidadService.save(modalidadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("modalidad", modalidadUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/modalidad/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            modalidadService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
