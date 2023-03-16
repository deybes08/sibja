package bo.gob.bja.suppv22.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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

import bo.gob.bja.suppv22.entities.Persona;
import bo.gob.bja.suppv22.services.IPersonaService;

@RestController
@RequestMapping("/api")
public class PersonaRestCtrl {
    
    @Autowired
    private IPersonaService personaService;
    
    @GetMapping("/persona")
    public List<Persona> index(){
        return personaService.findAll();
    }

    @GetMapping("/persona/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Persona persona = null;
        Map<String, Object> response = new HashMap<>();

        try {
            persona = personaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (persona == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Persona>(persona, HttpStatus.OK);
    }

    @PostMapping("/persona")
    public ResponseEntity<?> create(@RequestBody Persona persona) {

        Persona personaNew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {            
            personaNew = personaService.save(persona);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("persona", personaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/persona/{id}")
    public ResponseEntity<?> update(@RequestBody Persona persona, @PathVariable Long id) {
        
        Persona personaActual = personaService.findById(id);
        Persona personaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (personaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            personaActual.setNroDocumento(persona.getNroDocumento());
            personaActual.setComplemento(persona.getComplemento());
            personaActual.setNombres(persona.getNombres());
            personaActual.setPrimerApellido(persona.getPrimerApellido());
            personaActual.setSegundoApellido(persona.getSegundoApellido());
            personaActual.setCorreoElectronico(persona.getCorreoElectronico());
            personaActual.setFoto(persona.getFoto());
            personaActual.setTelefono(persona.getTelefono());
            personaActual.setCelular(persona.getCelular());
            personaActual.setDireccion(persona.getDireccion());
            personaActual.setFechaNacimiento(persona.getFechaNacimiento());
            personaActual.setTipoSangre(persona.getTipoSangre());
            personaActual.setExtension(persona.getExtension());
            personaActual.setGenero(persona.getGenero());
            personaActual.setTipoDocumento(persona.getTipoDocumento());

            personaUpdate = personaService.save(personaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("persona", personaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/persona/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            personaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
    
    @GetMapping("/persona/busca/{documento}/{nacimiento}/{complemento}")
    public List<Persona> busca(@PathVariable String documento,@PathVariable String nacimiento
    , @PathVariable String complemento) throws ParseException {
        if(complemento.isEmpty()){
            complemento="";
        }
        Date fechaNacimiento = new SimpleDateFormat("yyyy-MM-dd").parse(nacimiento);
        return personaService.findPersonaBusqueda(documento, complemento, fechaNacimiento);
    }
}
