package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import bo.gob.bja.rrhhbackend.services.ITipoPermisoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TipoPermisoRestCtrl {

    @Autowired
    private ITipoPermisoService tipoPermisoService;

    @GetMapping("/tipo-permiso")
    public List<TipoPermiso> index() {
        return tipoPermisoService.findAll();
    }

    @GetMapping("/tipo-permiso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        TipoPermiso tipoPermiso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoPermiso = tipoPermisoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoPermiso == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<TipoPermiso>(tipoPermiso, HttpStatus.OK);
    }
}
