package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.ActivacionSubsidio;
import bo.gob.bja.suppv.services.IActivacionSubsidioService;

@RestController
@RequestMapping("/api")
public class ActivacionSbusidioRestCtrl {
    
    @Autowired
    private IActivacionSubsidioService activacionSubsidioService;

    @GetMapping("/activacionSubsidio")
    public List<ActivacionSubsidio> index() {
        return activacionSubsidioService.findAll();
    }

    @GetMapping("/activacionSubsidio/page/{page}/{idGestion}/{buscar}")
    public Page<ActivacionSubsidio> findByDescripcion(@PathVariable Integer page, @PathVariable Long idGestion, @PathVariable String buscar){

        if( buscar.equals("*") ){
            buscar = "%";
        }

        Page<ActivacionSubsidio> activaciones = activacionSubsidioService.findByDescripcion(buscar, idGestion, PageRequest.of(page, 10));

        if (activaciones.isEmpty() && page != 0) {
            activaciones = activacionSubsidioService.findByDescripcion(buscar, idGestion, PageRequest.of(0, 10));
        }
        return activaciones;
    }
    
    @GetMapping("/activacionSubsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ActivacionSubsidio activacionSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            activacionSubsidio = activacionSubsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (activacionSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(activacionSubsidio, HttpStatus.OK);
    }

    @PostMapping("/activacionSubsido")
    public ResponseEntity<?> create(@RequestBody ActivacionSubsidio activacionSubsidio) {

        ActivacionSubsidio activacionSubsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            activacionSubsidioNew = activacionSubsidioService.save(activacionSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("activacionSubsidio", activacionSubsidioNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/activacionSubsidio/{id}")
    public ResponseEntity<?> update(@RequestBody ActivacionSubsidio activacionSubsidio, @PathVariable Long id) {

        ActivacionSubsidio activacionSubsidioActual = activacionSubsidioService.findById(id);
        ActivacionSubsidio activacionSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (activacionSubsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {

            activacionSubsidioUpdate = activacionSubsidioService.save(activacionSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("activacionSubsidio", activacionSubsidioUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/activacionSubsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            activacionSubsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
