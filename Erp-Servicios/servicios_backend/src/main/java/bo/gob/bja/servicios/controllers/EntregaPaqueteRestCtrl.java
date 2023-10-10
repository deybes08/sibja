package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.sql.Date;
import java.time.LocalTime;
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
@Tag(name = "Entrega de Paquetes")
public class EntregaPaqueteRestCtrl {

    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;
    
    @Operation(summary = "Este endpoint permite registrar la entrega de un paquete.")
    @PostMapping("/entregaPaquete")
    public ResponseEntity<?> create(@RequestBody EntregaPaqueteDTO entregaPaquete) {

        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();
        Map<String, Object> response = new HashMap<>();

        //todos los campos fueron enviados ?
        if (entregaPaquete.getIdPuntoDistribucionSedem() == null || entregaPaquete.getIdPuntoDistribucionSedem().equals("")) {
            response.put("mensaje", "El campo idPuntoDistribucionSedem es requerido");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (entregaPaquete.getIdPaqueteHabilitado() == null || entregaPaquete.getIdPaqueteHabilitado().equals("")) {
            response.put("mensaje", "El campo idPaqueteHabilitado es requerido");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (entregaPaquete.getNroDistribucion() == null || entregaPaquete.getNroDistribucion().equals("")) {
            response.put("mensaje", "El campo nroDistribucion es requerido");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (entregaPaquete.getEntregadoBrigada() == null || entregaPaquete.getEntregadoBrigada().equals("")) {
            response.put("mensaje", "El campo entregadoBrigada es requerido");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        //valida tipo de campo
        if (!(entregaPaquete.getEntregadoBrigada() instanceof Boolean)) {
            response.put("mensaje", "El campo entregadoBrigada debe ser de tipo Boolean");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (!(entregaPaquete.getNroDistribucion() instanceof Long)) {
            response.put("mensaje", "El campo nroDistribucion debe ser de tipo Integer");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        //la fecha tiene formato correcto
        try {
            Date.valueOf(entregaPaquete.getFechaEntrega());
        } catch (Exception e) {
            response.put("mensaje", "La fecha es requerida y debe tener el formato yyyy-MM-dd, ej: 1990-01-01");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        //la hora tiene formato correcto
        try {
            LocalTime.of(entregaPaquete.getHoraEntrega().getHour(), entregaPaquete.getHoraEntrega().getMinute());
        } catch (Exception e) {
            response.put("mensaje", "La hora es requerida y debe tener el formato HH:mm, ej: 21:30");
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
        if (puntoDistribucionSedemService.findById(entregaPaquete.getIdPuntoDistribucionSedem()) == null) {
            response.put("mensaje", "El punto de distribución SEDEM con ID: " + entregaPaquete.getIdPuntoDistribucionSedem() + " no existe.");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        //existe id paquete a entregar?
        if (paqueteHabilitadoService.findById(entregaPaquete.getIdPaqueteHabilitado()) == null) {
            response.put("mensaje", "El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " no existe.");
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
