package bo.gob.bja.pbjaGerencial.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.PresupuestoActivacion;
import bo.gob.bja.pbjaGerencial.services.IPresupuestoActivacionService;

@RestController
@RequestMapping("/api")
public class PresupuestoActivacionRestCtrl {

    @Autowired
    private IPresupuestoActivacionService presupuestoActivacionService;
    
    @GetMapping("/presupuestoActivacion/{depto}")
    public PresupuestoActivacion findbyPresupuestoDepartamento(@PathVariable String depto){
        return presupuestoActivacionService.findbyPresupuestoDepartamento(depto);
    }
    
    @GetMapping("/presupuestoActivacion/gestion/{depto}/{gestion}")
    public PresupuestoActivacion findbyPresupuestoDepartamentoGestion(@PathVariable String depto,@PathVariable String gestion){
        return presupuestoActivacionService.findbyPresupuestoDepartamentoGestion(depto,gestion);
    }
    
}
