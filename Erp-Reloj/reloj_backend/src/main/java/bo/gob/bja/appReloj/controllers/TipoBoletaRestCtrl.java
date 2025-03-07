package bo.gob.bja.appReloj.controllers;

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

import bo.gob.bja.appReloj.entitiesSecondary.TipoBoleta;
import bo.gob.bja.appReloj.services.ITipoBoletaService;

@RestController
@RequestMapping("/api")
public class TipoBoletaRestCtrl {
    
    @Autowired
    private ITipoBoletaService tipoBoletaService;
    
    @GetMapping("/tipoBoleta")
    public List<TipoBoleta> index(){
        return tipoBoletaService.findAll();
    }

    @GetMapping("/tipoBoleta/activos")
    public List<TipoBoleta> listTipoBoletaActivos(){
        return tipoBoletaService.findByEstadoTrue();
    }

    @GetMapping("/tipoBoleta/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoBoleta tipoBoleta = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoBoleta = tipoBoletaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoBoleta==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoBoleta>(tipoBoleta, HttpStatus.OK);
    }

    @PostMapping("/tipoBoleta")
    public ResponseEntity<?> create(@RequestBody TipoBoleta tipoBoleta) {
        TipoBoleta tipoBoletaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoBoletaNew = tipoBoletaService.save(tipoBoleta);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoBoleta", tipoBoletaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoBoleta/{id}")
    public ResponseEntity<?> update(@RequestBody TipoBoleta tipoBoleta, @PathVariable Long id) {
        
        TipoBoleta tipoBoletaActual = tipoBoletaService.findById(id);
        TipoBoleta tipoBoletaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoBoletaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoBoleta.setDescripcion(tipoBoleta.getDescripcion());
            tipoBoleta.setDia(tipoBoleta.getDia());
            tipoBoleta.setGoseHaber(tipoBoleta.getGoseHaber());

            tipoBoletaUpdate = tipoBoletaService.save(tipoBoleta);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoBoleta", tipoBoletaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoBoleta/baja/{id}")
    public ResponseEntity<?> baja(@RequestBody TipoBoleta tipoBoleta, @PathVariable Long id) {
        
        TipoBoleta tipoBoletaActual = tipoBoletaService.findById(id);
        TipoBoleta tipoBoletaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoBoletaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoBoleta.setEstado(false);

            tipoBoletaUpdate = tipoBoletaService.save(tipoBoleta);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoBoleta", tipoBoletaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoBoleta/alta/{id}")
    public ResponseEntity<?> alta(@RequestBody TipoBoleta tipoBoleta, @PathVariable Long id) {
        
        TipoBoleta tipoBoletaActual = tipoBoletaService.findById(id);
        TipoBoleta tipoBoletaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoBoletaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoBoleta.setEstado(true);

            tipoBoletaUpdate = tipoBoletaService.save(tipoBoleta);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoBoleta", tipoBoletaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoBoleta/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoBoletaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
