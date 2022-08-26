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

import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.entities.MemorandumDesigancion;
import bo.gob.bja.rrhhbackend.services.IMemorandumService;

@RestController
@RequestMapping("/api")
public class MemorandumRestCtrl {

    @Autowired
    private IMemorandumService memorandumService;

    @GetMapping("/memorandum")
    public List<Memorandum> index() {
        return memorandumService.findAll();
    }

    @GetMapping("/memorandum/page/{page}/{idTipoMemorandum}/{idFilePersonal}/{nroMemorandum}")
    public Page<Memorandum> index(@PathVariable Integer page, @PathVariable Long idTipoMemorandum,
            @PathVariable String nroMemorandum, @PathVariable Long idFilePersonal) {
        return memorandumService.findByTipoMemorandumAndFilePersonal(idTipoMemorandum, idFilePersonal, nroMemorandum,
                PageRequest.of(page, 12));
    }

    @GetMapping("/memorandum/designacion/page/{page}/{idTipoMemorandum}/{idFilePersonal}/{nroMemorandum}")
    public Page<MemorandumDesigancion> findMemorandumDesignacion(@PathVariable Integer page, @PathVariable Long idTipoMemorandum,
            @PathVariable String nroMemorandum, @PathVariable Long idFilePersonal) {
                if( nroMemorandum == "*") {
                    nroMemorandum = "%";
                }
        return memorandumService.findByTipoMemorandumDesignacionAndFilePersonal(idTipoMemorandum, idFilePersonal, nroMemorandum,
                PageRequest.of(page, 12));
    }

    @GetMapping("/memorandum/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Memorandum memorandum = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandum = memorandumService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (memorandum == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Memorandum>(memorandum, HttpStatus.OK);
    }

    @PostMapping("/memorandum")
    public ResponseEntity<?> create(@RequestBody Memorandum memorandum) {
        Memorandum memorandumNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandumNew = memorandumService.save(memorandum);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("memorandum", memorandumNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/memorandum/{id}")
    public ResponseEntity<?> update(@RequestBody Memorandum memorandum, @PathVariable Long id) {

        Memorandum memorandumActual = memorandumService.findById(id);
        Memorandum memorandunUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (memorandumActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            memorandumActual.setTipoMemorandum(memorandum.getTipoMemorandum());
            memorandumActual.setFechaRecepcion(memorandum.getFechaRecepcion());
            memorandumActual.setNroMemorandum(memorandum.getNroMemorandum());
            memorandumActual.setResumen(memorandum.getResumen());
            memorandunUpdate = memorandumService.save(memorandumActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("memorandum", memorandunUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/memorandum/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            memorandumService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }
}
