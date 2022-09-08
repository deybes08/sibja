package bo.gob.bja.buzon.controllers;

import bo.gob.bja.buzon.entities.ReclamoPuntoSedem;
import bo.gob.bja.buzon.services.IReclamoPuntoSedemService;
import java.sql.Date;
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
public class ReclamoPuntoSedemRestCtrl {

    @Autowired
    private IReclamoPuntoSedemService reclamopuntosedemService;

    @GetMapping("/reclamopuntosedem/page/{page}")
    public Page<ReclamoPuntoSedem> index(@PathVariable Integer page) {
        return reclamopuntosedemService.findAll(PageRequest.of(page, 10));
    }

    @GetMapping("/reclamopuntosedem/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ReclamoPuntoSedem reclamo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            reclamo = reclamopuntosedemService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (reclamo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(reclamo, HttpStatus.OK);
    }

    @PostMapping("/reclamopuntosedem")
    public ResponseEntity<?> create(@RequestBody ReclamoPuntoSedem reclamo) {

        ReclamoPuntoSedem reclamoNew = null;

        Map<String, Object> response = new HashMap<>();
        try {
            Date hoy = new Date(System.currentTimeMillis());
            reclamo.setFecharegistro(hoy);
            reclamo.setMotivo(reclamo.getMotivo().toUpperCase());
            reclamoNew = reclamopuntosedemService.save(reclamo);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("reclamo", reclamoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/reclamopuntosedem/{id}")
    public ResponseEntity<?> update(@RequestBody ReclamoPuntoSedem reclamo, @PathVariable Long id) {

        ReclamoPuntoSedem reclamoActual = reclamopuntosedemService.findById(id);
        ReclamoPuntoSedem reclamoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (reclamoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {

            Date hoy = new Date(System.currentTimeMillis());
            reclamoActual.setAtencion(reclamo.getAtencion().toUpperCase());
            reclamoActual.setFechaatencion(hoy);
            reclamoActual.setMotivo(reclamo.getMotivo().toUpperCase());

            reclamoUpdate = reclamopuntosedemService.save(reclamoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("reclamo", reclamoUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/reclamopuntosedem/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            reclamopuntosedemService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/reclamopuntosedem/buscar/reclamo/{carnet}/{fechanacimiento}")
    public List<ReclamoPuntoSedem> buscarReclamo(@PathVariable String carnet, @PathVariable Date fechanacimiento) {
        return reclamopuntosedemService.buscarReclamo(carnet, fechanacimiento);
    }

}
