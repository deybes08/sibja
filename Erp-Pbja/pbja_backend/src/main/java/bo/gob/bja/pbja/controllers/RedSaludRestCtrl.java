package bo.gob.bja.pbja.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.RedSalud;
import bo.gob.bja.pbja.services.IRedSaludService;

@RestController
@RequestMapping("/api")
public class RedSaludRestCtrl {
    
    @Autowired
    private IRedSaludService redSaludService;
    
    @GetMapping("/redSalud/{IdDepartamento}")
    public List<RedSalud> index(@PathVariable Long IdDepartamento){
        return redSaludService.listRedSaludByDepartamento(IdDepartamento);
    }
}
