package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import bo.gob.bja.suppv.services.ICorresponsabilidadSuppvService;

@RestController
@RequestMapping("/api")
public class CorresponsabilidadSuppvRestCtrl {

    @Autowired
    private ICorresponsabilidadSuppvService corresponsabilidadService;

    @GetMapping("/corresponsabilidadSuppv/buscarCorresponsabilidadesMadre/{id}")
    public List<CorresponsabilidadesSuppv> buscar(@PathVariable Long id) {
        return corresponsabilidadService.buscarCorresponsabilidadesMadre(id);
    }

}
