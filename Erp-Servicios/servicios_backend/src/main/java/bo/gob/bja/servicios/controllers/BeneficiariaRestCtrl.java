package bo.gob.bja.servicios.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.servicios.entitiesDtos.DataBeneficiariaDTO;
import bo.gob.bja.servicios.response.DataBeneficiariaResponse;
import bo.gob.bja.servicios.response.ServicesResponse;
import bo.gob.bja.servicios.services.IPersonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Dato beneficiaria")
public class BeneficiariaRestCtrl {
    
    @Autowired
    private IPersonaService personaService;

    @Operation(summary = "Este endpoint devuelve un dato JSON de datos complementarios de la  beneficiaria.")
    @GetMapping("/beneficiaria/{nroDocumento}")
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Petición Correcta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = DataBeneficiariaResponse.class))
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
    public ResponseEntity<?> listarPaquetesHabilitados(
            @Parameter(description = "Campo texto que identifica al nro. de documento de la beneficiaria", example = "6358113") @PathVariable String nroDocumento) { 

        if (nroDocumento == null || "".equals(nroDocumento)) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("El nro de documento es requerido.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        try {
            DataBeneficiariaResponse res = new DataBeneficiariaResponse();

            DataBeneficiariaDTO dataBeneficiariaDTO = personaService.findDataBeneficiaria(nroDocumento);

            res.setCode("200");
            res.setMessage("Petición Correcta");
            res.setState("SUCCESS");
            res.setDataBeneficiaria(dataBeneficiariaDTO);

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
