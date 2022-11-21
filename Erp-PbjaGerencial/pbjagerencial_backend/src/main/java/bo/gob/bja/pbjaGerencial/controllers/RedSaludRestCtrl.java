package bo.gob.bja.pbjaGerencial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.RedSalud;
import bo.gob.bja.pbjaGerencial.services.IRedSaludService;

@RestController
@RequestMapping("/api")
public class RedSaludRestCtrl {

    @Autowired
    private IRedSaludService redSaludService;
    
    @GetMapping("/redSalud/{codigoDepartamento}")
    public List<RedSalud> index(@PathVariable String codigoDepartamento){
        return redSaludService.listRedSaludByDepartamento(codigoDepartamento);
    }

}
