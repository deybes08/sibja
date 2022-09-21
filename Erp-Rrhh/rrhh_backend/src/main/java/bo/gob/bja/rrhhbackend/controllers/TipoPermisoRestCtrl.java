package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.Permiso;
import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import bo.gob.bja.rrhhbackend.services.ILimitePermitidoService;
import bo.gob.bja.rrhhbackend.services.ITipoPermisoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TipoPermisoRestCtrl {

    @Autowired
    private ITipoPermisoService tipoPermisoService;

    @Autowired
    private ILimitePermitidoService limitePermitidoService;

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

    @PostMapping("/tipo-permiso")
    public ResponseEntity<?> create(@RequestBody TipoPermiso tipoPermiso) {
        TipoPermiso tipoPermisoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoPermisoNew = tipoPermisoService.save(tipoPermiso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipopermiso", tipoPermisoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("tipo-permiso/{id}")
    public ResponseEntity<?> update(@RequestBody TipoPermiso tipoPermiso, @PathVariable("id") Long id) {
        TipoPermiso tipoPermisoActual = tipoPermisoService.findById(id);
        TipoPermiso tipoPermisoUpdate = null;
        Map<String, Object> response =  new HashMap<>();

        if (tipoPermisoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            tipoPermisoActual.setTipoPermiso(tipoPermiso.getTipoPermiso());
            tipoPermisoActual.setEstado(tipoPermiso.getEstado());
            tipoPermisoActual.setDescripcion(tipoPermiso.getDescripcion());
            tipoPermisoActual.setCantidadMaxima(tipoPermiso.getCantidadMaxima());
            tipoPermisoActual.setUnidadTiempo(tipoPermiso.getUnidadTiempo());
            tipoPermisoActual.setDiasParaSolicitud(tipoPermiso.getCantidadMaxima());
            tipoPermisoUpdate = tipoPermisoService.save(tipoPermisoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipopermiso", tipoPermisoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipo-permiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            limitePermitidoService.deleteLogico(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("tipo-permiso/listar/{page}/{valor}")
    public Page<TipoPermiso> listarTipoPermisosPaginados(@PathVariable("valor") String valor, @PathVariable("page") Integer page) {
        if( valor.isEmpty() || valor.equals("*") ){
            valor = "%";
        }
        return tipoPermisoService.findByTipoPermisoAndDescripcion(valor, PageRequest.of(page, 10));
    }
}
