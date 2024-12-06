package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.PuntoDistribucionSedem;
import bo.gob.bja.suppv.entities.TipoPuntoDistribucion;
import bo.gob.bja.suppv.services.ITipoPuntoDistribucionService;

@RestController
@RequestMapping("/api")
public class TipoPuntoDistribucionRestCtrl {
    
    @Autowired
    private ITipoPuntoDistribucionService tipoPuntoDistribucionService;
    
    @GetMapping("/tipoPuntoDistribucion")
    public List<TipoPuntoDistribucion> index(){
        return tipoPuntoDistribucionService.findAll();
    }

    @GetMapping("tipoPuntoDistribucion/page/{page}/{descripcion}")
    public Page<TipoPuntoDistribucion> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return tipoPuntoDistribucionService.findTipoPuntosDistribucion(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/tipoPuntoDistribucion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoPuntoDistribucion tipoPuntoDistribucion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoPuntoDistribucion = tipoPuntoDistribucionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoPuntoDistribucion == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoPuntoDistribucion>(tipoPuntoDistribucion, HttpStatus.OK);
    }

    @PostMapping("/tipoPuntoDistribucion")
    public ResponseEntity<?> create(@RequestBody TipoPuntoDistribucion tipoPuntoDistribucion) {

        TipoPuntoDistribucion tipoPuntoDistribucionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoPuntoDistribucionNew = tipoPuntoDistribucionService.save(tipoPuntoDistribucion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoPuntoDistribucion", tipoPuntoDistribucionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoPuntoDistribucion/{id}")
    public ResponseEntity<?> update(@RequestBody TipoPuntoDistribucion tipoPuntoDistribucion, @PathVariable Long id) {
        
        TipoPuntoDistribucion tipoPuntoDistribucionActual = tipoPuntoDistribucionService.findById(id);
        TipoPuntoDistribucion tipoPuntoDistribucionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoPuntoDistribucionActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoPuntoDistribucionActual.setEstadoRegistro(tipoPuntoDistribucion.getEstadoRegistro());
            tipoPuntoDistribucionActual.setDescripcionTipoPuntoDistribucion(tipoPuntoDistribucion.getDescripcionTipoPuntoDistribucion());

            tipoPuntoDistribucionUpdate = tipoPuntoDistribucionService.save(tipoPuntoDistribucionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoPuntoDistribucion", tipoPuntoDistribucionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoPuntoDistribucion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoPuntoDistribucionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }





}
