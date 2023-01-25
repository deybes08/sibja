package bo.gob.bja.pbjaGerencial.controllers;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.GestionDeptosActivados;
import bo.gob.bja.pbjaGerencial.services.IActivacionPagosMontosDeptosDTOService;

@RestController
@RequestMapping("/api")
public class IActivacionPagosMontosDeptosDTORestCtrl {
     @Autowired
     private IActivacionPagosMontosDeptosDTOService activacionPagosMontosDeptosDTOService;

     @GetMapping("/presupuestoActivacionDeptos/{gestion}")
     public List<GestionDeptosActivados> listGestionDepto(@PathVariable Integer gestion) {
       return  activacionPagosMontosDeptosDTOService.listGestionDepto(gestion);

    }
}
