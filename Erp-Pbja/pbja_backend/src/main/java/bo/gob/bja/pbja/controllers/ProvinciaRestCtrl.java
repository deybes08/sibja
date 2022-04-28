package bo.gob.bja.pbja.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.Provincia;
import bo.gob.bja.pbja.services.IProvinciaService;

@RestController
@RequestMapping("/api")
public class ProvinciaRestCtrl {
    
    @Autowired
    private IProvinciaService provinciaService;
    
    @GetMapping("/provincia/{IdDepartamento}")
    public List<Provincia> index(@PathVariable Long IdDepartamento){
        return provinciaService.listProvinciasByDepartamento(IdDepartamento);
    }
}
