package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.response.EntregaPaqueteResponse;
import bo.gob.bja.servicios.response.ServicesResponse;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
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
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Petición Correcta", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = EntregaPaqueteResponse.class))
            }),
            @ApiResponse(responseCode = "401", description = "Petición no autorizada", content = {
                    @Content(mediaType = "application/json")
            }),
            @ApiResponse(responseCode = "400", description = "Petición incorrecta", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ServicesResponse.class))
            }),
            @ApiResponse(responseCode = "500", description = "Error en el procesamiento del servidor", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = ServicesResponse.class))
            })
    })
    public ResponseEntity<?> entregaPaquete(@RequestBody EntregaPaqueteDTO entregaPaquete) {

        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();
        ServicesResponse res = new ServicesResponse();

        // todos los campos fueron enviados ?
        if (entregaPaquete.getIdPuntoDistribucionSedem() == null
                || entregaPaquete.getIdPuntoDistribucionSedem().equals("")) {
            res.setCode("400");
            res.setMessage("El campo idPuntoDistribucionSedem es requerido");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (entregaPaquete.getIdPaqueteHabilitado() == null || entregaPaquete.getIdPaqueteHabilitado().equals("")) {
            res.setCode("400");
            res.setMessage("El campo idPaqueteHabilitado es requerido");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (entregaPaquete.getNroDistribucion() == null || entregaPaquete.getNroDistribucion().equals("")) {
            res.setCode("400");
            res.setMessage("El campo nroDistribucion es requerido");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (entregaPaquete.getEntregadoBrigada() == null || entregaPaquete.getEntregadoBrigada().equals("")) {
            res.setCode("400");
            res.setMessage("El campo entregadoBrigada es requerido");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        // valida tipo de campo
        if (!(entregaPaquete.getEntregadoBrigada() instanceof Boolean)) {
            res.setCode("400");
            res.setMessage("El campo entregadoBrigada debe ser de tipo Boolean");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (!(entregaPaquete.getNroDistribucion() instanceof Long)) {
            res.setCode("400");
            res.setMessage("El campo nroDistribucion debe ser de tipo Integer");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        // la fecha tiene formato correcto
        try {
            Date.valueOf(entregaPaquete.getFechaEntrega());
        } catch (Exception e) {
            res.setCode("400");
            res.setMessage("La fecha es requerida y debe tener el formato yyyy-MM-dd, ej: 1990-01-01");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        // la hora tiene formato correcto
        try {
            LocalTime.of(entregaPaquete.getHoraEntrega().getHour(), entregaPaquete.getHoraEntrega().getMinute());
        } catch (Exception e) {
            res.setCode("400");
            res.setMessage("La hora es requerida y debe tener el formato HH:mm, ej: 21:30");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        // el nro de paquete ya fue entregado?
        if (verificarPaqueteEntregado(entregaPaquete.getIdPaqueteHabilitado())) {
            res.setCode("400");
            res.setMessage("El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " ya fue entregado.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        // existe el punto distribucion?
        if (puntoDistribucionSedemService.findById(entregaPaquete.getIdPuntoDistribucionSedem()) == null) {
            res.setCode("400");
            res.setMessage("El punto de distribución SEDEM con ID: " + entregaPaquete.getIdPuntoDistribucionSedem()
                    + " no existe.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        // existe id paquete a entregar?
        if (paqueteHabilitadoService.findById(entregaPaquete.getIdPaqueteHabilitado()) == null) {
            res.setCode("400");
            res.setMessage("El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " no existe.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        // verificar si es entregado en brigada debe estar en una brigada o feria
        if (entregaPaquete.getEntregadoBrigada()
                && (paqueteHabilitadoService.verificarBrigada(entregaPaquete.getIdPaqueteHabilitado())).isEmpty()) {
            res.setCode("400");
            res.setMessage(
                    "El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " no es parte de una brigada");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        //Verificar si existe una brigada llevandose en la fecha de la que se quiere realizar la entrega del paquete
        if (entregaPaquete.getEntregadoBrigada()
                && (paqueteHabilitadoService.verificarBrigadaActualParaEntrega(entregaPaquete.getFechaEntrega(), entregaPaquete.getIdPaqueteHabilitado()))
                        .isEmpty()) {
            LocalDate fechaActual = LocalDate.now();

            res.setCode("400");
            res.setMessage("No existe una brigada que se este llevando en fecha: " + entregaPaquete.getFechaEntrega()
                    + ", por lo cual no es posible hacer la entrega del paquete con ID: "
                    + entregaPaquete.getIdPaqueteHabilitado());
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        try {
            PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService
                    .findById(entregaPaquete.getIdPaqueteHabilitado());
            PuntoDistribucionSedem puntoDistribucionSedem = puntoDistribucionSedemService
                    .findById(entregaPaquete.getIdPuntoDistribucionSedem());

            entregaPaqueteCast.setFechaEntrega(entregaPaquete.getFechaEntrega());
            entregaPaqueteCast.setHoraEntrega(entregaPaquete.getHoraEntrega());
            entregaPaqueteCast.setNroDistribucion(entregaPaquete.getNroDistribucion());
            entregaPaqueteCast.setEntregadoBrigada(entregaPaquete.getEntregadoBrigada());
            entregaPaqueteCast.setPaqueteHabilitado(paqueteHabilitado);
            entregaPaqueteCast.setPuntoDistribucionSedem(puntoDistribucionSedem);

            entregaPaqueteNew = entregaPaqueteService.save(entregaPaqueteCast);

            paqueteHabilitado.setEstado("ENTREGADO");
            paqueteHabilitadoService.save(paqueteHabilitado);

            EntregaPaqueteResponse respuesta = new EntregaPaqueteResponse();
            respuesta.setCode("200");
            respuesta.setMessage("Petición Correcta");
            respuesta.setState("SUCCESS");
            respuesta.setEntregaPaquete(entregaPaquete);
            return new ResponseEntity<>(respuesta, HttpStatus.OK);
        } catch (DataAccessException e) {

            res.setCode("500");
            res.setMessage("Error en el procesamiento del servidor");
            res.setState("ERROR");
            return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public Boolean verificarPaqueteEntregado(Long id) {
        PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.verificarPaqueteEntregado(id);
        if (paqueteHabilitado != null) {
            return true;
        }
        return false;
    }
}
