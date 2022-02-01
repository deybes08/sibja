package bo.gob.presidencia.rrhhbackend.controllers;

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

import bo.gob.presidencia.rrhhbackend.entities.LimitePermitido;
import bo.gob.presidencia.rrhhbackend.services.ILimitePermitidoService;

@RestController
@RequestMapping("/api")
public class LimitePermitidoRestCtrl {
    
    @Autowired
    private ILimitePermitidoService limitePermitidoService;
    
    @GetMapping("/limitePermitido")
    public List<LimitePermitido> index(){
        return limitePermitidoService.findAll();
    }

    @GetMapping("/limitePermitido/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        LimitePermitido limitePermitido = null;
        Map<String, Object> response = new HashMap<>();

        try {
            limitePermitido = limitePermitidoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (limitePermitido==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<LimitePermitido>(limitePermitido, HttpStatus.OK);
    }

    @PostMapping("/limitePermitido")
    public ResponseEntity<?> create(@RequestBody LimitePermitido limitePermitido) {
        LimitePermitido limitePermitidonew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            limitePermitidonew = limitePermitidoService.save(limitePermitido);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("limitePermitido", limitePermitidonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/limitePermitido/{id}")
    public ResponseEntity<?> update(@RequestBody LimitePermitido limitePermitido, @PathVariable Long id) {
        
        LimitePermitido limitePermitidoActual = limitePermitidoService.findById(id);
        LimitePermitido limitePermitidoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (limitePermitidoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            limitePermitidoActual.setCantidadMaxima(limitePermitido.getCantidadMaxima());
            limitePermitidoActual.setDescripcion(limitePermitido.getDescripcion());
            limitePermitidoActual.setDiasParaSolicitud(limitePermitido.getDiasParaSolicitud());
            limitePermitidoActual.setEstado(limitePermitido.getEstado());
            limitePermitidoActual.setPeriodo(limitePermitido.getPeriodo());
            limitePermitidoUpdate = limitePermitidoService.save(limitePermitidoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("limitePermitido", limitePermitidoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/limitePermitido/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            limitePermitidoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
