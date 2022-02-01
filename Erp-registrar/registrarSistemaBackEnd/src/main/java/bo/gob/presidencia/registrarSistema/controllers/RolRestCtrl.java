package bo.gob.presidencia.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bo.gob.presidencia.registrarSistema.entities.Rol;
import bo.gob.presidencia.registrarSistema.services.IRolService;
import bo.gob.presidencia.registrarSistema.services.ISubMenuService;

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
public class RolRestCtrl {
    
    
    @Autowired
    private IRolService rolService;
    
    @GetMapping("/rol")
    public List<Rol> index(){
        return rolService.findAll();
    }

    @GetMapping("/rol/buscar/{rol}")
    public List<Rol> buscar(@PathVariable String rol){
        return rolService.findByRol(rol);
    }

    @GetMapping("/rol/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Rol rol = null;
        Map<String, Object> response = new HashMap<>();

        try {
            rol = rolService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (rol==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Rol>(rol, HttpStatus.OK);
    }

    @PostMapping("/rol")
    public ResponseEntity<?> create(@RequestBody Rol rol) {
        Rol rolnew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            rolnew = rolService.save(rol);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("rol", rolnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/rol/{id}")
    public ResponseEntity<?> update(@RequestBody Rol rol, @PathVariable Long id) {
        
        Rol rolActual = rolService.findById(id);
        Rol rolUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (rolActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            rolActual.setRol(rol.getRol());
            rolActual.setDescripcion(rol.getDescripcion());
            rolActual.setEstado(rol.getEstado());
            rolActual.setSubMenus(rol.getSubMenus());
            rolUpdate = rolService.save(rolActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("rol", rolUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/rol/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            rolService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/rol/noasignados/{idpermiso}/{idsistema}")
    public List<Rol> rolSinAsignar(@PathVariable Long idpermiso, @PathVariable Long idsistema){
        return rolService.rolSinAsignar(idpermiso, idsistema);
    }

    @GetMapping("/rol/asignados/{idpermiso}/{idsistema}")
    public List<Rol> rolAsignados(@PathVariable Long idpermiso, @PathVariable Long idsistema){
        return rolService.rolAsignados(idpermiso, idsistema);
    }
}