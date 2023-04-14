package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Gestion;
import bo.gob.bja.rrhhbackend.entities.VerificacionRequisito;
import bo.gob.bja.rrhhbackend.services.IVerificacionRequisitoService;

@RestController
@RequestMapping("/api")
public class VerificacionRequisitoRestCtrl {

    @Autowired
    private IVerificacionRequisitoService verificacionRequisitoService;

    @GetMapping("/verificacionRequisito")
    public List<VerificacionRequisito> index() {
        return verificacionRequisitoService.findAll();
    }

    @GetMapping("/verificacionRequisito/page/{page}/{filePersonal}/{gestion}")
    public Page<VerificacionRequisito> findByFilePersonalAndGestion(@PathVariable FilePersonal filePersonal,
            @PathVariable Gestion gestion, @PathVariable Integer page) {
        return verificacionRequisitoService.findByFilePersonalAndGestion(filePersonal, gestion,
                PageRequest.of(page, 10));
    }

    @GetMapping("/verificacionRequisito/{filePersonal}/{gestion}")
    public List<VerificacionRequisito> findByFilePersonalAndGestionList(@PathVariable FilePersonal filePersonal,
            @PathVariable Gestion gestion) {
        return verificacionRequisitoService.findByFilePersonalAndGestion(filePersonal, gestion);
    }

    @GetMapping("/verificacionRequisito/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        VerificacionRequisito verificacionRequisito = null;
        Map<String, Object> response = new HashMap<>();

        try {
            verificacionRequisito = verificacionRequisitoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (verificacionRequisito == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<VerificacionRequisito>(verificacionRequisito, HttpStatus.OK);
    }

    @PostMapping("/verificacionRequisito")
    public ResponseEntity<?> create(@RequestBody VerificacionRequisito verificacionRequisito) {
        VerificacionRequisito verificacionRequisitoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            verificacionRequisitoNew = verificacionRequisitoService.save(verificacionRequisito);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("verificacionRequisito", verificacionRequisitoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/verificacionRequisito/{id}")
    public ResponseEntity<?> update(@RequestBody VerificacionRequisito verificacionRequisito, @PathVariable Long id) {

        VerificacionRequisito verificacionRequisitoActual = verificacionRequisitoService.findById(id);
        VerificacionRequisito verificacionRequisitoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (verificacionRequisitoActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            verificacionRequisitoActual.setEstado(verificacionRequisito.getEstado());
            verificacionRequisitoUpdate = verificacionRequisitoService.save(verificacionRequisitoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("verificacionRequisito", verificacionRequisitoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/verificacionRequisito/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            verificacionRequisitoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }
}
