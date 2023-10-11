package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entitiesDtos.MedicoDTO;
import bo.gob.bja.servicios.services.IPersonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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

//@RestController
//@RequestMapping("/api/v1")
//@Tag(name = "Médicos")
public class PersonaRestCtrl {

    @Autowired
    private IPersonaService personaService;
    
    @Operation(summary = "Este endpoint devuelve un listado JSON de médicos activos por municipio.")
    @GetMapping("/medicos/{idMunicipio}")
    public ResponseEntity<?> show(@PathVariable Long idMunicipio) {

        List<MedicoDTO> medicosHabilitados;
        Map<String, Object> response = new HashMap<>();

        try {
            medicosHabilitados = personaService.findMedicoByIdMunicipio(idMunicipio);

        } catch (DataAccessException e) {

            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (medicosHabilitados == null) {

            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(medicosHabilitados, HttpStatus.OK);
    }
}
