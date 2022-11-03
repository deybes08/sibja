package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.ReferenciaPersonal;
import bo.gob.bja.rrhhbackend.services.IReferenciaPersonalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ReferenciaPersonalRestCtrl {

    @Autowired
    private IReferenciaPersonalService referenciaPersonalService;

    @GetMapping("/referencia-personal")
    public List<ReferenciaPersonal> index() {
        return referenciaPersonalService.findAll();
    }

    @GetMapping("/referencia-personal/experiencia/{id}")
    public List<ReferenciaPersonal> findByIdExperienciaLaboral(@PathVariable Long id) {
        return referenciaPersonalService.findByIdExperienciaLaboral(id);
    }

    @GetMapping("/referencia-personal/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ReferenciaPersonal referenciaPersonal = null;
        Map<String, Object> response =  new HashMap<>();

        try {
            referenciaPersonal = referenciaPersonalService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if(referenciaPersonal == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<ReferenciaPersonal>(referenciaPersonal, HttpStatus.OK);
    }

    @PostMapping("/referencia-personal")
    public ResponseEntity<?> create(@RequestBody ReferenciaPersonal referenciaPersonal) {

        ReferenciaPersonal referenciaPersonalNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            referenciaPersonalNew = referenciaPersonalService.save(referenciaPersonal);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("referenciaPersonal", referenciaPersonalNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("referencia-personal/{id}")
    public ResponseEntity<?> update(@RequestBody ReferenciaPersonal referenciaPersonal, @PathVariable Long id) {

        ReferenciaPersonal referenciaPersonalActual = referenciaPersonalService.findById(id);
        ReferenciaPersonal referenciaPersonalUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (referenciaPersonalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            referenciaPersonalActual.setTelefono(referenciaPersonal.getTelefono());
            referenciaPersonalActual.setCargoSupervisor(referenciaPersonal.getCargoSupervisor());
            referenciaPersonalActual.setCorreoElectronico(referenciaPersonal.getCorreoElectronico());
            referenciaPersonalActual.setNombreSupervisor(referenciaPersonal.getNombreSupervisor());
            referenciaPersonalUpdate = referenciaPersonalService.save(referenciaPersonalActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("referenciaPersonal", referenciaPersonalUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);

    }

    @DeleteMapping("/referencia-personal/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();

        try {
            referenciaPersonalService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
