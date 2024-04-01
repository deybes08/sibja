package bo.gob.bja.bancarizacion.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.bancarizacion.entitiesSecondary.Persona;
import bo.gob.bja.bancarizacion.services.IPersonaService;

@RestController
@RequestMapping("/api")
public class PersonasRestCtrl {
    
    @Autowired
    private IPersonaService personaService;


    @GetMapping("/persona/PersonasSinAbonoCuentaDepartamento/{page}/{busqueda}/{estado}/{departamento}")
    public Page<Persona> findAllPersonasSinAbonoCuentaDepartamento(@PathVariable Integer page, @PathVariable String busqueda, @PathVariable String estado, @PathVariable String departamento){
        if(busqueda.isEmpty()){
        	busqueda="";
        }

        return personaService.findAllPersonasSinAbonoCuentaDepartamento(PageRequest.of(page, 10),busqueda, estado, departamento);     

    }
    
    @GetMapping("/persona/PersonasSinAbonoCuentaEstado/{page}/{busqueda}/{estado}")
    public Page<Persona> PersonasSinAbonoCuentaEstado(@PathVariable Integer page, @PathVariable String busqueda, @PathVariable String estado){
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        
        return personaService.findAllPersonasSinAbonoCuenta(PageRequest.of(page, 10),busqueda, estado);   
    }
    
    @GetMapping("/persona/PersonasObservaciones/{carnet}/{codigoUnico}")
    public List<Persona> personasObservaciones(@PathVariable String carnet, @PathVariable Long codigoUnico){          
        
        return personaService.observacionPersona(carnet, codigoUnico);
    }
        
    @GetMapping("/persona/{busqueda}")
    public ResponseEntity<?> show(@PathVariable String busqueda){
        
    	Persona persona = null;
        Map<String, Object> response = new HashMap<>();

        try {
            persona = personaService.findByPersonaBja(busqueda);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (persona == null) {
            response.put("mensaje", "El Parametro: ".concat(busqueda).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        
        response.put("mensaje", "Se ha encontro al Beneficiario");
        response.put("persona", persona);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @GetMapping("/persona/PersonasBja/{page}/{busqueda}")
    public Page<Persona> findAllPersonasBja(@PathVariable Integer page, @PathVariable String busqueda){    	
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        return personaService.findAllPersonasBja(PageRequest.of(page, 10),busqueda);    
    }

    @GetMapping("/persona/bancarizacion/{busqueda}")
    public ResponseEntity<?> showPersonaBancarizacion(@PathVariable String busqueda){
        
    	Persona persona = null;
        Map<String, Object> response = new HashMap<>();

        try {
            persona = personaService.findByPersonaBancarizacion(busqueda);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (persona == null) {
            response.put("status", 404);
            response.put("mensaje", "El Parametro: ".concat(busqueda).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        response.put("status", 200);
        response.put("mensaje", "Se ha encontro al Beneficiario");
        response.put("persona", persona);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
}
