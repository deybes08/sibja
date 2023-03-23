package bo.gob.bja.suppv22.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv22.entitiesSecondary.PersonaMadres;
import bo.gob.bja.suppv22.services.IPersonaMadresService;

@RestController
@RequestMapping("/api")
public class PersonaMadresRestCtrl {
    
    @Autowired
    private IPersonaMadresService personaService;


    @GetMapping("/personaMadres/PersonasSinAbonoCuentaDepartamento/{page}/{busqueda}/{estado}/{departamento}")
    public Page<PersonaMadres> findAllPersonasSinAbonoCuentaDepartamento(@PathVariable Integer page, @PathVariable String busqueda, @PathVariable String estado, @PathVariable String departamento){
        if(busqueda.isEmpty()){
            busqueda="";
        }

        return personaService.findAllPersonasSinAbonoCuentaDepartamento(PageRequest.of(page, 10),busqueda, estado, departamento);     

    }
    
    @GetMapping("/personaMadres/PersonasSinAbonoCuentaEstado/{page}/{busqueda}/{estado}")
    public Page<PersonaMadres> PersonasSinAbonoCuentaEstado(@PathVariable Integer page, @PathVariable String busqueda, @PathVariable String estado){
        if(busqueda.isEmpty()){
            busqueda="";
        }
        
        return personaService.findAllPersonasSinAbonoCuenta(PageRequest.of(page, 10),busqueda, estado);   
    }
    
    @GetMapping("/personaMadres/PersonasObservaciones/{carnet}/{codigoUnico}")
    public List<PersonaMadres> personasObservaciones(@PathVariable String carnet, @PathVariable Long codigoUnico){          
        
        return personaService.observacionPersona(carnet, codigoUnico);
    }
    
}
