package bo.gob.bja.pbja.controllers;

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

import bo.gob.bja.pbja.entities.DetalleCausa;
import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.Causa;
import bo.gob.bja.pbja.services.IDetalleCausaService;
import bo.gob.bja.pbja.services.ISubsidioService;

@RestController
@RequestMapping("/api")
public class SubsidioRestCtrl {
    
    @Autowired
    private ISubsidioService subsidioService;
    
    @GetMapping("/subsidio")
    public List<Subsidio> index(){
        return subsidioService.findAll();
    }

    @GetMapping("/subsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Subsidio subsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            subsidio = subsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (subsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Subsidio>(subsidio, HttpStatus.OK);
    }

    @PostMapping("/subsidio")
    public ResponseEntity<?> create(@RequestBody Subsidio subsidio) {

        Subsidio subsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            subsidioNew = subsidioService.save(subsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("subsidio", subsidioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/subsidio/{id}")
    public ResponseEntity<?> update(@RequestBody Subsidio subsidio, @PathVariable Long id) {
        
        Subsidio subsidioActual = subsidioService.findById(id);
        Subsidio subsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (subsidio == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            subsidioActual.setFechaConclusion(subsidio.getFechaConclusion());
            subsidioActual.setFechaHabilitacion(subsidio.getFechaHabilitacion());
            subsidioActual.setEstado(subsidio.getEstado());
            subsidioActual.setCorresponsabilidadMadre(subsidio.getCorresponsabilidadMadre());
            subsidioUpdate = subsidioService.save(subsidioActual);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("subsidio", subsidioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/subsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            subsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    
}
