package bo.gob.bja.pbja.controllers;

import bo.gob.bja.pbja.entities.EntidadBancaria;
import bo.gob.bja.pbja.services.IEntidadBancariaService;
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

@RestController
@RequestMapping("/api")
public class EntidadBancariaRestCtril {

    @Autowired
    private IEntidadBancariaService entidadbancariaService;

    @GetMapping("/entidadbancaria/page/{page}")
    public Page<EntidadBancaria> index(@PathVariable Integer page) {
        return entidadbancariaService.findAll(PageRequest.of(page, 10));
    }
    
    @GetMapping("/entidadbancaria/listar")
    public List<EntidadBancaria> listar() {
        return entidadbancariaService.findAllByOrderByDescripcionEntidadBancariaAsc();
    }

    @GetMapping("/entidadbancaria/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        EntidadBancaria entidadbancaria = null;
        Map<String, Object> response = new HashMap<>();

        try {
            entidadbancaria = entidadbancariaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (entidadbancaria == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(entidadbancaria, HttpStatus.OK);
    }

    @PostMapping("/entidadbancaria")
    public ResponseEntity<?> create(@RequestBody EntidadBancaria entidadbancaria) {

        EntidadBancaria entidadbancariaNew = null;
        Map<String, Object> response = new HashMap<>();
        try {
            
            entidadbancaria.setDescripcionEntidadBancaria(entidadbancaria.getDescripcionEntidadBancaria().toUpperCase());
            entidadbancariaNew = entidadbancariaService.save(entidadbancaria);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("entidadbancaria", entidadbancariaNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/entidadbancaria/{id}")
    public ResponseEntity<?> update(@RequestBody EntidadBancaria entidadbancaria, @PathVariable Long id) {
                
        
        EntidadBancaria entidadbancariaActual = entidadbancariaService.findById(id);
        EntidadBancaria entidadbancariaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (entidadbancariaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {           
            entidadbancariaActual.setDescripcionEntidadBancaria(entidadbancaria.getDescripcionEntidadBancaria());
            entidadbancariaActual.setEstado(entidadbancaria.getEstado());

            entidadbancariaUpdate = entidadbancariaService.save(entidadbancariaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("entidadbancaria", entidadbancariaUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/entidadbancaria/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            entidadbancariaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
