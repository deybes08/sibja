package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import bo.gob.bja.suppv.entities.Persona;
import bo.gob.bja.suppv.entities.Subsidio;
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
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ITitularService;

@RestController
@RequestMapping("/api")
public class AsignacionTitularSuppvRestCtrl {

    @Autowired
    private IAsignacionTitularSuppvService asignacionTitularSuppvService;
    
    @Autowired
    private IPersonaService personaService;
    
    @Autowired
    private ITitularService titularService;
    
    @Autowired
    private ISubsidioService subsidioService;

    @PostMapping("/asignacionTitularSuppv")
    public ResponseEntity<?> create(@RequestBody AsignacionTitularSuppvDTO asignacionTitularSuppvDTO) {
        
        Map<String, Object> response = new HashMap<>();
        AsignacionTitularSuppv asignacionTitularSuppvNew = null;
        
        try {
            Subsidio subsidio = subsidioService.findById(asignacionTitularSuppvDTO.getIdSubsidio());
            Persona persona = personaService.findById(asignacionTitularSuppvDTO.getIdPersona());
            AsignacionTitularSuppv asignacionTitularSuppv = new AsignacionTitularSuppv();
            
            Titular titularNew =null;           
            Titular titular = new Titular();
            titular.setPersona(persona);
            titularNew = titularService.save(titular);

            asignacionTitularSuppv.setTitular(titularNew);
            asignacionTitularSuppv.setEstado(Boolean.TRUE);
            asignacionTitularSuppv.setSubsidio(subsidio);
        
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
