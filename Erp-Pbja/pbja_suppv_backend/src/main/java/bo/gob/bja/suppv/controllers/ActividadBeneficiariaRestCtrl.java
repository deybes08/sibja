package bo.gob.bja.suppv.controllers;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import bo.gob.bja.suppv.entities.Persona;
import bo.gob.bja.suppv.entitiesDtos.ActividadBeneficiariaDTO;
import bo.gob.bja.suppv.services.IActividadBeneficiariaService;
import bo.gob.bja.suppv.services.IPersonaService;

@RestController
@RequestMapping("/api")
public class ActividadBeneficiariaRestCtrl {

    @Autowired
    private IActividadBeneficiariaService actividadBeneficiariaService;
    
    @Autowired
    private IPersonaService personaService;

    @GetMapping("/actividadBeneficiaria/{idActividad}")
    public List<ActividadBeneficiaria> index(@PathVariable Long idActividad) {
        return actividadBeneficiariaService.findByActividadIdActividad(idActividad);
    }

    @PostMapping("/actividadBeneficiaria")
    public ResponseEntity<?> create(@RequestBody ActividadBeneficiariaDTO actividadBeneficiaria) {
        
        ActividadBeneficiaria actividadBeneficiariaNew = null;

        Map<String, Object> response = new HashMap<>();
        
        ActividadBeneficiaria nuevoActividadBeneficiaria = new ActividadBeneficiaria();
        Persona persona = personaService.findById(actividadBeneficiaria.getIdPersona());

        ActividadBeneficiaria actividadBeneficiariaExist = actividadBeneficiariaService.findByPersonaIdpersonaAndActividadIdActividad(actividadBeneficiaria.getIdPersona(), actividadBeneficiaria.getActividad().getIdActividad());
        
        
        
        if(actividadBeneficiariaExist == null) {
            nuevoActividadBeneficiaria.setActividad(actividadBeneficiaria.getActividad());
            nuevoActividadBeneficiaria.setPersona(persona);

            try {
                actividadBeneficiariaNew = actividadBeneficiariaService.save(nuevoActividadBeneficiaria);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("actividadBeneficiaria", actividadBeneficiariaNew);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        } else {
            response.put("status", 406);
            response.put("mensaje", "No se realizo el registro, la beneficiaria ya fue agregada a la brigada actual");
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/actividadBeneficiaria/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            actividadBeneficiariaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/actividadBeneficiaria/persona/{idPersona}/{idActividad}")
    public ActividadBeneficiaria getBeneficiaria(@PathVariable Long idPersona, @PathVariable Long idActividad) {
        return actividadBeneficiariaService.findByPersonaIdpersonaAndActividadIdActividad(idPersona, idActividad);
    }
}
