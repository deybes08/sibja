package bo.gob.bja.suppv.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.PersonaSuppvHistorico;
import bo.gob.bja.suppv.services.IPersonaSuppvHistoricoService;

@RestController
@RequestMapping("/api")
public class PersonaHistoricoSuppvPostgresRestCtrl {
    
    @Autowired
    private IPersonaSuppvHistoricoService personaSuppvService;

    @GetMapping("/personaHistoricoSuppvPostgres/{documentoIdentidad}")
    public List<PersonaSuppvHistorico> listDetallePaqueteHabilitado(@PathVariable String documentoIdentidad) {
        return personaSuppvService.findPersonaPostgres(documentoIdentidad);
    }
}
