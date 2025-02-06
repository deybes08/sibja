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

import bo.gob.bja.appReloj.entitiesSecondary.Justificativo;
import bo.gob.bja.appReloj.entitiesThird.JustificativoSP;
import bo.gob.bja.appReloj.services.IJustificativoSPService;
import bo.gob.bja.appReloj.services.IJustificativoService;

@RestController
@RequestMapping("/api")
public class JustificativoRestCtrl {
    
    @Autowired
    private IJustificativoService justificativoService;

    @Autowired
    private IJustificativoSPService justificativoSPService;
    
    @GetMapping("/justificativo")
    public List<Justificativo> index(){
        return justificativoService.findAll();
    }

    @GetMapping("/justificativo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Justificativo justificativo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            justificativo = justificativoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (justificativo==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Justificativo>(justificativo, HttpStatus.OK);
    }

    @PostMapping("/justificativo")
    public ResponseEntity<?> create(@RequestBody Justificativo justificativo) {
        
        Justificativo justificativoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            justificativo.setEstado("APROBADO");
            justificativoNew = justificativoService.save(justificativo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/justificativo/sp")
    public ResponseEntity<?> createSP(@RequestBody JustificativoSP justificativoSP) {
        
        JustificativoSP justificativoSPNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            justificativoSP.setEstado("APROBADO");
            justificativoSPNew = justificativoSPService.save(justificativoSP);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoSPNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/{id}")
    public ResponseEntity<?> update(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        Justificativo justificativoActual = justificativoService.findById(id);
        Justificativo justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setDia(justificativo.getDia());
            justificativoActual.setEstado(justificativo.getEstado());
            justificativoActual.setFechaLicencia(justificativo.getFechaLicencia());
            justificativoActual.setHoraInicio(justificativo.getHoraInicio());
            justificativoActual.setHoraFin(justificativo.getHoraFin());

            justificativoUpdate = justificativoService.save(justificativo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/justificativo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            justificativoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
