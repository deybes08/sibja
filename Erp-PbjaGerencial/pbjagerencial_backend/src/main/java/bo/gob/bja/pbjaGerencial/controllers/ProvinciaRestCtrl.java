package bo.gob.bja.pbjaGerencial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Provincia;
import bo.gob.bja.pbjaGerencial.services.IProvinciaService;

@RestController
@RequestMapping("/api")
public class ProvinciaRestCtrl {
    
    @Autowired
    private IProvinciaService provinciaService;
    
    @GetMapping("/provincia/{codigoDepartamento}")
    public List<Provincia> index(@PathVariable String codigoDepartamento){
        return provinciaService.listProvinciasByDepartamento(codigoDepartamento);
    }

}
