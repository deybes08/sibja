package bo.gob.bja.pbjaGerencial.controllers;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTOMes;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosMontosDTO;
import bo.gob.bja.pbjaGerencial.services.IActivacionPagosDTOService;

@RestController
@RequestMapping("/api")
public class ActivacionPagosDTORestCtrl {
	
    @Autowired
    private IActivacionPagosDTOService activacionPagosDTOService;
    
    @GetMapping("/activacionpagos/pagosSintesis/{fechaInicio}/{fechaFin}/{depto}")
    public List<ActivacionPagosDTO> pagosSintesis(@PathVariable String fechaInicio, @PathVariable String fechaFin, @PathVariable String depto){
        return activacionPagosDTOService.listPagosSintesis(Date.valueOf(fechaInicio), Date.valueOf(fechaFin),depto);
    }

    @GetMapping("/activacionpagos/acivacionSintesis/{fechaInicio}/{fechaFin}")
    public List<ActivacionPagosDTO> acivacionSintesis(@PathVariable String fechaInicio, @PathVariable String fechaFin){
        return activacionPagosDTOService.listActivacionSintesis(Date.valueOf(fechaInicio), Date.valueOf(fechaFin));
    }
    
    @GetMapping("/activacionpagos/acivacionSintesisxMes/{fechaInicio}/{fechaFin}/{depto}")
    public List<ActivacionPagosDTOMes> acivacionSintesisxMes(@PathVariable String fechaInicio, @PathVariable String fechaFin, @PathVariable String depto){
        return activacionPagosDTOService.listActivacionMesSintesis(Date.valueOf(fechaInicio), Date.valueOf(fechaFin), depto);
    }
    
    @GetMapping("/activacionpagos/activacionPagosMontos/{fechaInicio}/{fechaFin}/{depto}")
    public List<ActivacionPagosMontosDTO> activacionPagosMontos(@PathVariable String fechaInicio, @PathVariable String fechaFin, @PathVariable String depto){
        return activacionPagosDTOService.listActivacionPagosMontos(Date.valueOf(fechaInicio), Date.valueOf(fechaFin), depto);
    }

}
