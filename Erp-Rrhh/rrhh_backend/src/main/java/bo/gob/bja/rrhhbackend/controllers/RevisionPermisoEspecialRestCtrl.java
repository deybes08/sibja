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
public class RevisionPermisoEspecialRestCtrl {

    @Autowired
    private IRevisionPermisoService revisionPermisoService;

    @Autowired
    private IJustificacionService jutificacionService;

    @Autowired
    private IPermisoEspecialService permisoEspecialService;

    @GetMapping("/revisionPermisoEspecial/page/{page}")
    public Page<RevisionPermiso> index(@PathVariable Integer page) {
        return revisionPermisoService.findAll(PageRequest.of(page, 10));
    }

    @GetMapping("/revisionPermisoEspecial/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        RevisionPermiso permisoEspecial = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permisoEspecial = revisionPermisoService.findById(id);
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

    @PostMapping("/revisionPermisoEspecial")
    public ResponseEntity<?> create(@RequestBody RevisionPermiso revisionPermiso) {

        RevisionPermiso permisoEspecialNew = null;
        Justificacion justificacionUpdate = jutificacionService.findById(revisionPermiso.getJustificacion().getIdJustificacion());
        PermisoEspecial permisoEspecialUpdate = permisoEspecialService.findById(revisionPermiso.getJustificacion().getIdJustificacion());
        Date hoy = new Date(System.currentTimeMillis());
        Map<String, Object> response = new HashMap<>();

        try {
            //
            permisoEspecialUpdate.setAprobadoRrhh(Boolean.TRUE);
            permisoEspecialService.save(permisoEspecialUpdate);
            //
            justificacionUpdate.setEstadoJustificacion("REVISADO");
            jutificacionService.save(justificacionUpdate);
            //
            revisionPermiso.setFechaRevision(hoy);
            permisoEspecialNew = revisionPermisoService.save(revisionPermiso);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoEspecialNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/revisionPermisoEspecial/{id}")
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

    @DeleteMapping("/revisionPermisoEspecial/{id}")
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

    }
}
