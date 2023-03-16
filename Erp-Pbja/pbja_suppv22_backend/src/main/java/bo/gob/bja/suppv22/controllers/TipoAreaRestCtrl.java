package bo.gob.bja.suppv22.controllers;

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

import bo.gob.bja.suppv22.entities.TipoArea;
import bo.gob.bja.suppv22.services.ITipoAreaService;

@RestController
@RequestMapping("/api")
public class TipoAreaRestCtrl {
    

    @Autowired
    private ITipoAreaService tipoAreaService;
    
    @GetMapping("/tipoArea")
    public List<TipoArea> index(){
        return tipoAreaService.findAll();
    }

    @GetMapping("/tipoArea/activos")
    public List<TipoArea> listTipoAreaActivos(){
        return tipoAreaService.findByEstadoTrue();
    }

    @GetMapping("tipoArea/page/{page}/{descripcion}")
    public Page<TipoArea> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if( descripcion.equals("*") ){
            descripcion = "%";
        }     
        return tipoAreaService.findTipoAreaByDescripcion(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/tipoArea/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoArea tipoArea = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoArea = tipoAreaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoArea == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoArea>(tipoArea, HttpStatus.OK);
    }

    @PostMapping("/tipoArea")
    public ResponseEntity<?> create(@RequestBody TipoArea tipoArea) {

        TipoArea tipoAreaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoAreaNew = tipoAreaService.save(tipoArea);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoArea", tipoAreaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoArea/{id}")
    public ResponseEntity<?> update(@RequestBody TipoArea tipoArea, @PathVariable Long id) {
        
        TipoArea tipoAreaActual = tipoAreaService.findById(id);
        TipoArea tipoAreaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoAreaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoAreaActual.setAbreviatura(tipoArea.getAbreviatura());
            tipoAreaActual.setDescripcion(tipoArea.getDescripcion());
            tipoAreaActual.setEstado(tipoArea.getEstado());
            tipoAreaActual.setDiasLimiteRecojo(tipoArea.getDiasLimiteRecojo());

            tipoAreaUpdate = tipoAreaService.save(tipoAreaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoArea", tipoAreaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoArea/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoAreaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
