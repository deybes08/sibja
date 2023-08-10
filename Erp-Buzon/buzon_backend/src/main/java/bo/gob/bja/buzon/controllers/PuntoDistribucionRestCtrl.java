package bo.gob.bja.buzon.controllers;

import bo.gob.bja.buzon.entities.PuntoDistribucionSedem;
import bo.gob.bja.buzon.services.IPuntoDistribucionSedemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PuntoDistribucionRestCtrl {

    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;

    @GetMapping("puntoDistribucionSedem/page/{page}/{idMunicipio}")
    public Page<PuntoDistribucionSedem> index(@PathVariable Integer page, @PathVariable Long idMunicipio) {
        return puntoDistribucionSedemService.findByMunicipioIdMunicipio(idMunicipio, PageRequest.of(page, 10));
    }
}
