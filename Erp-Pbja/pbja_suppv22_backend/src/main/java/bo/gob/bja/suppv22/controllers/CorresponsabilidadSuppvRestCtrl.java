package bo.gob.bja.suppv22.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv22.entitiesSecondary.CorresponsabilidadSuppv;
import bo.gob.bja.suppv22.services.ICorresponsabilidadSuppvService;

@RestController
@RequestMapping("/api")
public class CorresponsabilidadSuppvRestCtrl {
    
    @Autowired
    private ICorresponsabilidadSuppvService corresponsabilidadSuppvService;

    @GetMapping("/corresponsabilidadSuppv/buscarCorresponsabilidad/{idGestante}")
    public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(@PathVariable Long idGestante) {
        return corresponsabilidadSuppvService.buscaGestanteSuppvCorresponsabilidad(idGestante);
    }
}
