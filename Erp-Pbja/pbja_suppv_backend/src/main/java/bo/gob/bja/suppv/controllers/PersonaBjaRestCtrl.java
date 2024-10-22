package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entitiesDtos.PersonaTitularDto;
import bo.gob.bja.suppv.entitiesSecondary.Persona;
import bo.gob.bja.suppv.services.IPersonaBjaService;

@RestController
@RequestMapping("/api")
public class PersonaBjaRestCtrl {
    
    @Autowired
    private IPersonaBjaService personaBjaService;

    @GetMapping("/persona/busqueda/{busqueda}")
    public ResponseEntity<?> show(@PathVariable String busqueda){
        
        Persona persona = null;
        Map<String, Object> response = new HashMap<>();

        try {
            persona = personaBjaService.findByPersonaBja(busqueda);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getCause().toString()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (persona == null) {
            response.put("status", 404);
            response.put("mensaje", "La beneficiaria(o) con número de documento: ".concat(busqueda).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        response.put("status", 200);
        response.put("mensaje", "Se ha encontro a la Beneficiaria(o)");
        response.put("persona", persona);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/persona/busquedaBja/{busqueda}")
    public ResponseEntity<?> showPersonaBja(@PathVariable String busqueda){
        
        List<PersonaTitularDto> persona = null;
        Map<String, Object> response = new HashMap<>();

        try {
            persona = personaBjaService.findPersonaDto(busqueda);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getCause().toString()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (persona == null) {
            response.put("status", 404);
            response.put("mensaje", "La beneficiaria(o) con número de documento: ".concat(busqueda).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        response.put("status", 200);
        response.put("mensaje", "Se ha encontro a la Beneficiaria(o)");
        response.put("personas", persona);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
