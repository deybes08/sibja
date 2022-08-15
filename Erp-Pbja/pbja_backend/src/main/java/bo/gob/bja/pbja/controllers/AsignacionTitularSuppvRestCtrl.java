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

import bo.gob.bja.pbja.entities.AsignacionTitularSuppv;
import bo.gob.bja.pbja.services.IAsignacionTitularSuppvService;

@RestController
@RequestMapping("/api")
public class AsignacionTitularSuppvRestCtrl {
    
    @Autowired
    private IAsignacionTitularSuppvService asignacionTitularSuppvService;
    
    @GetMapping("/asignacionTitularSuppv")
    public List<AsignacionTitularSuppv> index(){
        return asignacionTitularSuppvService.findAll();
    }

    @GetMapping("/asignacionTitularSuppv/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        AsignacionTitularSuppv asignacionTitularSuppv = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionTitularSuppv = asignacionTitularSuppvService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (asignacionTitularSuppv == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<AsignacionTitularSuppv>(asignacionTitularSuppv, HttpStatus.OK);
    }

    @PostMapping("/asignacionTitularSuppv")
    public ResponseEntity<?> create(@RequestBody AsignacionTitularSuppv asignacionTitularSuppv) {

        AsignacionTitularSuppv asignacionTitularSuppvNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionTitularSuppvNew = asignacionTitularSuppvService.save(asignacionTitularSuppv);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionTitularSuppv", asignacionTitularSuppvNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionTitularSuppv/{id}")
    public ResponseEntity<?> update(@RequestBody AsignacionTitularSuppv asignacionTitularSuppv, @PathVariable Long id) {
        
        AsignacionTitularSuppv asignacionTitularSuppvActual = asignacionTitularSuppvService.findById(id);
        AsignacionTitularSuppv asignacionTitularSuppvUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionTitularSuppvActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionTitularSuppvActual.setSubsidio(asignacionTitularSuppv.getSubsidio());
            asignacionTitularSuppvActual.setTitular(asignacionTitularSuppv.getTitular());
            asignacionTitularSuppvActual.setEstado(asignacionTitularSuppv.getEstado());

            asignacionTitularSuppvUpdate = asignacionTitularSuppvService.save(asignacionTitularSuppvActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionTitularSuppv", asignacionTitularSuppvUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/asignacionTitularSuppv/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            asignacionTitularSuppvService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/asignacionTitularSuppv/subsidio/{idsubsidio}")
    public ResponseEntity<?> devAsignacionTitularSuppvIdsubsidio(@PathVariable Long idsubsidio){
        
        AsignacionTitularSuppv asignacionTitularSuppv = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionTitularSuppv = asignacionTitularSuppvService.devAsignacionTitularSuppvIdsubsidio(idsubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (asignacionTitularSuppv == null) {
            response.put("mensaje", "El ID: ".concat(idsubsidio.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } 

        response.put("mensaje", "OK");
        response.put("asignacionTitularSuppv", asignacionTitularSuppv);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
