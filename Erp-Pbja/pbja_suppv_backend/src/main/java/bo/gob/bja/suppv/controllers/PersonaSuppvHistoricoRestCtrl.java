package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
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

import bo.gob.bja.suppv.entities.MotivoEdicionPaquete;
import bo.gob.bja.suppv.entities.MotivoEdicionPersona;
import bo.gob.bja.suppv.entities.PersonaSuppvHistorico;
import bo.gob.bja.suppv.services.IMotivoEdicionPaqueteService;
import bo.gob.bja.suppv.services.IMotivoEdicionPersonaService;
import bo.gob.bja.suppv.services.IPersonaSuppvHistoricoService;

@RestController
@RequestMapping("/api")
public class PersonaSuppvHistoricoRestCtrl {
    
    @Autowired
    private IPersonaSuppvHistoricoService personaService;

    @Autowired
    private IMotivoEdicionPersonaService motivoPersonaService;

    @Autowired
    private IMotivoEdicionPaqueteService motivoPaqueteService;
    
    @GetMapping("/personaHistorico/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        PersonaSuppvHistorico personaHistorico = null;
        Map<String, Object> response = new HashMap<>();

        try {
            personaHistorico = personaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (personaHistorico == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(personaHistorico, HttpStatus.OK);
    }

    @PostMapping("/personaHistorico")
    public ResponseEntity<?> create(@RequestBody PersonaSuppvHistorico personaSuppvHistorico) {
                
        PersonaSuppvHistorico personaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            personaNew = personaService.save(personaSuppvHistorico);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("status", 201);
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("persona", personaNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/personaHistorico/update/{id}")
    public ResponseEntity<?> updateActivity(@RequestBody PersonaSuppvHistorico personaSuppvHistorico, @PathVariable Long id) {

        PersonaSuppvHistorico personaSuppvHistoricoActual = personaService.findById(id);
        PersonaSuppvHistorico personaHistoricoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (personaSuppvHistoricoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        
        personaSuppvHistoricoActual.setDocumentoIdentidad(personaSuppvHistorico.getDocumentoIdentidad());
        personaSuppvHistoricoActual.setPrimerNombre(personaSuppvHistorico.getPrimerNombre());
        personaSuppvHistoricoActual.setSegundoNombre(personaSuppvHistorico.getSegundoNombre());
        personaSuppvHistoricoActual.setTercerNombre(personaSuppvHistorico.getTercerNombre());
        personaSuppvHistoricoActual.setPrimerApellido(personaSuppvHistorico.getPrimerApellido());
        personaSuppvHistoricoActual.setSegundoApellido(personaSuppvHistorico.getSegundoApellido());
        personaSuppvHistoricoActual.setTercerApellido(personaSuppvHistorico.getTercerApellido());
        personaSuppvHistoricoActual.setFechaNacimiento(personaSuppvHistorico.getFechaNacimiento());
        personaSuppvHistoricoActual.setMunicipio(personaSuppvHistorico.getMunicipio());
        personaSuppvHistoricoActual.setCondicion(personaSuppvHistorico.getCondicion());

        try {

            personaHistoricoUpdate = personaService.save(personaSuppvHistoricoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("persona", personaHistoricoUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/personaHistorico/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            personaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/personaHistorico/motivoPersona")
    public ResponseEntity<?> create(@RequestBody MotivoEdicionPersona motivoEdicionPersona) {
                
        MotivoEdicionPersona motivoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            motivoNew = motivoPersonaService.save(motivoEdicionPersona);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("status", 201);
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("motivo", motivoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/personaHistorico/motivoPaquete")
    public ResponseEntity<?> create(@RequestBody MotivoEdicionPaquete motivoEdicionPaquete) {
                
        MotivoEdicionPaquete motivoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            motivoNew = motivoPaqueteService.save(motivoEdicionPaquete);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("status", 201);
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("motivo", motivoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
