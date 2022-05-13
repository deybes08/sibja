package bo.gob.bja.pbjaGerencial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Municipio;
import bo.gob.bja.pbjaGerencial.services.IMunicipioService;

@RestController
@RequestMapping("/api")
public class MunicipioRestCtrl {
	
    @Autowired
    private IMunicipioService municipioService;
    
    @GetMapping("/municipio/{IdProvincia}")
    public List<Municipio> index(@PathVariable Long IdProvincia){
        return municipioService.listMunicipiosByProvincia(IdProvincia);
    }

}
