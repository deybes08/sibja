package bo.gob.bja.servicios.controllers;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.servicios.response.ActividadBeneficiariaResponse;
import bo.gob.bja.servicios.response.ServicesResponse;
import bo.gob.bja.servicios.services.IActividadService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Detalle Brigadas")
public class ActividadBeneficiariaRestCtrl {

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;
    
    @Autowired
    private IActividadService actividadService;

    @Operation(summary = "Este endpoint devuelve el detalle en un listado JSON de beneficiarias habilitadas para una brigada.")
    @GetMapping("/actividadBeneficiaria/{idBrigada}")
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Petición Correcta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ActividadBeneficiariaResponse.class))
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
    public ResponseEntity<?> actividadBeneficiaria(
            @Parameter(description = "Campo entero único que identifica el ID de la brigada", example = "1") @PathVariable Long idBrigada) throws ParseException {

        try {
            //verificar si la actividad existe y esta en estado 'FINALIZADO'
            if(actividadService.findByIdActividad(idBrigada)==null){
                ServicesResponse res = new ServicesResponse();
                res.setCode("400");
                res.setMessage("El ID Brigada: "+idBrigada+" no existe o no está activo");
                res.setState("ERROR");
                return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
            }
            
            ActividadBeneficiariaResponse res = new ActividadBeneficiariaResponse();
            res.setCode("200");
            res.setMessage("Petición Correcta");
            res.setState("SUCCESS");
            res.setActividadBeneficiara(paqueteHabilitadoService.paqueteHabilitadoBrigada(idBrigada));

            return new ResponseEntity<>(res, HttpStatus.OK);
        } catch (Exception e) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("500");
            res.setMessage("Error en el procesamiento del servidor");
            res.setState("ERROR");
            return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

}
