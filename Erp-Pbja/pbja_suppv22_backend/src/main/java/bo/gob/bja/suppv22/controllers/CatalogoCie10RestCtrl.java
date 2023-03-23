package bo.gob.bja.suppv22.controllers;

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

import bo.gob.bja.suppv22.entities.CatalogoCie10;
import bo.gob.bja.suppv22.services.ICatalogoCie10Service;

@RestController
@RequestMapping("/api")
public class CatalogoCie10RestCtrl {
    
    @Autowired
    private ICatalogoCie10Service catalogoCie10Service;
    
    @GetMapping("/catalogoCie10")
    public List<CatalogoCie10> index(){
        return catalogoCie10Service.findAll();
    }

    @GetMapping("/catalogoCie10/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        CatalogoCie10 catalogoCie10 = null;
        Map<String, Object> response = new HashMap<>();

        try {
            catalogoCie10 = catalogoCie10Service.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (catalogoCie10 == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<CatalogoCie10>(catalogoCie10, HttpStatus.OK);
    }

    @PostMapping("/catalogoCie10")
    public ResponseEntity<?> create(@RequestBody CatalogoCie10 catalogoCie10) {

        CatalogoCie10 catalogoCie10New = null;
        Map<String, Object> response = new HashMap<>();

        try {
            catalogoCie10New = catalogoCie10Service.save(catalogoCie10);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("catalogoCie10", catalogoCie10New);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/catalogoCie10/{id}")
    public ResponseEntity<?> update(@RequestBody CatalogoCie10 catalogoCie10, @PathVariable Long id) {
        
        CatalogoCie10 catalogoCie10Actual = catalogoCie10Service.findById(id);
        CatalogoCie10 catalogoCie10Update = null;
        Map<String, Object> response = new HashMap<>();

        if (catalogoCie10Actual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            catalogoCie10Actual.setEstado(catalogoCie10.getEstado());
            catalogoCie10Actual.setDescripcion(catalogoCie10.getDescripcion());
            catalogoCie10Actual.setEstado(catalogoCie10.getEstado());

            catalogoCie10Update = catalogoCie10Service.save(catalogoCie10Actual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("catalogoCie10", catalogoCie10Update);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/catalogoCie10/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            catalogoCie10Service.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
