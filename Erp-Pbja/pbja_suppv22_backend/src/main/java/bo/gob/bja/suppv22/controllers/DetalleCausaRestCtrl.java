package bo.gob.bja.suppv22.controllers;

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

import bo.gob.bja.suppv22.entities.DetalleCausa;
import bo.gob.bja.suppv22.entities.Causa;
import bo.gob.bja.suppv22.services.IDetalleCausaService;

@RestController
@RequestMapping("/api")
public class DetalleCausaRestCtrl {
    
    @Autowired
    private IDetalleCausaService detalleCausaService;
    
    @GetMapping("/detalleCausa")
    public List<DetalleCausa> index(){
        return detalleCausaService.findAll();
    }

    @GetMapping("/detalleCausa/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DetalleCausa detalleCausa = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleCausa = detalleCausaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detalleCausa == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<DetalleCausa>(detalleCausa, HttpStatus.OK);
    }

    @PostMapping("/detalleCausa")
    public ResponseEntity<?> create(@RequestBody DetalleCausa detalleCausa) {

        DetalleCausa detalleCausaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleCausaNew = detalleCausaService.save(detalleCausa);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detalleCausa", detalleCausaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detalleCausa/{id}")
    public ResponseEntity<?> update(@RequestBody DetalleCausa detalleCausa, @PathVariable Long id) {
        
        DetalleCausa detalleCausaActual = detalleCausaService.findById(id);
        DetalleCausa detalleCausaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (detalleCausaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            detalleCausaActual.setCausa(detalleCausa.getCausa());
            detalleCausaActual.setSuspencionSubsidio(detalleCausa.getSuspencionSubsidio());

            detalleCausaUpdate = detalleCausaService.save(detalleCausaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleCausa", detalleCausaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/detalleCausa/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            detalleCausaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/detalleCausa/listaProductoCausa/{Causa}")
    public List<DetalleCausa> listaProductoCausa(@PathVariable Causa causa){
        return detalleCausaService.findByCausa(causa);
    }

    @GetMapping("/detalleCausa/subsidio/{idSubsidio}")
    public ResponseEntity<?> devDetalleCausaPorSubsidio(@PathVariable Long idSubsidio){
        
        DetalleCausa detalleCausa = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleCausa = detalleCausaService.devDetalleCausaPorSubsidio(idSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if(detalleCausa != null){
            response.put("mensaje", "OK");
        }
        else{
            response.put("mensaje", "No existe");
        }
        response.put("detalleCausa", detalleCausa);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
