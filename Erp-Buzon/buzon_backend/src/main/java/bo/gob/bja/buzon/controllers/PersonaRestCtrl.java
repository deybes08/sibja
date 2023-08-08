package bo.gob.bja.buzon.controllers;

import bo.gob.bja.buzon.entitiesSecondary.Persona;
import bo.gob.bja.buzon.services.IPersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PersonaRestCtrl {

    @Autowired
    private IPersonaService personaService;

    @GetMapping("/persona/PersonasBja/{page}/{busqueda}")
    public Page<Persona> findAllPersonasBja(@PathVariable Integer page, @PathVariable String busqueda) {
        if (busqueda.isEmpty()) {
            busqueda = "";
        }
        return personaService.findAllPersonasBja(PageRequest.of(page, 10), busqueda);
    }

}
