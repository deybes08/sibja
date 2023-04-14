package bo.gob.bja.suppv22.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.sql.Date;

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

import bo.gob.bja.suppv22.entities.Beneficiario;
import bo.gob.bja.suppv22.entities.Titular;
import bo.gob.bja.suppv22.services.IBeneficiarioService;
import bo.gob.bja.suppv22.services.ITitularService;

@RestController
@RequestMapping("/api")
public class TitularRestCtrl {
    
    @Autowired
    private ITitularService titularService;

    @Autowired
    private IBeneficiarioService beneficiarioService;
    
    @GetMapping("/titular")
    public List<Titular> index(){
        return titularService.findAll();
    }

    @GetMapping("titular/page/{page}/{descripcion}")
    public Page<Titular> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return titularService.findAllTitularesWithPagination(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/titular/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Titular titular = null;
        Map<String, Object> response = new HashMap<>();

        try {
            titular = titularService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (titular == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Titular>(titular, HttpStatus.OK);
    }

    @PostMapping("/titular")
    public ResponseEntity<?> create(@RequestBody Titular titular) {

        Titular titularNew = null;
        Map<String, Object> response = new HashMap<>();
        
        Beneficiario beneficiarioNew = null;
        try {            
            beneficiarioNew = beneficiarioService.save(titular.getBeneficiario());
            titular.setBeneficiario(beneficiarioNew);

            titularNew = titularService.save(titular);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("titular", titularNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/titular/{id}")
    public ResponseEntity<?> update(@RequestBody Titular titular, @PathVariable Long id) {
        
        Titular titularActual = titularService.findById(id);
        Titular titularUpdate = null;
        Beneficiario beneficiarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (titularActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        
        try {
            beneficiarioUpdate = beneficiarioService.save(titular.getBeneficiario());
            titular.setBeneficiario(beneficiarioUpdate);

            titularUpdate = titularService.save(titularActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("titular", titularUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/titular/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            titularService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/titular/{nroDocumento}/{fechaNacimiento}")
    public List<Titular> index(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento){
        return titularService.findByDocumentoAndFechaNacimiento(nroDocumento, Date.valueOf(fechaNacimiento));
    }
}
