package bo.gob.presidencia.appReloj.controllers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.presidencia.appReloj.entities.Marcados;
import bo.gob.presidencia.appReloj.services.IMarcadosService;

@RestController
@RequestMapping("/api")
public class MarcadosRestCtrl {
    
    @Autowired
    private IMarcadosService marcadosService;
    
    @GetMapping("/marcados")
    public List<Marcados> index(){
        return marcadosService.findByAll();
    }
    
    @GetMapping("marcados/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Marcados marcados = null;
        Map<String, Object> response = new HashMap<>();
        try {
            marcados = marcadosService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (marcados == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Marcados>(marcados, HttpStatus.OK);
    }
/*************************** */
    @GetMapping("/marcados/biometrico/{page}")
    public Page<Marcados> findByMarcadoresBiometricos(@PathVariable Integer page){
        return marcadosService.findByMarcadoresBiometricos(PageRequest.of(page, 25));
    }

    /*@GetMapping("/marcados/biometrico/{page}/{codigo}")
    public Page<Marcados> findByMarcadorBiometricoCodigo(@PathVariable Integer page, @PathVariable Integer codigo){
        return marcadosService.findByMarcadorBiometricoCodigo(codigo, PageRequest.of(page, 25));
    }*/
/*************************** */
    @GetMapping("/marcados/biometrico/{page}/{idmarcador}")
    public Page<Marcados> findByMarcadorBiometrico(@PathVariable Integer page, @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometrico(idmarcador, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/{page}/{codigo}/{idmarcador}")
    public Page<Marcados> findByMarcadorBiometricoIdmarcadorAndCodigo(@PathVariable Integer page, @PathVariable Integer codigo, @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndCodigo(idmarcador, codigo, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/{page}/{idmarcador}/{fechaInicio}/{fechaFin}")
    public Page<Marcados> findByMarcadorFecha(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin, 
        @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqual(idmarcador, fechaInicio, fechaFin, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/{page}/{idmarcador}/{fechaInicio}/{fechaFin}/{codigo}")
    public Page<Marcados> findByMarcadorFechaCodigo(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin, 
        @PathVariable Long idmarcador, @PathVariable Integer codigo){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(idmarcador, fechaInicio, fechaFin, codigo, PageRequest.of(page, 25));
    }
    
    @GetMapping("/marcados/biometrico/hora/{page}/{idmarcador}/{horaInicio}/{horaFin}")
    public Page<Marcados> findByMarcadorHora(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin, 
        @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqual(idmarcador, horaInicio, horaFin, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/hora/{page}/{idmarcador}/{horaInicio}/{horaFin}/{codigo}")
    public Page<Marcados> findByMarcadorHoraCodigo(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin, 
        @PathVariable Integer codigo, @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(idmarcador, horaInicio, horaFin, codigo,PageRequest.of(page, 25));
    } 

    @GetMapping("/marcados/biometrico/horafecha/{page}/{idmarcador}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}/{codigo}")
    public Page<Marcados> findByMarcadoFechaHoraCodigo(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin, 
        @PathVariable Integer codigo, @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
            idmarcador, fechaInicio, fechaFin, horaInicio, horaFin, codigo,PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/horafecha/{page}/{idmarcador}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}")
    public Page<Marcados> findByMarcadoFechaHora(@PathVariable Integer page, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin, 
        @PathVariable Long idmarcador){
        return marcadosService.findByMarcadorBiometricoIdmarcadorAndFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
            idmarcador, fechaInicio, fechaFin, horaInicio, horaFin,PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/todo/{page}/{codigo}")
    public Page<Marcados> findByCodigo(@PathVariable Integer page, @PathVariable Integer codigo){
        return marcadosService.findByCodigo(codigo,PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/todo/{page}/{fechaInicio}/{fechaFin}")
    public Page<Marcados> findByFecha(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin){
        return marcadosService.findByFechaGreaterThanEqualAndFechaLessThanEqual(fechaInicio, fechaFin, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/todo/{page}/{fechaInicio}/{fechaFin}/{codigo}")
    public Page<Marcados> findByFechaCodigo(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
    @PathVariable Integer codigo){
        return marcadosService.findByFechaGreaterThanEqualAndFechaLessThanEqualAndCodigo(fechaInicio, fechaFin, codigo, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/todo/{page}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}")
    public Page<Marcados> findByFechaHora(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin){
        return marcadosService.findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(fechaInicio, fechaFin, horaInicio, horaFin, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/todohora/{page}/{horaInicio}/{horaFin}")
    public Page<Marcados> findByHora(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin){
        return marcadosService.findByHoraGreaterThanEqualAndHoraLessThanEqual(horaInicio, horaFin, PageRequest.of(page, 25));
    }

    @GetMapping("/marcados/biometrico/todohora/{page}/{horaInicio}/{horaFin}/{codigo}")
    public Page<Marcados> findByHoraCodigo(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
    @PathVariable Integer codigo){
        return marcadosService.findByHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(horaInicio, horaFin, codigo, PageRequest.of(page, 25));
    }

    /************************************************* */
    @GetMapping("/marcados/biometrico/todohora/{page}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}")
    public Page<Marcados> findByMarcadoresFechaHora(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin){
        return marcadosService.findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqual(
            fechaInicio, fechaFin, horaInicio, horaFin, PageRequest.of(page, 25));
    }
    /************************************************* */

    @GetMapping("/marcados/biometrico/todohora/{page}/{fechaInicio}/{fechaFin}/{horaInicio}/{horaFin}/{codigo}")
    public Page<Marcados> findByFechaHoraCodigo(@PathVariable Integer page, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio, 
    @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaFin,
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
    @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaFin,
    @PathVariable Integer codigo){
        return marcadosService.findByFechaGreaterThanEqualAndFechaLessThanEqualAndHoraGreaterThanEqualAndHoraLessThanEqualAndCodigo(
            fechaInicio, fechaFin, horaInicio, horaFin, codigo, PageRequest.of(page, 25));
    }
}
