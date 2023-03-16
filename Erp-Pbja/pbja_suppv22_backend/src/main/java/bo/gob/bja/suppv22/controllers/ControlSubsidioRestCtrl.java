package bo.gob.bja.suppv22.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv22.entities.ControlSubsidio;
import bo.gob.bja.suppv22.entities.Subsidio;
import bo.gob.bja.suppv22.entities.TipoArea;
import bo.gob.bja.suppv22.parametros.RangoFechaPaquete;
import bo.gob.bja.suppv22.services.IControlSubsidioService;
import bo.gob.bja.suppv22.services.ITipoAreaService;

@RestController
@RequestMapping("/api")
public class ControlSubsidioRestCtrl {
    
    @Autowired
    private IControlSubsidioService controlSubsidioService;

    @Autowired
    private ITipoAreaService tipoAreaService;
    
    @GetMapping("/controlSubsidio")
    public List<ControlSubsidio> index(){
        return controlSubsidioService.findAll();
    }

    @GetMapping("/controlSubsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        ControlSubsidio controlSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            controlSubsidio = controlSubsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (controlSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<ControlSubsidio>(controlSubsidio, HttpStatus.OK);
    }

    @PostMapping("/controlSubsidio")
    public ResponseEntity<?> create(@RequestBody ControlSubsidio controlSubsidio) {

        ControlSubsidio controlSubsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            controlSubsidioNew = controlSubsidioService.save(controlSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("controlSubsidio", controlSubsidioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/controlSubsidio/{id}")
    public ResponseEntity<?> update(@RequestBody ControlSubsidio controlSubsidio, @PathVariable Long id) {
        
        ControlSubsidio controlSubsidioActual = controlSubsidioService.findById(id);
        ControlSubsidio controlSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (controlSubsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            controlSubsidioActual.setSubsidio(controlSubsidio.getSubsidio());
            controlSubsidioActual.setFechaControl(controlSubsidio.getFechaControl());
            controlSubsidioActual.setPrimeraHabilitacion(controlSubsidio.getPrimeraHabilitacion());
            controlSubsidioActual.setEstadoControlSubsidio(controlSubsidio.getEstadoControlSubsidio());
            controlSubsidioActual.setEstado(controlSubsidio.getEstado());

            controlSubsidioUpdate = controlSubsidioService.save(controlSubsidioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("ControlSubsidio", controlSubsidioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/controlSubsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            controlSubsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @GetMapping("/controlSubsidio/subsidio/{Subsidio}")
    public List<Subsidio> listaProductoCausa(@PathVariable Subsidio subsidio){
        return controlSubsidioService.findBySubsidio(subsidio);
    }

    
    @GetMapping("/controlSubsidio/calculaHabilitacion/{fum}/{control}")
    public ResponseEntity<?> calculaRangoFechasHabilitacion(@PathVariable Date fum, @PathVariable Date control){
        Map<String, Object> response = new HashMap<>();
        LocalDate pFechaFum = fum.toLocalDate();
        LocalDate pFechaControl = control.toLocalDate();
        
        Integer nroPaquete = 0;
        Integer mesGestacion = 0;
        LocalDate pFechaDesde = LocalDate.now();
        LocalDate pFechaHasta = LocalDate.now();

        if((pFechaFum.plusWeeks(16).isBefore(pFechaControl) || pFechaFum.plusWeeks(16).isEqual(pFechaControl))
        && (pFechaFum.plusWeeks(20).isAfter(pFechaControl))){
            nroPaquete = 1;
            mesGestacion = 5;
            pFechaDesde = pFechaFum.plusWeeks(16);
            pFechaDesde = pFechaDesde.plusDays(1);
            pFechaHasta = pFechaFum.plusWeeks(20);
        }
        else if((pFechaFum.plusWeeks(20).isBefore(pFechaControl) || pFechaFum.plusWeeks(20).isEqual(pFechaControl))
                && (pFechaFum.plusWeeks(24).isAfter(pFechaControl))){
                    nroPaquete = 2;
                    mesGestacion = 6;
                    pFechaDesde = pFechaFum.plusWeeks(20);
                    pFechaDesde = pFechaDesde.plusDays(1);
                    pFechaHasta = pFechaFum.plusWeeks(24);
        }
        else if((pFechaFum.plusWeeks(24).isBefore(pFechaControl) || pFechaFum.plusWeeks(24).isEqual(pFechaControl))
                && (pFechaFum.plusWeeks(28).isAfter(pFechaControl))){
                    nroPaquete = 3;
                    mesGestacion = 7;
                    pFechaDesde = pFechaFum.plusWeeks(24);
                    pFechaDesde = pFechaDesde.plusDays(1);
                    pFechaHasta = pFechaFum.plusWeeks(28);
        }
        else if((pFechaFum.plusWeeks(28).isBefore(pFechaControl) || pFechaFum.plusWeeks(28).isEqual(pFechaControl))
                && (pFechaFum.plusWeeks(32).isAfter(pFechaControl))){
                    nroPaquete = 4;
                    mesGestacion = 8;
                    pFechaDesde = pFechaFum.plusWeeks(28);
                    pFechaDesde = pFechaDesde.plusDays(1);
                    pFechaHasta = pFechaFum.plusWeeks(32);
        }
        else if((pFechaFum.plusWeeks(32).isBefore(pFechaControl) || pFechaFum.plusWeeks(32).isEqual(pFechaControl))
                && (pFechaFum.plusWeeks(36).isAfter(pFechaControl))){
                    nroPaquete = 4;
                    mesGestacion = 9;
                    pFechaDesde = pFechaFum.plusWeeks(32);
                    pFechaDesde = pFechaDesde.plusDays(1);
                    pFechaHasta = pFechaFum.plusWeeks(36);
        }
        else if(pFechaFum.plusWeeks(36).isBefore(pFechaControl) || pFechaFum.plusWeeks(36).isEqual(pFechaControl)
                && (pFechaFum.plusWeeks(40).isAfter(pFechaControl))){
                    nroPaquete = 4;
                    mesGestacion = 10;
                    pFechaDesde = pFechaFum.plusWeeks(36);
                    pFechaDesde = pFechaDesde.plusDays(1);
                    pFechaHasta = pFechaFum.plusWeeks(40);
        }
        else if(pFechaFum.plusWeeks(40).isBefore(pFechaControl) || pFechaFum.plusWeeks(40).isEqual(pFechaControl)){
                    nroPaquete = 4;
                    mesGestacion = 11;
                    pFechaDesde = pFechaFum.plusWeeks(40);
                    pFechaDesde = pFechaDesde.plusDays(1);
                    pFechaHasta = pFechaFum.plusWeeks(44);
        }
        else{
            nroPaquete = 0;
            mesGestacion = 0;
            pFechaDesde = LocalDate.now();
            pFechaHasta = LocalDate.now();

            response.put("mensaje", "No está en su Quinto mes de Gestación");
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.OK);
        }

        // if((pFechaFum.plusMonths(5).isBefore(pFechaControl) || pFechaFum.plusMonths(5).isEqual(pFechaControl))
        // && (pFechaFum.plusMonths(6).isAfter(pFechaControl))){
        //     nroPaquete = 1;
        //     mesGestacion = 5;
        //     pFechaDesde = pFechaFum.plusMonths(5);
        //     pFechaHasta = pFechaFum.plusMonths(6);
        //     pFechaHasta = pFechaHasta.minusDays(1);
        // }
        // else if((pFechaFum.plusMonths(6).isBefore(pFechaControl) || pFechaFum.plusMonths(6).isEqual(pFechaControl))
        //         && (pFechaFum.plusMonths(7).isAfter(pFechaControl))){
        //             nroPaquete = 2;
        //             mesGestacion = 6;
        //             pFechaDesde = pFechaFum.plusMonths(6);
        //             pFechaHasta = pFechaFum.plusMonths(7);
        //             pFechaHasta = pFechaHasta.minusDays(1);
        // }
        // else if((pFechaFum.plusMonths(7).isBefore(pFechaControl) || pFechaFum.plusMonths(7).isEqual(pFechaControl))
        //         && (pFechaFum.plusMonths(8).isAfter(pFechaControl))){
        //             nroPaquete = 3;
        //             mesGestacion = 7;
        //             pFechaDesde = pFechaFum.plusMonths(7);
        //             pFechaHasta = pFechaFum.plusMonths(8);
        //             pFechaHasta = pFechaHasta.minusDays(1);
        // }
        // else if((pFechaFum.plusMonths(8).isBefore(pFechaControl) || pFechaFum.plusMonths(8).isEqual(pFechaControl))
        //         && (pFechaFum.plusMonths(9).isAfter(pFechaControl))){
        //             nroPaquete = 4;
        //             mesGestacion = 8;
        //             pFechaDesde = pFechaFum.plusMonths(8);
        //             pFechaHasta = pFechaFum.plusMonths(9);
        //             pFechaHasta = pFechaHasta.minusDays(1);
        // }
        // else if((pFechaFum.plusMonths(9).isBefore(pFechaControl) || pFechaFum.plusMonths(9).isEqual(pFechaControl))
        //         && (pFechaFum.plusMonths(10).isAfter(pFechaControl))){
        //             nroPaquete = 4;
        //             mesGestacion = 9;
        //             pFechaDesde = pFechaFum.plusMonths(9);
        //             pFechaHasta = pFechaFum.plusMonths(10);
        //             pFechaHasta = pFechaHasta.minusDays(1);
        // }
        // else if(pFechaFum.plusMonths(10).isBefore(pFechaControl) || pFechaFum.plusMonths(10).isEqual(pFechaControl)){
        //             nroPaquete = 4;
        //             pFechaDesde = pFechaFum.plusMonths(10);
        //             pFechaHasta = pFechaFum.plusMonths(11);
        //             pFechaHasta = pFechaHasta.minusDays(1);

        //             Integer xMeses = 10;
        //             while(!((pFechaFum.plusMonths(xMeses).isBefore(pFechaControl) || pFechaFum.plusMonths(xMeses).isEqual(pFechaControl))
        //                     && (pFechaFum.plusMonths(xMeses+1).isAfter(pFechaControl)))){
        //                         xMeses++;
        //             }
        //             xMeses--;
        //             mesGestacion = xMeses;
        // }
        // else{
        //     nroPaquete = 0;
        //     mesGestacion = 0;
        //     pFechaDesde = LocalDate.now();
        //     pFechaHasta = LocalDate.now();

        //     response.put("mensaje", "No está en su Quinto mes de Gestación");
        //     return new ResponseEntity<Map<String, Object>>(response,HttpStatus.OK);
        // }

        response.put("mensaje", "OK");
        response.put("nroPaquete", nroPaquete);
        response.put("mesGestacion", mesGestacion);
        response.put("fechaDesde", pFechaDesde.toString());
        response.put("fechaHasta", pFechaHasta.toString());

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/controlSubsidio/cronogramaSuppv/{fum}")
    public List<RangoFechaPaquete> generaCronogramaSuppv(@PathVariable Date fum){        
        LocalDate pFechaFum = fum.toLocalDate();

        List<RangoFechaPaquete> ltCronograma = new ArrayList<>();
        RangoFechaPaquete auxRango;
        LocalDate pFechaDesde = LocalDate.now();
        LocalDate pFechaHasta = LocalDate.now();

        pFechaDesde = pFechaFum.plusWeeks(16);
        pFechaDesde = pFechaDesde.plusDays(1);
        pFechaHasta = pFechaFum.plusWeeks(20);
        auxRango = new RangoFechaPaquete();
        auxRango.setNumeroPaquete(1);
        auxRango.setFechaDesde(pFechaDesde.toString());
        auxRango.setFechaHasta(pFechaHasta.toString());
        ltCronograma.add(auxRango);

        pFechaDesde = pFechaFum.plusWeeks(20);
        pFechaDesde = pFechaDesde.plusDays(1);
        pFechaHasta = pFechaFum.plusWeeks(24);
        auxRango = new RangoFechaPaquete();
        auxRango.setNumeroPaquete(2);
        auxRango.setFechaDesde(pFechaDesde.toString());
        auxRango.setFechaHasta(pFechaHasta.toString());
        ltCronograma.add(auxRango);

        pFechaDesde = pFechaFum.plusWeeks(24);
        pFechaDesde = pFechaDesde.plusDays(1);
        pFechaHasta = pFechaFum.plusWeeks(28);
        auxRango = new RangoFechaPaquete();
        auxRango.setNumeroPaquete(3);
        auxRango.setFechaDesde(pFechaDesde.toString());
        auxRango.setFechaHasta(pFechaHasta.toString());
        ltCronograma.add(auxRango);

        pFechaDesde = pFechaFum.plusWeeks(28);
        pFechaDesde = pFechaDesde.plusDays(1);
        pFechaHasta = pFechaFum.plusWeeks(44);//semana 11
        auxRango = new RangoFechaPaquete();
        auxRango.setNumeroPaquete(4);
        auxRango.setFechaDesde(pFechaDesde.toString());
        auxRango.setFechaHasta(pFechaHasta.toString());
        ltCronograma.add(auxRango);

        // for (int i = 5; i < 9; i++) {
        //     pFechaDesde = pFechaFum.plusMonths(i);
        //     pFechaHasta = pFechaFum.plusMonths(i+1);
        //     pFechaHasta = pFechaHasta.minusDays(1);
            
        //     auxRango = new RangoFechaPaquete();
        //     auxRango.setNumeroPaquete(i-4);

        //     auxRango.setFechaDesde(pFechaDesde.toString());
        //     auxRango.setFechaHasta(pFechaHasta.toString());
        //     ltCronograma.add(auxRango);
        // }

        return ltCronograma;
    }

    @GetMapping("/controlSubsidio/calculaVigencia/{tipoPaquete}/{control}")
    public ResponseEntity<?> calculaFechaVigencia(@PathVariable Long tipoPaquete, @PathVariable Date control){
        Map<String, Object> response = new HashMap<>();
        LocalDate pFechaControl = control.toLocalDate();
        LocalDate pFechaRespuesta = pFechaControl;
        
        TipoArea tipoArea = tipoAreaService.findById(tipoPaquete);
        
        if(tipoPaquete == 24){//URBANO
            pFechaRespuesta = pFechaControl.plusDays(tipoArea.getDiasLimiteRecojo());
        }
        else if(tipoPaquete == 25){//RURAL
            pFechaRespuesta = pFechaControl.plusDays(tipoArea.getDiasLimiteRecojo());
        }
        else {
            response.put("mensaje", "Parametro no valido");
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.OK);
        }

        response.put("mensaje", "OK");
        response.put("fechaHasta", pFechaRespuesta.toString());

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
