package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import java.time.LocalDate;
import java.util.HashMap;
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
public class PermisoEspecialRestCtrl {

    @Autowired
    private IPermisoEspecialService permisoEspecialService;

    @GetMapping("/permisoEspecial/page/{page}")
    public Page<PermisoEspecial> index(@PathVariable Integer page) {
        return permisoEspecialService.findAll(PageRequest.of(page, 10));
    }

    @GetMapping("/permisoEspecial/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        PermisoEspecial permisoEspecial = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permisoEspecial = permisoEspecialService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (permisoEspecial == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(permisoEspecial, HttpStatus.OK);
    }

    @PostMapping("/permisoEspecial")
    public ResponseEntity<?> create(@RequestBody PermisoEspecial permisoEspecial) {

        PermisoEspecial permisoEspecialNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate now = LocalDate.now();

        try {
            permisoEspecial.setEstadoJustificacion("PENDIENTE");
            permisoEspecial.setFechaSolicitud(now);
            permisoEspecial.setAprobadoRrhh(Boolean.FALSE);
            permisoEspecial.setAprobadoSuperior(Boolean.FALSE);
            permisoEspecialNew = permisoEspecialService.save(permisoEspecial);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permisoEspecial/{id}")
    public ResponseEntity<?> update(@RequestBody PermisoEspecial permisoEspecial, @PathVariable Long id) {

        PermisoEspecial permisoEspecialActual = permisoEspecialService.findById(id);

        PermisoEspecial permisoEspecialUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoEspecialActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {            
            permisoEspecial.setAprobadoRrhh(Boolean.FALSE);
            permisoEspecial.setAprobadoSuperior(Boolean.FALSE);
            permisoEspecialUpdate = permisoEspecialService.save(permisoEspecialActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/permisoEspecial/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            permisoEspecialService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
