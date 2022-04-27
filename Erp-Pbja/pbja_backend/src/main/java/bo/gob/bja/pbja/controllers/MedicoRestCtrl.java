package bo.gob.bja.pbja.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.Medico;
import bo.gob.bja.pbja.services.IMedicoService;

@RestController
@RequestMapping("/api")
public class MedicoRestCtrl {
    
    @Autowired
    private IMedicoService medicoService;
    
    @GetMapping("/medico")
    public List<Medico> medicoActivos(){
        return medicoService.listMedicosActivos();
    }

    @GetMapping("/medico/{IdMedico}")
    public Medico medicoById(@PathVariable Long IdMedico){
        return medicoService.medicoById(IdMedico);
    }
}
