package bo.gob.presidencia.appeo.controllers;

import bo.gob.presidencia.appeo.entities.Categorias;
import bo.gob.presidencia.appeo.services.ICategoriasService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CategoriasRestCtrl {
    
    @Autowired
    private ICategoriasService categoriasService;
    
    @GetMapping("/categorias")
    public List<Categorias> index(){
        return categoriasService.findByEstadoRegistro();
    }

    @GetMapping("/categorias/vigente/{estado}")
    public List<Categorias> categoriasVigentes(@PathVariable String estado){
        return categoriasService.findByEstado(estado);
    }
    
    @GetMapping("categorias/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Categorias categorias = null;
        Map<String, Object> response = new HashMap<>();
        try {
            categorias = categoriasService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (categorias == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Categorias>(categorias, HttpStatus.OK);
    }
    
    @GetMapping("categorias/page/{page}/{descripcion}")
    public Page<Categorias> index(@PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return categoriasService.findCategorias(descripcion, PageRequest.of(page, 10));
    }

    @PostMapping("/categorias")
    public ResponseEntity<?> create(@RequestBody Categorias categorias) {
        Categorias categoriasnew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            categoriasnew = categoriasService.save(categorias);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Categorias", categoriasnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/categorias/{id}")
    public ResponseEntity<?> update (@RequestBody Categorias categorias, @PathVariable Long id){
        
        Categorias categoriasActual = categoriasService.findById(id);
        Categorias categoriasUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (categoriasActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {            
            categoriasActual.setDescripcion(categorias.getDescripcion());            
            categoriasActual.setEstado(categorias.getEstado());
            categoriasActual.setEstadoRegistro(categorias.getEstadoRegistro());            
            categoriasUpdate = categoriasService.save(categoriasActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Categorias", categoriasUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
}
