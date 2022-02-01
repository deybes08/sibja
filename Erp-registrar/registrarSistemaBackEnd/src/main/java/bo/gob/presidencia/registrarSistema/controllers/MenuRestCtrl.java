package bo.gob.presidencia.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.Sistema;
import bo.gob.presidencia.registrarSistema.entities.SubMenu;
import bo.gob.presidencia.registrarSistema.implement.UsuarioServiceImpl;
import bo.gob.presidencia.registrarSistema.services.IMenuService;
import bo.gob.presidencia.registrarSistema.services.ISubMenuService;
import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class MenuRestCtrl {
    
    @Autowired
    private IMenuService menuService;
    
    @Autowired
    private ISubMenuService subMenuService;
    
    @GetMapping("/menu")
    public List<Menu> index(){
        return menuService.findAll();
    }

    @GetMapping("/menu/buscar/{title}")
    public List<Menu> buscar(@PathVariable String title){
        return menuService.findByTitle(title);
    }

    @GetMapping("/menu/activo/{sistema}")
    public List<Menu> menuAcitovos(@PathVariable Sistema sistema){
        return menuService.findBySistemaAndEstadoTrue(sistema);
    }

    @GetMapping("/menu/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Menu menu = null;
        Map<String, Object> response = new HashMap<>();

        try {
            menu = menuService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (menu==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Menu>(menu, HttpStatus.OK);
    }

    @PostMapping("/menu")
    public ResponseEntity<?> create(@RequestBody Menu menu) {
        Menu menunew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            menunew = menuService.save(menu);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("menu", menunew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/menu/{id}")
    public ResponseEntity<?> update(@RequestBody Menu menu, @PathVariable Long id) {
        
        Menu menuActual = menuService.findById(id);
        Menu menuUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (menuActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            menuActual.setIcon(menu.getIcon());
            menuActual.setTitle(menu.getTitle());
            menuActual.setCaret(true);
            menuActual.setDescripcion(menu.getDescripcion()); 
            menuActual.setSubmenu(menu.getSubmenu());   
            menuActual.setEstado(menu.getEstado());  
            menuUpdate = menuService.save(menuActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("menu", menuUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/menu/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            menuService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    private Logger logger = LoggerFactory.getLogger(UsuarioServiceImpl.class);


    @GetMapping("/menu/detalle/{idusuario}/{sigla}")
    public List<Menu> detalle(@PathVariable Long idusuario,@PathVariable String sigla){

        List<Menu> menu = menuService.findMenuUsuario(idusuario,sigla);
        List<Menu> listaMenuUsuario = new ArrayList<Menu>();
        List<SubMenu> listaSubmenu;
        for (Menu menu1 : menu){
            Menu menuUsuario = new Menu();
            menuUsuario.setIdmenu(menu1.getIdmenu());
            menuUsuario.setCaret(menu1.getCaret());
            menuUsuario.setDescripcion(menu1.getDescripcion());
            menuUsuario.setEstado(menu1.getEstado());
            menuUsuario.setFecharegistro(menu1.getFecharegistro());
            menuUsuario.setIcon(menu1.getIcon());
            menuUsuario.setTitle(menu1.getTitle());
            listaSubmenu= subMenuService.subMenuUsuario(idusuario, sigla, menu1.getIdmenu());
            menuUsuario.setSubmenu(listaSubmenu);
            menuUsuario.setSistema(menu1.getSistema());
            listaMenuUsuario.add(menuUsuario);
            menuUsuario=null; 
        }
        return listaMenuUsuario;
    }

    @GetMapping("/menu/sistema/{sistema}")
    public List<Menu> findBySistema(@PathVariable Sistema sistema){
        return menuService.findBySistema(sistema);
    }
}