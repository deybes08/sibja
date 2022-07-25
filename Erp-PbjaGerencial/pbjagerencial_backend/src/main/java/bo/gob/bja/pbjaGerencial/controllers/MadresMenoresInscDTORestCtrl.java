package bo.gob.bja.pbjaGerencial.controllers;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.MadresMenoresInscDTO;
import bo.gob.bja.pbjaGerencial.services.IMadresMenoresInscDTOService;

@RestController
@RequestMapping("/api")
public class MadresMenoresInscDTORestCtrl {

    @Autowired
    private IMadresMenoresInscDTOService madresMenoresInscDTOService;
    
    @GetMapping("/madresMenores/madresMenoresInscritos/{fechaInicio}/{fechaFin}/{depto}")
    public List<MadresMenoresInscDTO> madresMenoresInscritos(@PathVariable String fechaInicio, @PathVariable String fechaFin, @PathVariable String depto){
        return madresMenoresInscDTOService.listMadresMenoresInscritos(Date.valueOf(fechaInicio), Date.valueOf(fechaFin), depto);
    }
}
