package bo.gob.bja.servicios.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.servicios.response.ActividadBeneficiariaResponse;
import bo.gob.bja.servicios.response.ServicesResponse;
import bo.gob.bja.servicios.services.IActividadBeneficiariaService;
import bo.gob.bja.servicios.services.IMunicipioService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Hidden
@RestController
@RequestMapping("/api/v1")
@Tag(name = "Brigadas")
public class ActividadBeneficiariaRestCtrl {

    @Autowired
    private IActividadBeneficiariaService actividadBeneficiariaService;

    @Autowired
    private IMunicipioService municipioService;

    @Operation(summary = "Este endpoint devuelve un listado JSON de beneficiarias habilitadas para una brigada.")
    @GetMapping("/actividadBeneficiaria/{codigoMunicipio}/{fechaBrigada}")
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
            @Parameter(description = "Campo texto único que identifica el código de municipio", example = "20101") @PathVariable String codigoMunicipio,
            @Parameter(description = "Campo texto que identifica la fecha de una brigada con formato yyyy-MM-dd", example = "2023-10-05") @PathVariable String fechaBrigada) throws ParseException {

        Date fecha = null;
        try {
            java.sql.Date.valueOf(fechaBrigada);
            fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaBrigada);
        } catch (Exception e) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("La fecha es requerida y debe tener el formato yyyy-MM-dd, ej: 2023-10-05");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        if (municipioService.findByCodigo(codigoMunicipio) == null) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("El municipio con código: " + codigoMunicipio + " no existe.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        try {
            ActividadBeneficiariaResponse res = new ActividadBeneficiariaResponse();
            res.setCode("200");
            res.setMessage("Petición Correcta");
            res.setState("SUCCESS");
            res.setActividadBeneficiara(actividadBeneficiariaService.beneficiariasHabilitadasActividades(codigoMunicipio, fecha));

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
