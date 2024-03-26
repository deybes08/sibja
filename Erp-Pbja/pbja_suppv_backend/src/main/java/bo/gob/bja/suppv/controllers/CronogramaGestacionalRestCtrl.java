package bo.gob.bja.suppv.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.EdadGestacional;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.services.ICronogramaGestacionalService;
import bo.gob.bja.suppv.services.IEdadGestacionalService;
import bo.gob.bja.suppv.services.ISubsidioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class CronogramaGestacionalRestCtrl {

    @Autowired
    private IEdadGestacionalService edadGestacionalService;
    
    @Autowired
    private ICronogramaGestacionalService cronogramaGestacionalService;
    
    @Autowired
    private ISubsidioService subsidioService;

    @GetMapping("/cronogramaGestacional/{fechaControl}/{fechaUltimaMenstruacion}")
    public ResponseEntity<?> showCronograma(@PathVariable String fechaControl,
                                            @PathVariable String fechaUltimaMenstruacion) {
                        
        //spliter
        String[] fc = fechaControl.split("-");
        String anioFc = fc[0]; // anio
        String mesFc = fc[1]; // mes
        String diaFc = fc[2]; // dia
        
        String[] fm = fechaUltimaMenstruacion.split("-");
        String anioFum = fm[0]; // anio
        String mesFum = fm[1]; // mes
        String diaFum = fm[2]; // dia
        
        fechaControl = diaFc+"-"+mesFc+"-"+anioFc;
        
        fechaUltimaMenstruacion =  diaFum+"-"+mesFum+"-"+anioFum;
        //

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate fecha5toMes = null;
        LocalDate fechaDesde = null;
        LocalDate fechaHasta = null;
        Boolean superaRangoPermitido = true;
        LocalDate fechaSistema = LocalDate.now();
        
        LocalDate fechaControlMedico = LocalDate.parse(fechaControl, formatter);
        LocalDate fum = LocalDate.parse(fechaUltimaMenstruacion, formatter);

        List<EdadGestacional> edadesGestacional = null;

        CronogramaGestacional cronogramaGestacional = new CronogramaGestacional();
        List<CronogramaGestacional> cronogramasGestacional = new ArrayList<>();

        Map<String, Object> response = new HashMap<>();

        try {
            edadesGestacional = edadGestacionalService.findEdadGestacionalMayorCuartoMes(); 

            fecha5toMes = fum.plusWeeks(edadesGestacional.get(0).getSemanaInicial()).minusDays(1);

            if(fechaControlMedico.compareTo(fechaSistema) > 0) {
                response.put("codigo", 0);
                response.put("status", 200);
                response.put("mensaje", "La fecha no es valida, la fecha de control es superior a la fecha actual");
            } else {
                if(fechaControlMedico.isAfter(fecha5toMes) || fechaControlMedico.isEqual(fecha5toMes)) {
    
                    for (EdadGestacional edadGestacional : edadesGestacional) {
                        if(edadGestacional.getDescripcion().equals("8°")){
                            fechaDesde = fum.plusWeeks(edadGestacional.getSemanaInicial()).minusDays(1);
                            fechaDesde = fechaDesde.plusDays(edadGestacional.getDiasInicial());
                            fechaHasta = fum.plusWeeks(44);
                            cronogramaGestacional.setMesGestacion(edadGestacional.getDescripcion() + " mes gestación o más");
                        } else {
                            fechaHasta = fum.plusWeeks(edadGestacional.getSemanaFinal()).minusDays(1);
                            fechaHasta = fechaHasta.plusDays(edadGestacional.getDiasFinal());
                            fechaDesde = fum.plusWeeks(edadGestacional.getSemanaInicial()).minusDays(1);
                            cronogramaGestacional.setMesGestacion(edadGestacional.getDescripcion() + " mes gestación");
                        }
    
                        if(edadGestacional.getDescripcion().equals("5°")) {
                            cronogramaGestacional.setNroPaquete(1);
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) {
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("6°")) {
                            cronogramaGestacional.setNroPaquete(2);
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) { 
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("7°")) {
                            cronogramaGestacional.setNroPaquete(3);
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) {
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("8°")) {
                            cronogramaGestacional.setNroPaquete(4);
    
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) {
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("9°") == false) {
                            cronogramaGestacional.setDesde(fechaDesde);
                            cronogramaGestacional.setHasta(fechaHasta);
                            cronogramasGestacional.add(cronogramaGestacional);
                            cronogramaGestacional = new CronogramaGestacional();
                        }
                    }
    
                    if(superaRangoPermitido == true) {
                        response.put("codigo", 0);
                        response.put("status", 200);
                        response.put("mensaje", "La fecha de control supera el rango permito para la edad gestacional, verifique la fecha de control por favor.");
                    } else {
                        response.put("codigo", 1);
                        response.put("status", 200);
                        response.put("tipoEdadGestacional", edadesGestacional.get(0).getTipoEdadGestacional().getIdTipoEdadGestacional() );
                        response.put("cronogramaGestacional", cronogramasGestacional);
                        response.put("mensaje", "Se generó el cronograma correctamente");
                    }
                } else {
                    response.put("codigo", 0);
                    response.put("status", 200);
                    response.put("mensaje", "La edad gestacional no se encuentra en su 5° mes de gestación");
                }
            }

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @PostMapping("/cronogramaGestacional/{id}")
    public ResponseEntity<?> create(@RequestBody CronogramaGestacional cronogramaGestacional, @PathVariable Long id) {
        
        Subsidio subsidio = subsidioService.findById(id);
        CronogramaGestacional cronogramaGestacionalNew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            cronogramaGestacional.setSubsidio(subsidio);
            cronogramaGestacionalNew = cronogramaGestacionalService.save(cronogramaGestacional);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("cronogramaGestacional", cronogramaGestacionalNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/cronogramaGestacional/findRangoPaquete/{id}")
    public List<CronogramaGestacional> findRangoPaquete(@PathVariable Long id) {
        return cronogramaGestacionalService.findRangoPaquete(id);
    }

    @GetMapping("/cronogramaGestacional/paquete/{subsidio}/{nroPaquete}")
    public CronogramaGestacional findCronogramaBySusidio(@PathVariable Subsidio subsidio, @PathVariable Integer nroPaquete) {
        return cronogramaGestacionalService.findBySubsidioAndNroPaquete(subsidio, nroPaquete);
    }
    
    
    @GetMapping("/cronogramaGestacional/Tipo/{fechaControl}/{fechaUltimaMenstruacion}/{tipo}")
    public ResponseEntity<?> showCronograma(@PathVariable String fechaControl, @PathVariable String fechaUltimaMenstruacion, @PathVariable String tipo) {
    	
    	  //spliter
        String[] fc = fechaControl.split("-");
        String anioFc = fc[0]; // anio
        String mesFc = fc[1]; // mes
        String diaFc = fc[2]; // dia
        
        String[] fm = fechaUltimaMenstruacion.split("-");
        String anioFum = fm[0]; // anio
        String mesFum = fm[1]; // mes
        String diaFum = fm[2]; // dia
        
        fechaControl = diaFc+"-"+mesFc+"-"+anioFc;
        
        fechaUltimaMenstruacion =  diaFum+"-"+mesFum+"-"+anioFum;
        //

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate fecha5toMes = null;
        LocalDate fechaDesde = null;
        LocalDate fechaHasta = null;
        Boolean superaRangoPermitido = true;
        LocalDate fechaSistema = LocalDate.now();
        
        LocalDate fechaControlMedico = LocalDate.parse(fechaControl, formatter);
        LocalDate fum = LocalDate.parse(fechaUltimaMenstruacion, formatter);

        List<EdadGestacional> edadesGestacional = null;

        CronogramaGestacional cronogramaGestacional = new CronogramaGestacional();
        List<CronogramaGestacional> cronogramasGestacional = new ArrayList<>();

        Map<String, Object> response = new HashMap<>();

        try {
            edadesGestacional = edadGestacionalService.findEdadGestacionalMayorCuartoMesxTipo(tipo);

            fecha5toMes = fum.plusWeeks(edadesGestacional.get(0).getSemanaInicial()).minusDays(1);

            if(fechaControlMedico.compareTo(fechaSistema) > 0) {
                response.put("codigo", 0);
                response.put("status", 200);
                response.put("mensaje", "La fecha no es valida, la fecha de control es superior a la fecha actual");
            } else {
                if(fechaControlMedico.isAfter(fecha5toMes) || fechaControlMedico.isEqual(fecha5toMes)) {
    
                    for (EdadGestacional edadGestacional : edadesGestacional) {
                        if(edadGestacional.getDescripcion().equals("8°")){
                            fechaDesde = fum.plusWeeks(edadGestacional.getSemanaInicial()).minusDays(1);
                            fechaDesde = fechaDesde.plusDays(edadGestacional.getDiasInicial());
                            fechaHasta = fum.plusWeeks(44);
                            cronogramaGestacional.setMesGestacion(edadGestacional.getDescripcion() + " mes gestación o más");
                        } else {
                            fechaHasta = fum.plusWeeks(edadGestacional.getSemanaFinal()).minusDays(1);
                            fechaHasta = fechaHasta.plusDays(edadGestacional.getDiasFinal());
                            fechaDesde = fum.plusWeeks(edadGestacional.getSemanaInicial()).minusDays(1);
                            cronogramaGestacional.setMesGestacion(edadGestacional.getDescripcion() + " mes gestación");
                        }
    
                        if(edadGestacional.getDescripcion().equals("5°")) {
                            cronogramaGestacional.setNroPaquete(1);
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) {
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("6°")) {
                            cronogramaGestacional.setNroPaquete(2);
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) { 
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("7°")) {
                            cronogramaGestacional.setNroPaquete(3);
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) {
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("8°")) {
                            cronogramaGestacional.setNroPaquete(4);
    
                            if (
                                (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                                (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                                
                                ) {
                                    cronogramaGestacional.setFechaControl(fechaControlMedico);
                                    superaRangoPermitido = false;
                            }
                        }
    
                        if(edadGestacional.getDescripcion().equals("9°") == false) {
                            cronogramaGestacional.setDesde(fechaDesde);
                            cronogramaGestacional.setHasta(fechaHasta);
                            cronogramasGestacional.add(cronogramaGestacional);
                            cronogramaGestacional = new CronogramaGestacional();
                        }
                    }
    
                    if(superaRangoPermitido == true) {
                        response.put("codigo", 0);
                        response.put("status", 200);
                        response.put("mensaje", "La fecha de control supera el rango permito para la edad gestacional, verifique la fecha de control por favor.");
                    } else {
                        response.put("codigo", 1);
                        response.put("status", 200);
                        response.put("tipoEdadGestacional", edadesGestacional.get(0).getTipoEdadGestacional().getIdTipoEdadGestacional() );
                        response.put("cronogramaGestacional", cronogramasGestacional);
                        response.put("mensaje", "Se generó el cronograma correctamente");
                    }
                } else {
                    response.put("codigo", 0);
                    response.put("status", 200);
                    response.put("mensaje", "La edad gestacional no se encuentra en su 5° mes de gestación");
                }
            }

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }  
    
    @GetMapping("/cronogramaGestacional/calculadora/{fechaControl}/{fechaUltimaMenstruacion}")   /// aqui 
    public ResponseEntity<?> showCronogramaCalculadora(@PathVariable String fechaControl,
                                            @PathVariable String fechaUltimaMenstruacion) {
                        
        //spliter
        String[] fc = fechaControl.split("-");
        String anioFc = fc[0]; // anio
        String mesFc = fc[1]; // mes
        String diaFc = fc[2]; // dia
        
        String[] fm = fechaUltimaMenstruacion.split("-");
        String anioFum = fm[0]; // anio
        String mesFum = fm[1]; // mes
        String diaFum = fm[2]; // dia
        
        fechaControl = diaFc+"-"+mesFc+"-"+anioFc;
        
        fechaUltimaMenstruacion =  diaFum+"-"+mesFum+"-"+anioFum;
        //

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate fecha5toMes = null;
        LocalDate fechaDesde = null;
        LocalDate fechaHasta = null;
        Boolean superaRangoPermitido = true;
        
        LocalDate fechaControlMedico = LocalDate.parse(fechaControl, formatter);
        LocalDate fum = LocalDate.parse(fechaUltimaMenstruacion, formatter);

        List<EdadGestacional> edadesGestacional = null;

        CronogramaGestacional cronogramaGestacional = new CronogramaGestacional();
        List<CronogramaGestacional> cronogramasGestacional = new ArrayList<>();

        Map<String, Object> response = new HashMap<>();

        try {
            edadesGestacional = edadGestacionalService.findEdadGestacionalMayorCuartoMes(); 

            fecha5toMes = fum.plusWeeks(edadesGestacional.get(0).getSemanaInicial()).minusDays(1);

            if(fechaControlMedico.isAfter(fecha5toMes) || fechaControlMedico.isEqual(fecha5toMes)) {

                for (EdadGestacional edadGestacional : edadesGestacional) {
                    if(edadGestacional.getDescripcion().equals("8°")){
                        fechaDesde = fum.plusWeeks(edadGestacional.getSemanaInicial()).minusDays(1);
                        fechaDesde = fechaDesde.plusDays(edadGestacional.getDiasInicial());
                        fechaHasta = fum.plusWeeks(44);
                        cronogramaGestacional.setMesGestacion(edadGestacional.getDescripcion() + " mes gestación o más");
                    } else {
                        fechaHasta = fum.plusWeeks(edadGestacional.getSemanaFinal()).minusDays(1);
                        fechaHasta = fechaHasta.plusDays(edadGestacional.getDiasFinal());
                        fechaDesde = fum.plusWeeks(edadGestacional.getSemanaInicial()).minusDays(1);
                        cronogramaGestacional.setMesGestacion(edadGestacional.getDescripcion() + " mes gestación");
                    }

                    if(edadGestacional.getDescripcion().equals("5°")) {
                        cronogramaGestacional.setNroPaquete(1);
                        if (
                            (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                            (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                            
                            ) {
                                cronogramaGestacional.setFechaControl(fechaControlMedico);
                                superaRangoPermitido = false;
                        }
                    }

                    if(edadGestacional.getDescripcion().equals("6°")) {
                        cronogramaGestacional.setNroPaquete(2);
                        if (
                            (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                            (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                            
                            ) { 
                                cronogramaGestacional.setFechaControl(fechaControlMedico);
                                superaRangoPermitido = false;
                        }
                    }

                    if(edadGestacional.getDescripcion().equals("7°")) {
                        cronogramaGestacional.setNroPaquete(3);
                        if (
                            (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                            (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                            
                            ) {
                                cronogramaGestacional.setFechaControl(fechaControlMedico);
                                superaRangoPermitido = false;
                        }
                    }

                    if(edadGestacional.getDescripcion().equals("8°")) {
                        cronogramaGestacional.setNroPaquete(4);

                        if (
                            (fechaControlMedico.compareTo(fechaDesde) > 0 || fechaControlMedico.compareTo(fechaDesde) == 0) &&
                            (fechaControlMedico.compareTo(fechaHasta) < 0 || fechaControlMedico.compareTo(fechaHasta) == 0)  
                            
                            ) {
                                cronogramaGestacional.setFechaControl(fechaControlMedico);
                                superaRangoPermitido = false;
                        }
                    }

                    if(edadGestacional.getDescripcion().equals("9°") == false) {
                        cronogramaGestacional.setDesde(fechaDesde);
                        cronogramaGestacional.setHasta(fechaHasta);
                        cronogramasGestacional.add(cronogramaGestacional);
                        cronogramaGestacional = new CronogramaGestacional();
                    }
                }

                if(superaRangoPermitido == true) {
                    response.put("codigo", 0);
                    response.put("status", 200);
                    response.put("mensaje", "La fecha de control supera el rango permito para la edad gestacional, verifique la fecha de control por favor.");
                } else {
                    response.put("codigo", 1);
                    response.put("status", 200);
                    response.put("tipoEdadGestacional", edadesGestacional.get(0).getTipoEdadGestacional().getIdTipoEdadGestacional() );
                    response.put("cronogramaGestacional", cronogramasGestacional);
                    response.put("mensaje", "Se generó el cronograma correctamente");
                }
            } else {
                response.put("codigo", 0);
                response.put("status", 200);
                response.put("mensaje", "La edad gestacional no se encuentra en su 5° mes de gestación");
            }

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
