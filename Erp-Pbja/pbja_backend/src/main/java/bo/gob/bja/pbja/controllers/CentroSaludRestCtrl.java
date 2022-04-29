package bo.gob.bja.pbja.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.CentroSalud;
import bo.gob.bja.pbja.services.ICentroSaludService;

@RestController
@RequestMapping("/api")
public class CentroSaludRestCtrl {
    
    @Autowired
    private ICentroSaludService centroSaludService;
    
    @GetMapping("/centroSalud/{IdMunicipio}/{IdRedSalud}")
    public List<CentroSalud> centroSaludByMunicipioAndRedSalud(@PathVariable Long IdMunicipio, @PathVariable Long IdRedSalud){
        return centroSaludService.listCentroSaludByIdMunicipioAndIdRedSalud(IdMunicipio, IdRedSalud);
    }
}
