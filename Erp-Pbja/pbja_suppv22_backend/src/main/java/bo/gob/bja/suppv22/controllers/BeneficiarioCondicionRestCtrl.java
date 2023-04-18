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

import bo.gob.bja.suppv22.entities.BeneficiarioCondicion;
import bo.gob.bja.suppv22.services.IBeneficiarioCondicionService;

@RestController
@RequestMapping("/api")
public class BeneficiarioCondicionRestCtrl {
    
    @Autowired
    private IBeneficiarioCondicionService beneficiarioCondicionService;
    
    @GetMapping("/beneficiarioCondicion")
    public List<BeneficiarioCondicion> index(){
        return beneficiarioCondicionService.findAll();
    }

    @GetMapping("/beneficiarioCondicion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        BeneficiarioCondicion beneficiarioCondicion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioCondicion = beneficiarioCondicionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (beneficiarioCondicion == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<BeneficiarioCondicion>(beneficiarioCondicion, HttpStatus.OK);
    }

    @PostMapping("/beneficiarioCondicion")
    public ResponseEntity<?> create(@RequestBody BeneficiarioCondicion beneficiarioCondicion) {

        BeneficiarioCondicion beneficiarioCondicionNew = null;
        BeneficiarioCondicion beneficiarioCondicionAux = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioCondicionAux = beneficiarioCondicionService.devBeneficiarioCondicionIdpersona(
                beneficiarioCondicion.getBeneficiario().getIdpersona(), beneficiarioCondicion.getTipoBeneficiario().getDescripcion());
            if(beneficiarioCondicionAux != null){
                beneficiarioCondicionNew = beneficiarioCondicionAux;
            }
            else{
                beneficiarioCondicionNew = beneficiarioCondicionService.save(beneficiarioCondicion);    
            }
            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("beneficiarioCondicion", beneficiarioCondicionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/beneficiarioCondicion/{id}")
    public ResponseEntity<?> update(@RequestBody BeneficiarioCondicion beneficiarioCondicion, @PathVariable Long id) {
        
        BeneficiarioCondicion beneficiarioCondicionActual = beneficiarioCondicionService.findById(id);
        BeneficiarioCondicion beneficiarioCondicionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (beneficiarioCondicionActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            beneficiarioCondicionActual.setTipoBeneficiario(beneficiarioCondicion.getTipoBeneficiario());
            beneficiarioCondicionActual.setBeneficiario(beneficiarioCondicion.getBeneficiario());
            beneficiarioCondicionActual.setEstado(beneficiarioCondicion.getEstado());

            beneficiarioCondicionUpdate = beneficiarioCondicionService.save(beneficiarioCondicionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("beneficiarioCondicion", beneficiarioCondicionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/beneficiarioCondicion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            beneficiarioCondicionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/beneficiarioCondicion/beneficiario/{idpersona}/{tipo}")
    public ResponseEntity<?> devBeneficiarioCondicionIdpersona(@PathVariable Long idpersona, @PathVariable String tipo){
        
        BeneficiarioCondicion beneficiarioCondicion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioCondicion = beneficiarioCondicionService.devBeneficiarioCondicionIdpersona(idpersona, tipo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (beneficiarioCondicion == null) {
            response.put("mensaje", "El ID: ".concat(idpersona.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<BeneficiarioCondicion>(beneficiarioCondicion, HttpStatus.OK);
    }
}
