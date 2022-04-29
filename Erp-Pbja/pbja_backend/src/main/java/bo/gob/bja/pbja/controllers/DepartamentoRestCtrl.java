package bo.gob.bja.pbja.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.Departamento;
import bo.gob.bja.pbja.services.IDepartamentoService;

@RestController
@RequestMapping("/api")
public class DepartamentoRestCtrl {
 
    @Autowired
    private IDepartamentoService departamentoService;
    
    @GetMapping("/departamento")
    public List<Departamento> index(){
        return departamentoService.listDepartamentos();
    }
}
