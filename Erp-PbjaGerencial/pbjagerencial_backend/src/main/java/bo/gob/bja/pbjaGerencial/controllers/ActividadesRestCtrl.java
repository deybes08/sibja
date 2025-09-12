package bo.gob.bja.pbjaGerencial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.CataActividad;
import bo.gob.bja.pbjaGerencial.services.ICataActividadService;

@RestController
@RequestMapping("/api")
public class ActividadesRestCtrl {
    
    @Autowired
    private ICataActividadService cataActividadService ;

    @GetMapping("/cataActividad")
    public List<CataActividad> listActividadesActivos(){
        return cataActividadService.listActividadActivos();
    }
}
