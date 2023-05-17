package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import bo.gob.bja.suppv.services.ICorresponsabilidadSuppvService;
import bo.gob.bja.suppv.services.ISubsidioService;

@RestController
@RequestMapping("/api")
public class CorresponsabilidadSuppvRestCtrl {

    @Autowired
    private ICorresponsabilidadSuppvService corresponsabilidadService;
    
    @Autowired
    private ISubsidioService subsidioService;
    
    @GetMapping("/corresponsabilidadSuppv/buscarCorresponsabilidadesMadre/{id}")
    public List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(@PathVariable Long id) {
        List<Subsidio> subsidio = subsidioService.subsidiosAsignados(id);
        for (int i = 0; i < subsidio.size(); i++) {
            if(subsidio.get(i).getIdCorresponsabilidadMigrado()==1){
                
            }
        }
        return corresponsabilidadService.buscarCorresponsabilidadesMadre(id);
    }

}
