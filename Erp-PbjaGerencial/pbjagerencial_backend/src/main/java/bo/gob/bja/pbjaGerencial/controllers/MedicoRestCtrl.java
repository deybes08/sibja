package bo.gob.bja.pbjaGerencial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Medico;
import bo.gob.bja.pbjaGerencial.services.IMedicoService;

@RestController
@RequestMapping("/api")
public class MedicoRestCtrl {
    
    @Autowired
    private IMedicoService medicoService;
    
    @GetMapping("/medico/activos")
    public List<Medico> medicoActivos(){
        return medicoService.listMedicosActivos();
    }

    @GetMapping("/medico/{IdMedico}")
    public Medico medicoById(@PathVariable Long IdMedico){
        return medicoService.medicoById(IdMedico);
    }
    
    @GetMapping("/medico/todos")
    public List<Medico> medicoTodos(){
        return medicoService.listMedicos();
    }
    
    @GetMapping("/medico/establecimiento/{idCentroSalud}")
    public List<Medico> medicoTodos(@PathVariable Long idCentroSalud){
        return medicoService.listMedicosEstableciemiento(idCentroSalud);
    }

}
