package bo.gob.bja.pbjaGerencial.controllers;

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

import bo.gob.bja.pbjaGerencial.entities.TempInaguracion;
import bo.gob.bja.pbjaGerencial.services.ITempInaguracionService;

@RestController
@RequestMapping("/api")
public class TempInaguracionRestCtrl {
    
    @Autowired
    private ITempInaguracionService tempInaguracionService;
    
    @GetMapping("/tempInaguracion/activos/{gestion}")
    public List<TempInaguracion> inaguracionActivos(@PathVariable String gestion){
        return tempInaguracionService.findByGestionAndEstadoTrue(gestion);
    }

    @GetMapping("/tempInaguracion/activo")
    public List<TempInaguracion> index(){
        return tempInaguracionService.findAll();
    }

    @GetMapping("/tempInaguracion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TempInaguracion tempInaguracion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tempInaguracion = tempInaguracionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tempInaguracion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TempInaguracion>(tempInaguracion, HttpStatus.OK);
    }

    @PostMapping("/tempInaguracion")
    public ResponseEntity<?> create(@RequestBody TempInaguracion tempInaguracion) {

        TempInaguracion tempInaguracionNew = null;
        
        Map<String, Object> response = new HashMap<>();

        try {
            tempInaguracionNew = tempInaguracionService.save(tempInaguracion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("status", 201);
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tempInaguracion", tempInaguracionNew);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tempInaguracion/{id}")
    public ResponseEntity<?> update(@RequestBody TempInaguracion tempInaguracion, @PathVariable Long id) {
        
        TempInaguracion tempInaguracionActual = tempInaguracionService.findById(id);
        TempInaguracion tempInaguracionUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (tempInaguracionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tempInaguracionActual.setEstado(tempInaguracion.getEstado());
            tempInaguracionActual.setGestion(tempInaguracion.getGestion());
            
            tempInaguracionUpdate = tempInaguracionService.save(tempInaguracionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tempInaguracion", tempInaguracionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tempInaguracion/updateEstado/{id}")
    public ResponseEntity<?> updateEstado(@PathVariable Long id) {
        
        TempInaguracion tempInaguracionActual = tempInaguracionService.findById(id);
        Boolean estado = true;

        Map<String, Object> response = new HashMap<>();

        if (tempInaguracionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } else {
            if(tempInaguracionActual.getEstado()) {
                estado = false;
            } else {
                estado = true;
            }
        }

        try {
            tempInaguracionService.actulaizaInaguracion(estado, id);;
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado el estado: ".concat(estado.toString()));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tempInaguracion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tempInaguracionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
