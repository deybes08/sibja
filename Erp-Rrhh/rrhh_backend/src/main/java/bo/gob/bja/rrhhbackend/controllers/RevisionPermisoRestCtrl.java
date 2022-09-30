package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.Justificacion;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.entities.RevisionPermiso;
import bo.gob.bja.rrhhbackend.services.IJustificacionService;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import bo.gob.bja.rrhhbackend.services.IRevisionPermisoService;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.repository.query.Param;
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
public class RevisionPermisoRestCtrl {

    @Autowired
    private IRevisionPermisoService revisionPermisoService;

    @Autowired
    private IJustificacionService jutificacionService;

    @GetMapping("/revisionPermiso/page/{page}")
    public Page<RevisionPermiso> index(@PathVariable Integer page) {
        return revisionPermisoService.findAll(PageRequest.of(page, 10));
    }

    @GetMapping("/revisionPermiso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        RevisionPermiso revisionPermiso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            revisionPermiso = revisionPermisoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (revisionPermiso == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(revisionPermiso, HttpStatus.OK);
    }

    @PostMapping("/revisionPermiso/{estado}")
    public ResponseEntity<?> create(@RequestBody RevisionPermiso revisionPermiso, @PathVariable String estado) {

        RevisionPermiso revisionPermisoNew = null;
        Justificacion justificacionUpdate = jutificacionService.findById(revisionPermiso.getJustificacion().getIdJustificacion());

        Date hoy = new Date(System.currentTimeMillis());
        Map<String, Object> response = new HashMap<>();

        try {

            justificacionUpdate.setEstadoJustificacion(estado);
            jutificacionService.save(justificacionUpdate);
            //
            revisionPermiso.setFechaRevision(hoy);
            revisionPermiso.setObservacionSuperior(revisionPermiso.getObservacionSuperior());
            revisionPermisoNew = revisionPermisoService.save(revisionPermiso);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("revisionpermiso", revisionPermisoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /*@PutMapping("/revisionPermiso/{id}")
    public ResponseEntity<?> update(@RequestBody RevisionPermiso permisoEspecial, @PathVariable Long id) {

        RevisionPermiso permisoEspecialActual = revisionPermisoService.findById(id);

        RevisionPermiso permisoEspecialUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoEspecialActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {

            permisoEspecialUpdate = revisionPermisoService.save(permisoEspecialActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/revisionPermiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            revisionPermisoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }*/

    @GetMapping("/revisionPermiso/justificacion/{id}")
    public ResponseEntity<?> findByIdJustificaion(@PathVariable Long id) {

        RevisionPermiso revisionPermiso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            revisionPermiso = revisionPermisoService.findByIdJustificacion(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (revisionPermiso == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(revisionPermiso, HttpStatus.OK);
    }
}
