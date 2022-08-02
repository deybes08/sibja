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

import bo.gob.bja.pbja.entities.Embarazo;
import bo.gob.bja.pbja.services.IEmbarazoService;

@RestController
@RequestMapping("/api")
public class EmbarazoRestCtrl {
    
    @Autowired
    private IEmbarazoService embarazoService;
    
    @GetMapping("/embarazo")
    public List<Embarazo> index(){
        return embarazoService.findAll();
    }

    @GetMapping("/embarazo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Embarazo embarazo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            embarazo = embarazoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (embarazo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Embarazo>(embarazo, HttpStatus.OK);
    }

    @PostMapping("/embarazo")
    public ResponseEntity<?> create(@RequestBody Embarazo embarazo) {

        Embarazo embarazoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            embarazoNew = embarazoService.save(embarazo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("embarazo", embarazoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/embarazo/{id}")
    public ResponseEntity<?> update(@RequestBody Embarazo embarazo, @PathVariable Long id) {
        
        Embarazo embarazoActual = embarazoService.findById(id);
        Embarazo embarazoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (embarazoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            embarazoActual.setNumeroEmbarazo(embarazo.getNumeroEmbarazo());
            embarazoActual.setFechaUltimaMenstruacion(embarazo.getFechaUltimaMenstruacion());
            embarazoActual.setFechaUltimoParto(embarazo.getFechaUltimoParto());
            embarazoActual.setAro(embarazo.getAro());
            embarazoActual.setBeneficiarioCondicion(embarazo.getBeneficiarioCondicion());
            embarazoActual.setTipoEmbarazo(embarazo.getTipoEmbarazo());

            embarazoUpdate = embarazoService.save(embarazoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("embarazo", embarazoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/embarazo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            embarazoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
