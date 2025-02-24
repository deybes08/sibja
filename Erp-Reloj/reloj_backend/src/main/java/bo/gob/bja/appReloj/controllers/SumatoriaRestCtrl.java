package bo.gob.bja.appReloj.controllers;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.appReloj.dto.SumatoriaDto;
import bo.gob.bja.appReloj.services.IIclockTransactionCBService;
import bo.gob.bja.appReloj.services.IIclockTransactionScPService;
import bo.gob.bja.appReloj.services.IIclockTransactionService;
import bo.gob.bja.appReloj.services.IIclockTransactionSpService;
import bo.gob.bja.appReloj.services.IIclockTransactionTOService;

@RestController
@RequestMapping("/api")
public class SumatoriaRestCtrl<IIclockTransactionSPService> {
    
    @Autowired
    private IIclockTransactionScPService iclockTransactionScPService;

    @Autowired
    private IIclockTransactionSpService iclockTransactionSPService;

    @Autowired
    private IIclockTransactionService iclockTransactionService;

    @Autowired
    private IIclockTransactionCBService iclockTransactionCBService;

    @Autowired
    private IIclockTransactionTOService iclockTransactionTOService;

    @GetMapping("/sumatoria/scp/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public SumatoriaDto sumatoriaSantaCruzPando(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionScPService.listSumatoriaScP(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/sumatoria/sp/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public SumatoriaDto sumatoriaSucrePotosi(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionSPService.listSumatoriaSP(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/sumatoria/nlp/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public SumatoriaDto sumatoriaNacionalLaPaz(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionService.listSumatoria(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/sumatoria/cb/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public SumatoriaDto sumatoriaCochabambaBeni(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionCBService.listSumatoriaCB(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/sumatoria/to/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public SumatoriaDto sumatoriaTarijaOruro(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionTOService.listSumatoriaTO(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }
}
