package bo.gob.presidencia.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bo.gob.presidencia.registrarSistema.entities.Permiso;
import bo.gob.presidencia.registrarSistema.services.IPermisoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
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
public class PermisoRestCtrl {

    @Autowired
    private IPermisoService permisoService;

    @GetMapping("/permiso")
    public List<Permiso> index(){
        return permisoService.findAll();
    }

    @GetMapping("/permiso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Permiso permiso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permiso = permisoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (permiso==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Permiso>(permiso, HttpStatus.OK);
    }

    @PostMapping("/permiso")
    public ResponseEntity<?> create(@RequestBody Permiso permiso) {
        Permiso permisonew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permisonew = permisoService.save(permiso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permiso", permisonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permiso/{id}")
    public ResponseEntity<?> update(@RequestBody Permiso permiso, @PathVariable Long id) {
        
        Permiso permisoActual = permisoService.findById(id);
        Permiso permisoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            permisoActual.setNombre(permiso.getNombre());
            permisoActual.setDescripcion(permiso.getDescripcion());
            permisoActual.setObservacion(permiso.getObservacion());
            permisoActual.setRols(permiso.getRols());
            permisoUpdate = permisoService.save(permisoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permiso", permisoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/permiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            permisoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
    
    @GetMapping("/permiso/noasignados/{idusuario}")
    public List<Permiso> permisoSinAsignar(@PathVariable Long idusuario){
        return permisoService.permisoSinAsignar(idusuario);
    }

    @GetMapping("/permiso/asignados/{idusuario}")
    public List<Permiso> permisoAsignados(@PathVariable Long idusuario){
        return permisoService.permisoAsignados(idusuario);
    }
    
}