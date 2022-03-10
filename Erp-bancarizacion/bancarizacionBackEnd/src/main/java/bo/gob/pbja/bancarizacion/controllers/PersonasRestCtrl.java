package bo.gob.pbja.bancarizacion.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.pbja.bancarizacion.entitiesSecondary.Persona;
import bo.gob.pbja.bancarizacion.services.IPersonaService;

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
    
}
