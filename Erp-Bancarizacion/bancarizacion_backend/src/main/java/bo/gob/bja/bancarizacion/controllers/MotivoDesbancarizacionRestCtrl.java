package bo.gob.bja.bancarizacion.controllers;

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

import bo.gob.bja.bancarizacion.entities.MotivoDesbancarizacion;
import bo.gob.bja.bancarizacion.services.IMotivoDesbancarizacionService;

@RestController
@RequestMapping("/api")
public class MotivoDesbancarizacionRestCtrl {
    
    @Autowired
    private IMotivoDesbancarizacionService motivoDesbancarizacionService;

    @GetMapping("/motivoDesbancarizacion/activos")
    public List<MotivoDesbancarizacion> findByEstadoTrue(){
        return motivoDesbancarizacionService.findByEstadoTrue();
    }
    
    @GetMapping("/motivoDesbancarizacion")
    public List<MotivoDesbancarizacion> index(){
        return motivoDesbancarizacionService.findAll();
    }

    @GetMapping("/motivoDesbancarizacion/busqueda/{buscar}")
    public List<MotivoDesbancarizacion> searchMotivo(@PathVariable String buscar){

        if (buscar.equals("*")) {
            buscar = "%";
        }

        List<MotivoDesbancarizacion> motivos = motivoDesbancarizacionService.findMotivo(buscar);
        
        return motivos;
    }

    @GetMapping("/motivoDesbancarizacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        MotivoDesbancarizacion motivoDesbancarizacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            motivoDesbancarizacion = motivoDesbancarizacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (motivoDesbancarizacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<MotivoDesbancarizacion>(motivoDesbancarizacion, HttpStatus.OK);
    }

    @PostMapping("/motivoDesbancarizacion")
    public ResponseEntity<?> create(@RequestBody MotivoDesbancarizacion motivoDesbancarizacion) {
        
        MotivoDesbancarizacion motivoDesbancarizacionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            motivoDesbancarizacionNew = motivoDesbancarizacionService.save(motivoDesbancarizacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("motivoDesbancarizacion", motivoDesbancarizacionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/motivoDesbancarizacion/{id}")
    public ResponseEntity<?> update(@RequestBody MotivoDesbancarizacion motivoDesbancarizacion, @PathVariable Long id) {
        
        MotivoDesbancarizacion motivoDesbancarizacionActual = motivoDesbancarizacionService.findById(id);
        MotivoDesbancarizacion motivoDesbancarizacionUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (motivoDesbancarizacionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            motivoDesbancarizacionActual.setAbreviatura(motivoDesbancarizacion.getAbreviatura());
            motivoDesbancarizacionActual.setDescripcion(motivoDesbancarizacion.getDescripcion());
            motivoDesbancarizacion.setEstado(motivoDesbancarizacion.getEstado());

            motivoDesbancarizacionUpdate = motivoDesbancarizacionService.save(motivoDesbancarizacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("motivoDesbancarizacion", motivoDesbancarizacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/motivoDesbancarizacion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            motivoDesbancarizacionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
