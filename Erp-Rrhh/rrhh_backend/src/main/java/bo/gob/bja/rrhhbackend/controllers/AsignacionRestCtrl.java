package bo.gob.bja.rrhhbackend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;
import bo.gob.bja.rrhhbackend.services.IAsignacionMunicipioService;

@RestController
@RequestMapping("/api")
public class AsignacionRestCtrl {
    
    @Autowired
    private IAsignacionMunicipioService asignacionService;
    
    @GetMapping("/asignacionMunicipio/{idMemorandum}")
    public List<AsignacionMunicipio> index(@PathVariable Long idMemorandum){

        List<AsignacionMunicipio> asignacionesMunicipios = asignacionService.getMunicipiosActivos(idMemorandum);
        return asignacionesMunicipios;
    }
}
