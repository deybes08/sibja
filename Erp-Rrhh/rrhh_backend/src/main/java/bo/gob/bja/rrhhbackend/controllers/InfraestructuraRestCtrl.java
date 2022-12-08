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

import bo.gob.bja.rrhhbackend.entities.Infraestructura;
import bo.gob.bja.rrhhbackend.services.IInfraestructuraService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api")
public class InfraestructuraRestCtrl {
    
    @Autowired
    private IInfraestructuraService infraestructuraService;
    
    @GetMapping("/infraestructura")
    public List<Infraestructura> index(){
        return infraestructuraService.findAll();
    }
    
    @GetMapping("/infraestructura/medicos")
    public List<Infraestructura> medicos(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();    
        return infraestructuraService.findAllMedicos(auth.getName());
    }

    @GetMapping("/infraestructura/activos")
    public List<Infraestructura> infraestrurasActivos(){
        return infraestructuraService.findByEstadoTrue();
    }

    @GetMapping("/infraestructura/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Infraestructura infraestructura = null;
        Map<String, Object> response = new HashMap<>();

        try {
            infraestructura = infraestructuraService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (infraestructura==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Infraestructura>(infraestructura, HttpStatus.OK);
    }

    @PostMapping("/infraestructura")
    public ResponseEntity<?> create(@RequestBody Infraestructura infraestructura) {
        Infraestructura infraestructuranew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            infraestructuranew = infraestructuraService.save(infraestructura);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("infraestructura", infraestructuranew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/infraestructura/{id}")
    public ResponseEntity<?> update(@RequestBody Infraestructura infraestructura, @PathVariable Long id) {
        
        Infraestructura infraestructuraActual = infraestructuraService.findById(id);
        Infraestructura infraestructuraUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (infraestructuraActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            infraestructuraActual.setDescripcion(infraestructura.getDescripcion());
            infraestructuraActual.setLatitud(infraestructura.getLatitud());
            infraestructuraActual.setLongitud(infraestructura.getLongitud());
            infraestructuraActual.setDepartamento(infraestructura.getDepartamento());

            infraestructuraUpdate = infraestructuraService.save(infraestructuraActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("infraestructura", infraestructuraUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/infraestructura/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            infraestructuraService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
