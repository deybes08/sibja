package bo.gob.bja.pbja.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.PersonaBJA;
import bo.gob.bja.pbja.services.IPersonaBJAService;

@RestController
@RequestMapping("/api")
public class PersonaBJARestCtrl {
    
    @Autowired
    private IPersonaBJAService personaBJAService;

    @GetMapping("/personaBja/buscar/{documento}/{nacimiento}")
    public List<PersonaBJA> buscaPersonaBja(@PathVariable String documento, @PathVariable String nacimiento){
        // DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        // String dateToString = df.format(dt);
        return personaBJAService.buscaPersonaBja(documento, nacimiento);
    }
}
