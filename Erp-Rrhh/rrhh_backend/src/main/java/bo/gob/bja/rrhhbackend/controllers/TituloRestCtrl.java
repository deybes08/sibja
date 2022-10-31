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

import bo.gob.bja.rrhhbackend.entities.Titulo;
import bo.gob.bja.rrhhbackend.services.ITituloService;

@RestController
@RequestMapping("/api")
public class TituloRestCtrl {
    
    @Autowired
    private ITituloService tituloService;
    
    @GetMapping("/titulo")
    public List<Titulo> index(){
        return tituloService.findAll();
    }

    @GetMapping("/titulo/{page}/{titulo}/{idFilePersonal}")
    public Page<Titulo> index(@PathVariable Integer page, @PathVariable String titulo, @PathVariable Long idFilePersonal){
        return tituloService.findByTituloAndFilePersonal(titulo, idFilePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/titulo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Titulo titulo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            titulo = tituloService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (titulo==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Titulo>(titulo, HttpStatus.OK);
    }

    @PostMapping("/titulo")
    public ResponseEntity<?> create(@RequestBody Titulo titulo) {
        Titulo tituloNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tituloNew = tituloService.save(titulo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("titulo", tituloNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/titulo/{id}")
    public ResponseEntity<?> update(@RequestBody Titulo titulo, @PathVariable Long id) {
        
        Titulo tituloActual = tituloService.findById(id);
        Titulo tituloUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tituloActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tituloActual.setInstitucion(titulo.getInstitucion());
            tituloActual.setModalidad(titulo.getModalidad());
            tituloActual.setFechaobtenida(titulo.getFechaobtenida());
            tituloActual.setGradoestudio(titulo.getGradoestudio());
            tituloActual.setNumerotitulo(titulo.getNumerotitulo());
            tituloActual.setTitulo(titulo.getTitulo());
            tituloActual.setPais(titulo.getPais());
            
            tituloUpdate = tituloService.save(titulo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("titulo", tituloUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/titulo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tituloService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
