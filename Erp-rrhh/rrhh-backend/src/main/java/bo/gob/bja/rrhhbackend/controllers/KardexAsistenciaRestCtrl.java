package bo.gob.presidencia.rrhhbackend.controllers;

import bo.gob.presidencia.rrhhbackend.entities.KardexAsistencia;
import bo.gob.presidencia.rrhhbackend.services.IKardexAsistenciaService;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class KardexAsistenciaRestCtrl {
    
    @Autowired
    private IKardexAsistenciaService kardexService;
    
    @GetMapping("/kardex/asistencia/{page}/{idpersona}")
    public Page<KardexAsistencia> findByEmpleadoId(@PathVariable Integer page, @PathVariable Long idpersona){
        return kardexService.findByEmpleadoId(idpersona, PageRequest.of(page, 10));
    }
  
    @GetMapping("/kardex/asistencia/{page}/{idpersona}/{fechaInicio}/{fechaFin}")
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqual(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin, 
        @PathVariable Long idpersona){
        return kardexService.findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqual
           (idpersona, fechaInicio, fechaFin, PageRequest.of(page, 10));
    }
    
    @GetMapping("/kardex/asistencia/{page}/{fechaInicio}/{fechaFin}")
    public Page<KardexAsistencia> findByFechaGreterThanEqualAndFechaLessThanEqual(
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
        @PathVariable Integer page){
        return kardexService.findByFechaGreaterThanEqualAndFechaLessThanEqual(fechaInicio, fechaFin, PageRequest.of(page, 10));
    }
    
    @GetMapping("/kardex/asistencia/page/{page}/{horaInicio}/{horaFin}")
    public Page<KardexAsistencia> findByHoraGreaterThanEqualAndHoraLessThanEqual(
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
        @PathVariable Integer page){
        return kardexService.findByHoraGreaterThanEqualAndHoraLessThanEqual(horaInicio, horaFin, PageRequest.of(page, 10));    
    }
    
    @GetMapping("/kardex/asistencia/page/{page}/{idpersona}/{horaInicio}/{horaFin}")
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndHoraGreaterThanEqualAndHoraLessThanEqual(
        @PathVariable Long idpersona,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
        @PathVariable Integer page){
        return kardexService.findByEmpleadoIdpersonaAndHoraGreaterThanEqualAndHoraLessThanEqual(idpersona, horaInicio, horaFin, PageRequest.of(page, 10));
    }
    
    @GetMapping("/kardex/asistencia/{page}/{idpersona}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}")
    public Page<KardexAsistencia> findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
        @PathVariable Long idpersona,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
        @PathVariable Integer page){
        return kardexService.findByEmpleadoIdpersonaAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
        (idpersona, fechaInicio, fechaFin, horaInicio, horaFin, PageRequest.of(page, 10));
    }
    
    @GetMapping("/kardex/asistencia/codigo/{page}/{codigo}")
    public Page<KardexAsistencia> findByEmpleadoCodigo(@PathVariable Integer page, @PathVariable Integer codigo){
        return kardexService.findByEmpleadoCodigo(codigo, PageRequest.of(page, 10));
    }
    
    @GetMapping("/kardex/asistencia/codigo/{page}/{codigo}/fecha/{fechaInicio}/{fechaFin}")
    public Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqual(
        @PathVariable Integer codigo,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
        @PathVariable Integer page){
        return kardexService.findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqual(codigo, fechaInicio, fechaFin, PageRequest.of(page, 10));
    }
    
    @GetMapping("/kardex/asistencia/codigo/{page}/{codigo}/hora/{horaInicio}/{horaFin}")
    public Page<KardexAsistencia> findByEmpleadoCodigoAndHoraGreaterThanEqualAndHoraLessThanEqual(
        @PathVariable Integer codigo,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
        @PathVariable Integer page){
        return kardexService.findByEmpleadoCodigoAndHoraGreaterThanEqualAndHoraLessThanEqual(codigo, horaInicio, horaFin, PageRequest.of(page, 10));
    }            
    
    @GetMapping("/kardex/asistencia/codigo/{page}/{codigo}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}")
    public Page<KardexAsistencia> findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
        @PathVariable Integer codigo,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
        @PathVariable Integer page){
        return kardexService.findByEmpleadoCodigoAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual
        (codigo, fechaInicio, fechaFin, horaInicio, horaFin, PageRequest.of(page, 10));
    }
    
}
