package bo.gob.bja.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.entities.UsuarioDepartamento;
import bo.gob.bja.registrarSistema.services.IUsuarioDepartamentoService;

@RestController
@RequestMapping("/api")
public class UsuarioDepartamentoRestCtrl {
    

    @Autowired
    private IUsuarioDepartamentoService usuarioDepartamentoService;

    @PostMapping("/usuarioDepartamento")
    public ResponseEntity<?> create(@RequestBody UsuarioDepartamento usuarioDepartamento) {
        
        UsuarioDepartamento usuarioDepartamentoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            usuarioDepartamentoNew = usuarioDepartamentoService.save(usuarioDepartamento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("usuarioDepartamento", usuarioDepartamentoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/usuarioDepartamento/{id}")
    public ResponseEntity<?> update(@RequestBody UsuarioDepartamento usuarioDepartamento, @PathVariable Long id) {
        
        UsuarioDepartamento usuarioDepartamentoActual = usuarioDepartamentoService.findById(id);
        UsuarioDepartamento usuarioDepartamentoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (usuarioDepartamentoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            usuarioDepartamentoActual.setBaseTrabajo(usuarioDepartamento.getBaseTrabajo());
            usuarioDepartamentoUpdate = usuarioDepartamentoService.save(usuarioDepartamentoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("usuarioDepartamento", usuarioDepartamentoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @GetMapping("/usuarioDepartamento/activo/{usuario}")
    public UsuarioDepartamento usuarioDepartamento(@PathVariable Usuario usuario){
        return usuarioDepartamentoService.findByUsuarioAndBaseTrabajoTrue(usuario);
    }

    @DeleteMapping("/usuarioDepartamento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            usuarioDepartamentoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/usuarioDepartamento/asignados/{idusuario}")
    public List<UsuarioDepartamento> departamentosAsignados(@PathVariable Long idusuario){
        return usuarioDepartamentoService.departamentoAsignados(idusuario);
    }
}
