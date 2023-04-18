package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import bo.gob.bja.suppv.entities.Persona;
import bo.gob.bja.suppv.entities.Titular;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entitiesDtos.AsignacionTitularSuppvDTO;
import bo.gob.bja.suppv.services.IAsignacionTitularSuppvService;
import bo.gob.bja.suppv.services.IPersonaService;

@RestController
@RequestMapping("/api")
public class AsignacionTitularSuppvRestCtrl {

    @Autowired
    private IAsignacionTitularSuppvService asignacionTitularSuppvService;
    
    @Autowired
    private IPersonaService personaService;

    @PostMapping("/asignacionTitularSuppv")
    public ResponseEntity<?> create(@RequestBody AsignacionTitularSuppvDTO asignacionTitularSuppvDTO) {
        
        Map<String, Object> response = new HashMap<>();
        
        AsignacionTitularSuppv asignacionTitularSuppvNew = null;
        AsignacionTitularSuppv asignacionTitularSuppv = new AsignacionTitularSuppv();
        Titular titular = new Titular();
        Persona persona = personaService.findById(asignacionTitularSuppvDTO.getIdPersona());
        
        
        
        try {
            asignacionTitularSuppvNew = asignacionTitularSuppvService.save(asignacionTitularSuppv);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionTitularSuppv", asignacionTitularSuppvNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
