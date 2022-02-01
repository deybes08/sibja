package bo.gob.presidencia.rrhhbackend.controllers;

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

import bo.gob.presidencia.rrhhbackend.entities.Oficina;
import bo.gob.presidencia.rrhhbackend.entities.Piso;
import bo.gob.presidencia.rrhhbackend.services.IOficinaService;

@RestController
@RequestMapping("/api")
public class OficinaRestCtrl {
    
    @Autowired
    private IOficinaService oficinaService;
    
    @GetMapping("/oficina")
    public List<Oficina> index(){
        return oficinaService.findAll();
    }

    @GetMapping("/oficina/vigentes/{piso}")
    public List<Oficina> listaOficinaVigentes(@PathVariable Piso piso){
        return oficinaService.findByPisoAndEstadoTrue(piso);
    }

    @GetMapping("/oficina/{page}/{piso}")
    public Page<Oficina> index(@PathVariable Integer page, @PathVariable Piso piso){
        return oficinaService.findByPisoAndEstadoTrue(piso, PageRequest.of(page, 10));
    }

    @GetMapping("/oficina/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Oficina oficina = null;
        Map<String, Object> response = new HashMap<>();

        try {
            oficina = oficinaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (oficina==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Oficina>(oficina, HttpStatus.OK);
    }

    @PostMapping("/oficina")
    public ResponseEntity<?> create(@RequestBody Oficina oficina) {

        Oficina oficinaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            oficinaNew = oficinaService.save(oficina);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("oficina", oficinaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/oficina/{id}")
    public ResponseEntity<?> update(@RequestBody Oficina oficina, @PathVariable Long id) {
        
        Oficina oficinaActual = oficinaService.findById(id);
        Oficina oficinaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (oficinaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            oficinaActual.setDescripcion(oficina.getDescripcion());
            oficinaActual.setEstado(oficina.getEstado());
            oficinaActual.setPiso(oficina.getPiso());

            oficinaUpdate = oficinaService.save(oficinaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("oficina", oficinaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/oficina/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            oficinaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
