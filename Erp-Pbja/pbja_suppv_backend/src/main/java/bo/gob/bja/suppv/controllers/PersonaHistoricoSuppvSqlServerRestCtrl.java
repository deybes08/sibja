package bo.gob.bja.suppv.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entitiesSecondary.PersonaSuppvHistoricoSqlServer;
import bo.gob.bja.suppv.services.IPersonaSuppvHistoricoSqlServerService;

@RestController
@RequestMapping("/api")
public class PersonaHistoricoSuppvSqlServerRestCtrl<personaSuppvSqlServeOrService> {
    
    @Autowired
    private IPersonaSuppvHistoricoSqlServerService personaSuppvSqlServerService;

    @GetMapping("/personaHistoricoSuppvSqlServer/{busqueda}")
    public List<PersonaSuppvHistoricoSqlServer> listDetallePaqueteHabilitado(@PathVariable String busqueda) {
        return personaSuppvSqlServerService.findByPersonaBja(busqueda);
    }
}
