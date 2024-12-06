package bo.gob.bja.appReloj.controllers;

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

import bo.gob.bja.appReloj.entitiesSecondary.HoraIngreso;
import bo.gob.bja.appReloj.services.IHoraIngresoService;

@RestController
@RequestMapping("/api")
public class HoraIngresoRestCtlr {
    
    @Autowired
    private IHoraIngresoService horaIngresoService;
    
    @GetMapping("/horaIngreso")
    public List<HoraIngreso> index(){
        return horaIngresoService.findAll();
    }

    @GetMapping("/horaIngreso/activos")
    public List<HoraIngreso> listHoraIngresoActivos(){
        return horaIngresoService.listHoraIngresoActivo();
    }

    @GetMapping("/horaIngreso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        HoraIngreso horaIngreso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            horaIngreso = horaIngresoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (horaIngreso==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<HoraIngreso>(horaIngreso, HttpStatus.OK);
    }

    @PostMapping("/horaIngreso")
    public ResponseEntity<?> create(@RequestBody HoraIngreso horaIngreso) {
        HoraIngreso horaIngresoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            horaIngreso.setEstado("ACTIVO");
            horaIngresoNew = horaIngresoService.save(horaIngreso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("horaIngreso", horaIngresoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/horaIngreso/{id}")
    public ResponseEntity<?> update(@RequestBody HoraIngreso horaIngreso, @PathVariable Long id) {
        
        HoraIngreso horaIngresoActual = horaIngresoService.findById(id);
        HoraIngreso horaIngresoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (horaIngresoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            horaIngresoActual.setDescripcion(horaIngreso.getDescripcion());

            horaIngresoUpdate = horaIngresoService.save(horaIngreso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("horaIngreso", horaIngresoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/horaIngreso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            horaIngresoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
