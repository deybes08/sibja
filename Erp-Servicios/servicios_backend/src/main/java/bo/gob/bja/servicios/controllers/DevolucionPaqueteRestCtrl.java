package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.response.EntregaPaqueteResponse;
import bo.gob.bja.servicios.response.ServicesResponse;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Reversión de Paquetes")
public class DevolucionPaqueteRestCtrl {

    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Operation(summary = "Este endpoint permite revertir la entrega de un paquete.")
    @PutMapping("/reversionPaquete/{idPaqueteHabilitado}")
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Petición Correcta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = EntregaPaqueteResponse.class))
                }
        ),
        @ApiResponse(
                responseCode = "401",
                description = "Petición no autorizada",
                content = {
                    @Content(mediaType = "application/json")
                }
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Petición incorrecta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ServicesResponse.class))
                }
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Error en el procesamiento del servidor",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ServicesResponse.class))
                }
        )
    })
    public ResponseEntity<?> reversionPaquete(@Parameter(description = "Campo entero único que identifica el ID del paquete entregado", example = "280") @PathVariable Long idPaqueteHabilitado) {

        ServicesResponse res = new ServicesResponse();
        
        //verificar que el paquete existe y esta entregado
        if(entregaPaqueteService.verificarPaquete(idPaqueteHabilitado).isEmpty()){            
            res.setCode("400");
            res.setMessage("El paquete con ID: " + idPaqueteHabilitado + " no existe o no fue entregado aún.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST); 
        }
        //verificar que el paquete no fue entregado en mas de 24 hrs
        if(!entregaPaqueteService.verificarTiempoEntregaPaquete(idPaqueteHabilitado).isEmpty()){            
            res.setCode("400");
            res.setMessage("El paquete con ID: " + idPaqueteHabilitado + " fue entregado hace 24 hrs. o más, no es posible revertirlo.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST); 
        }
        try {
            PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.findById(idPaqueteHabilitado);

            paqueteHabilitado.setEstado("PENDIENTE");
            paqueteHabilitadoService.save(paqueteHabilitado);

            EntregaPaquete entregaPaquete = entregaPaqueteService.findByIdPaqueteHabilitado(idPaqueteHabilitado);

            entregaPaquete.setEstadoRegistro(Boolean.FALSE);
            entregaPaqueteService.save(entregaPaquete);
            
            EntregaPaqueteResponse respuesta = new EntregaPaqueteResponse();
            respuesta.setCode("200");
            respuesta.setMessage("Petición Correcta");
            respuesta.setState("SUCCESS");
            
            EntregaPaqueteDTO entregaPaqueteDTO = new EntregaPaqueteDTO();
            
            entregaPaqueteDTO.setIdPaqueteHabilitado(idPaqueteHabilitado);
            entregaPaqueteDTO.setEntregadoBrigada(entregaPaquete.getEntregadoBrigada());
            entregaPaqueteDTO.setFechaEntrega(entregaPaquete.getFechaEntrega());
            entregaPaqueteDTO.setHoraEntrega(entregaPaquete.getHoraEntrega());
            entregaPaqueteDTO.setIdEntregaPaquete(entregaPaquete.getIdEntregaPaquete());
            entregaPaqueteDTO.setIdPuntoDistribucionSedem(entregaPaquete.getPuntoDistribucionSedem().getIdPuntoDistribucionSedem());
            entregaPaqueteDTO.setNroDistribucion(entregaPaquete.getNroDistribucion());
            
            respuesta.setEntregaPaquete(entregaPaqueteDTO);
            return new ResponseEntity<>(respuesta, HttpStatus.OK);
        } catch (DataAccessException e) {

            res.setCode("500");
            res.setMessage("Error en el procesamiento del servidor");
            res.setState("ERROR");
            return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
