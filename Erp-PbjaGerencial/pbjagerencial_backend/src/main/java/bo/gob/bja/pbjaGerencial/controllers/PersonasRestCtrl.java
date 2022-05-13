package bo.gob.bja.pbjaGerencial.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.services.IPersonaService;

@RestController
@RequestMapping("/api")
public class PersonasRestCtrl {
    @Autowired
    private IPersonaService personaService;


    /*@GetMapping("/persona/PersonasSinAbonoCuentaDepartamento/{page}/{busqueda}/{estado}/{departamento}")
    public Page<Persona> findAllPersonasSinAbonoCuentaDepartamento(@PathVariable Integer page, @PathVariable String busqueda, @PathVariable String estado, @PathVariable String departamento){
        if(busqueda.isEmpty()){
        	busqueda="";
        }

        return personaService.findAllPersonasSinAbonoCuentaDepartamento(PageRequest.of(page, 10),busqueda, estado, departamento);     

    }*/

}
