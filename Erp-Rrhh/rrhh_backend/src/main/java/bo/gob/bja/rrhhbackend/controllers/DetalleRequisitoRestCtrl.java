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

import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;
import bo.gob.bja.rrhhbackend.entities.Gestion;
import bo.gob.bja.rrhhbackend.services.IDetalleRequisitoService;

@RestController
@RequestMapping("/api")
public class DetalleRequisitoRestCtrl {
    

    @Autowired
    private IDetalleRequisitoService detalleRequisitoService;
    
    @GetMapping("/detalleRequisito")
    public List<DetalleRequisito> index(){
        return detalleRequisitoService.findAll();
    }

    @GetMapping("/detalleRequisito/disponible/{idGestion}/{idFilePersonal}")
    public List<DetalleRequisito> detalleDispible(@PathVariable Long idGestion, @PathVariable Long idFilePersonal){
        return detalleRequisitoService.findRequisitosDisponibles(idGestion, idFilePersonal);
    }

    @GetMapping("/detalleRequisito/page/{page}/{gestion}")
    public Page<DetalleRequisito> findByDescripcionAndDepartamento(@PathVariable Integer page, @PathVariable Gestion gestion){
        return detalleRequisitoService.findByGestion(gestion, PageRequest.of(page, 10));
    }

    @GetMapping("/detalleRequisito/asignados/{gestion}")
    public List<DetalleRequisito> findByGestion(@PathVariable Gestion gestion){
        return detalleRequisitoService.findByGestion(gestion);
    }

    @GetMapping("/detalleRequisito/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DetalleRequisito detalleRequisito = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleRequisito = detalleRequisitoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detalleRequisito==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<DetalleRequisito>(detalleRequisito, HttpStatus.OK);
    }

    @PostMapping("/detalleRequisito")
    public ResponseEntity<?> create(@RequestBody DetalleRequisito detalleRequisito) {
        
        DetalleRequisito detalleRequisitoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleRequisitoNew = detalleRequisitoService.save(detalleRequisito);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detalleRequisito", detalleRequisitoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detalleRequisito/{id}")
    public ResponseEntity<?> update(@RequestBody DetalleRequisito detalleRequisito, @PathVariable Long id) {
        
        DetalleRequisito detalleRequisitoActual = detalleRequisitoService.findById(id);
        DetalleRequisito detalleRequisitoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (detalleRequisitoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            detalleRequisitoActual.setEstado(detalleRequisito.getEstado());
            
            detalleRequisitoUpdate = detalleRequisitoService.save(detalleRequisitoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleRequisito", detalleRequisitoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/detalleRequisito/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            detalleRequisitoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
