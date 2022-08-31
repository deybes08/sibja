package bo.gob.bja.bancarizacion.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesBeneficiario;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservados;
import bo.gob.bja.bancarizacion.services.IEstadoBeneficiarioService;

@RestController
@RequestMapping("/api")
public class EstadoBeneficiarioRestCtrl {

    @Autowired
    private IEstadoBeneficiarioService estadoBeneficiarioService;
    
    @GetMapping("/estadoBeneficiario/findAllControlesActivadosUltimaActivacion/{page}/{busqueda}")
    public Page<ControlesBeneficiario> findAllControlesActivadosUltimaActivacion(@PathVariable Integer page, @PathVariable String busqueda){
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        return estadoBeneficiarioService.findAllControlesActivadosUltimaActivacion(PageRequest.of(page, 10),busqueda);     
    }
    
    @GetMapping("/estadoBeneficiario/findAllControlesPagadosAbono/{page}/{busqueda}")
    public Page<ControlesBeneficiario> findAllControlesPagadosAbono(@PathVariable Integer page, @PathVariable String busqueda){
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        return estadoBeneficiarioService.findAllControlesPagadosAbono(PageRequest.of(page, 10),busqueda);     
    }
    
    @GetMapping("/estadoBeneficiario/findAllControlesObservadosAbono/{page}/{busqueda}")
    public Page<ControlesObservados> findAllControlesObservadosAbono(@PathVariable Integer page, @PathVariable String busqueda){
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        return estadoBeneficiarioService.findAllControlesObservadosAbono(PageRequest.of(page, 10),busqueda);     
    }
}
