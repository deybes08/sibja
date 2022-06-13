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

import bo.gob.bja.pbja.entities.Gestante;
import bo.gob.bja.pbja.services.IGestanteService;

@RestController
@RequestMapping("/api")
public class GestanteRestCtrl {

    @Autowired
    private IGestanteService gestanteService;
    
    @GetMapping("/gestante")
    public List<Gestante> index(){
        return gestanteService.findAll();
    }

    @GetMapping("/gestante/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Gestante gestante = null;
        Map<String, Object> response = new HashMap<>();

        try {
            gestante = gestanteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (gestante == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Gestante>(gestante, HttpStatus.OK);
    }

    @PostMapping("/gestante")
    public ResponseEntity<?> create(@RequestBody Gestante gestante) {

        Gestante gestanteNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            gestanteNew = gestanteService.save(gestante);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("gestante", gestanteNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/gestante/{id}")
    public ResponseEntity<?> update(@RequestBody Gestante gestante, @PathVariable Long id) {
        
        Gestante gestanteActual = gestanteService.findById(id);
        Gestante gestanteUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (gestanteActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            gestanteActual.setDefuncion(gestante.getDefuncion());
            gestanteActual.setCorreoElectronico(gestante.getCorreoElectronico());
            gestanteActual.setComplemento(gestante.getComplemento());
            gestanteActual.setNombres(gestante.getNombres());
            gestanteActual.setNroDocumento(gestante.getNroDocumento());
            gestanteActual.setPais(gestante.getPais());
            gestanteActual.setPrimerApellido(gestante.getPrimerApellido());
            gestanteActual.setSegundoApellido(gestante.getSegundoApellido());

            gestanteUpdate = gestanteService.save(gestanteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("gestante", gestanteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/gestante/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            gestanteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
