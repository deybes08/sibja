package bo.gob.bja.pbjaGerencial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entities.GestionSuppvDTO;
import bo.gob.bja.pbjaGerencial.services.ISuppvDTOService;

@RestController
@RequestMapping("/api")
public class SuppvDTORestCtrl {
	
    @Autowired
    private ISuppvDTOService suppvDTOService;
    
    @GetMapping("/suppv/yearsSuppv")
    public List<GestionSuppvDTO> findAllYearsSuppv() {
        return suppvDTOService.findAllYearsSuppv();
    }
    
}
