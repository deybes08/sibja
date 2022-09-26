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

import bo.gob.bja.pbja.entities.DetalleAutorizacionTitularSubsidio;
import bo.gob.bja.pbja.services.IDetalleAutorizacionTitularSubsidioService;

@RestController
@RequestMapping("/api")
public class DetalleAutorizacionTitularSubsidioRestCrtl {
    
    @Autowired
    private IDetalleAutorizacionTitularSubsidioService detalleAutorizacionTitularSubsidioService;
    
    @GetMapping("/detalleAutorizacionTitularSubsidio")
    public List<DetalleAutorizacionTitularSubsidio> index(){
        return detalleAutorizacionTitularSubsidioService.findAll();
    }

    @GetMapping("/detalleAutorizacionTitularSubsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleAutorizacionTitularSubsidio = detalleAutorizacionTitularSubsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detalleAutorizacionTitularSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<DetalleAutorizacionTitularSubsidio>(detalleAutorizacionTitularSubsidio, HttpStatus.OK);
    }

    @PostMapping("/detalleAutorizacionTitularSubsidio")
    public ResponseEntity<?> create(@RequestBody DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidio) {

        DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleAutorizacionTitularSubsidioNew = detalleAutorizacionTitularSubsidioService.save(detalleAutorizacionTitularSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detalleAutorizacionTitularSubsidio", detalleAutorizacionTitularSubsidioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detalleAutorizacionTitularSubsidio/{id}")
    public ResponseEntity<?> update(@RequestBody DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidio, @PathVariable Long id) {
        
        DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidioActual = detalleAutorizacionTitularSubsidioService.findById(id);
        DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (detalleAutorizacionTitularSubsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            detalleAutorizacionTitularSubsidioActual.setParentesco(detalleAutorizacionTitularSubsidio.getParentesco());
            detalleAutorizacionTitularSubsidioActual.setCausaAutorizacionSubsidio(detalleAutorizacionTitularSubsidio.getCausaAutorizacionSubsidio());
            detalleAutorizacionTitularSubsidioActual.setAsignacionTitularSuppv(detalleAutorizacionTitularSubsidio.getAsignacionTitularSuppv());
            detalleAutorizacionTitularSubsidioActual.setEstado(detalleAutorizacionTitularSubsidio.getEstado());

            detalleAutorizacionTitularSubsidioUpdate = detalleAutorizacionTitularSubsidioService.save(detalleAutorizacionTitularSubsidioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleAutorizacionTitularSubsidio", detalleAutorizacionTitularSubsidioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/detalleAutorizacionTitularSubsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            detalleAutorizacionTitularSubsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/detalleAutorizacionTitularSubsidio/subsidioTitular/{idsubsidio}/{idtitular}")
    public ResponseEntity<?> findByIdSubsidioAndIdTitular(@PathVariable Long idsubsidio, @PathVariable Long idtitular){
        
        DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleAutorizacionTitularSubsidio = detalleAutorizacionTitularSubsidioService.findByIdSubsidioAndIdTitular(idsubsidio, idtitular);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detalleAutorizacionTitularSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(idsubsidio.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } 

        response.put("mensaje", "OK");
        response.put("detalleAutorizacionTitularSubsidio", detalleAutorizacionTitularSubsidio);        
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
