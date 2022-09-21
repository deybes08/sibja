package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.CronogramaReposicionPermiso;
import bo.gob.bja.rrhhbackend.services.ICronogramaReposicionPermisoService;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CronogramaPermisoReposicionRestCtrl {

    @Autowired
    private ICronogramaReposicionPermisoService cronogramaPermisoReposicionService;

    @GetMapping("/cronogramaReposicionPermiso/{id}")
    public List<CronogramaReposicionPermiso> index(@PathVariable Long id) {
        return cronogramaPermisoReposicionService.findByIdJustificacion(id);
    }

    @PostMapping("/cronogramaReposicionPermiso")
    public ResponseEntity<?> create(@RequestBody CronogramaReposicionPermiso crogramaReposicion) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("us" + auth.getName());

        CronogramaReposicionPermiso croogramaNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate now = LocalDate.now();

        try {
            crogramaReposicion.setEstadoRegistro(Boolean.TRUE);
            croogramaNew = cronogramaPermisoReposicionService.save(crogramaReposicion);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permisoEspecial", croogramaNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/cronogramaReposicionPermiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            cronogramaPermisoReposicionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
