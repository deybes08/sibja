package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.services.ISubsidioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SubsidioRestCtrl {

    @Autowired
    private ISubsidioService subsidioService;

    @GetMapping("/subsidio/{id}")
    public Subsidio show(@PathVariable Long id) {
        return subsidioService.findById(id);
    }
    
    @GetMapping("/subsidio/verificarSubsidios/{idPersona}")
    public List<Subsidio> index(@PathVariable Long idPersona) {
        return subsidioService.verificarSubsidiosActivos(idPersona);
    }

}
