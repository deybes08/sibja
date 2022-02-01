package bo.gob.presidencia.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bo.gob.presidencia.registrarSistema.entities.Sistema;
import bo.gob.presidencia.registrarSistema.services.ISistemaService;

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
public class SistemaRestCtrl {

    @Autowired
    private ISistemaService sistemaService;

    @GetMapping("/sistema")
    public List<Sistema> listar() {
        return (List<Sistema>) sistemaService.findAll();
    };

    @GetMapping("/sistema/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Sistema sistema = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sistema = sistemaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (sistema==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("sistema", sistema);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    };

    @GetMapping("/sistema/usuario/{idusuario}")
    public List<Sistema> buscar(@PathVariable Long idusuario){
        return sistemaService.findByUsuario(idusuario);
    }

    @GetMapping("/sistema/activo")
    public List<Sistema> sistemasActivos(){
        return sistemaService.findByActivoTrue();
    }

    @PostMapping("/sistema")
    public ResponseEntity<?> create(@RequestBody Sistema sistema) {
        Sistema sistemanew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sistemanew = sistemaService.save(sistema);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("sistema", sistemanew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/sistema/{id}")
    public ResponseEntity<?> update(@RequestBody Sistema sistema, @PathVariable Long id) {
        
        Sistema sistemaActual = sistemaService.findById(id);
        Sistema sistemaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (sistemaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            sistemaActual.setNombre(sistema.getNombre());
            sistemaActual.setDescripcion(sistema.getDescripcion());
            sistemaActual.setIcono(sistema.getIcono());
            sistemaActual.setRegisteredRedirectUri(sistema.getRegisteredRedirectUri());
            sistemaActual.setSigla(sistema.getSigla());
            sistemaActual.setActivo(sistema.getActivo());
            sistemaActual.setRols(sistema.getRols());
            sistemaUpdate = sistemaService.save(sistemaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("sistema", sistemaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/sistema/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            sistemaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}