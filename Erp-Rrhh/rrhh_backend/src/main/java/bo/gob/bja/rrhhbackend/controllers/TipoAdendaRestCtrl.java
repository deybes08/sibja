package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.TipoAdenda;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;
import bo.gob.bja.rrhhbackend.services.ITipoAdendaService;

@RestController
@RequestMapping("/api")
public class TipoAdendaRestCtrl {
    
    @Autowired
    private ITipoAdendaService tipoAdendaService;
    
    @GetMapping("/tipoAdenda")
    public List<TipoAdenda> index(){
        return tipoAdendaService.findAll();
    }

    @GetMapping("/tipoAdenda/activos")
    public List<TipoAdenda> listTipoAdendasActivos(){
        return tipoAdendaService.findByEstadoTrue();
    }

    @GetMapping("/tipoAdenda/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoAdenda tipoAdenda = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoAdenda = tipoAdendaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoAdenda==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoAdenda>(tipoAdenda, HttpStatus.OK);
    }

    @PostMapping("/tipoAdenda")
    public ResponseEntity<?> create(@RequestBody TipoAdenda tipoAdenda) {

        TipoAdenda tipoAdendaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoAdendaNew = tipoAdendaService.save(tipoAdenda);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoAdenda", tipoAdendaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoAdenda/{id}")
    public ResponseEntity<?> update(@RequestBody TipoAdenda tipoAdenda, @PathVariable Long id) {
        
        TipoAdenda tipoAdendaActual = tipoAdendaService.findById(id);
        TipoAdenda tipoAdendaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoAdendaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoAdendaActual.setEstado(tipoAdenda.getEstado());
            tipoAdendaActual.setAbreviatura(tipoAdenda.getAbreviatura());
            tipoAdendaActual.setDescripcion(tipoAdenda.getDescripcion());

            tipoAdendaUpdate = tipoAdendaService.save(tipoAdendaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoAdenda", tipoAdendaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoAdenda/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();
        try {
            tipoAdendaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
