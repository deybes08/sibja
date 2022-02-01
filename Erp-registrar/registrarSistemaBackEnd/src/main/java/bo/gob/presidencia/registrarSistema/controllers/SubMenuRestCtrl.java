package bo.gob.presidencia.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.SubMenu;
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
public class SubMenuRestCtrl {
    
    @Autowired
    private ISubMenuService submenuService;

    @GetMapping("/submenu")
    public List<SubMenu> index(){
        return submenuService.findAll();
    }

    @GetMapping("/submenu/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        SubMenu submenu = null;
        Map<String, Object> response = new HashMap<>();

        try {
            submenu = submenuService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (submenu==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<SubMenu>(submenu, HttpStatus.OK);
    }

    @PostMapping("/submenu")
    public ResponseEntity<?> create(@RequestBody SubMenu submenu) {
        SubMenu submenunew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            submenunew = submenuService.save(submenu);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("submenu", submenunew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/submenu/{id}")
    public ResponseEntity<?> update(@RequestBody SubMenu submenu, @PathVariable Long id) {
        
        SubMenu subMenuActual = submenuService.findById(id);
        SubMenu subMenuUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (subMenuActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            subMenuActual.setTitle(submenu.getTitle());
            subMenuActual.setUrl(submenu.getUrl());
            subMenuUpdate = submenuService.save(subMenuActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("submenu", subMenuUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/submenu/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            submenuService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/submenu/noasignados/{idrol}/{idmenu}")
    public List<SubMenu> subMenuSinAsignar(@PathVariable Long idrol, @PathVariable Long idmenu){
        return submenuService.subMenuSinAsignar(idrol, idmenu);
    }

    @GetMapping("/submenu/asignados/{idrol}/{idmenu}")
    public List<SubMenu> subMenuAsignados(@PathVariable Long idrol, @PathVariable Long idmenu){
        return submenuService.subMenuAsignados(idrol, idmenu);
    }
}