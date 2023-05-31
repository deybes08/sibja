package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class EntregaPaqueteRestCtrl {

    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;

    @PostMapping("/entregaPaquete")
    public ResponseEntity<?> create(@RequestBody EntregaPaqueteDTO entregaPaquete) {
                
        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();
        Map<String, Object> response = new HashMap<>();

        //todos los campos fueron enviados ?
        
        //la fecha tiene formato correcto
        try {
            Date.valueOf(entregaPaquete.getFechaEntrega());
        } catch (Exception e) {
            response.put("mensaje", "La fecha es obligatoria y debe tener el formato yyyy-MM-dd, ej: 1990-01-01");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        //la hora tiene formato correcto
        try {            
            LocalTime.of(entregaPaquete.getHoraEntrega().getHour(), entregaPaquete.getHoraEntrega().getMinute());           
        } catch (Exception e) {
            response.put("mensaje", "La hora es obligatoria y debe tener el formato HH:mm, ej: 21:30");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        //el nro de paquete ya fue entregado?
        if (verificarPaqueteEntregado(entregaPaquete.getIdPaqueteHabilitado())) {
            response.put("mensaje", "El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " ya fue entregado.");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        //existe el punto distribucion?
        if (puntoDistribucionSedemService.findById(entregaPaquete.getIdPuntoDistribucionSedem())==null) {
            response.put("mensaje", "El punto de distribución SEDEM con ID: "+entregaPaquete.getIdPuntoDistribucionSedem()+" no existe.");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        try {
            PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.findById(entregaPaquete.getIdPaqueteHabilitado());
            PuntoDistribucionSedem puntoDistribucionSedem = puntoDistribucionSedemService.findById(entregaPaquete.getIdPuntoDistribucionSedem());

            entregaPaqueteCast.setFechaEntrega(entregaPaquete.getFechaEntrega());
            entregaPaqueteCast.setHoraEntrega(entregaPaquete.getHoraEntrega());
            entregaPaqueteCast.setNroDistribucion(entregaPaquete.getNroDistribucion());
            entregaPaqueteCast.setEntregadoBrigada(entregaPaquete.getEntregadoBrigada());
            entregaPaqueteCast.setPaqueteHabilitado(paqueteHabilitado);
            entregaPaqueteCast.setPuntoDistribucionSedem(puntoDistribucionSedem);

            entregaPaqueteNew = entregaPaqueteService.save(entregaPaqueteCast);

            paqueteHabilitado.setEstado("ENTREGADO");
            paqueteHabilitadoService.save(paqueteHabilitado);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error, el proceso no pudo completarse");
            response.put("codigo", 0);
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Proceso completado");
        response.put("codigo", 1);
        response.put("entregaPaquete", entregaPaqueteNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    public Boolean verificarPaqueteEntregado(Long id) {
        PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.verificarPaqueteEntregado(id);
        if (paqueteHabilitado != null) {
            return true;
        }
        return false;
    }
}
