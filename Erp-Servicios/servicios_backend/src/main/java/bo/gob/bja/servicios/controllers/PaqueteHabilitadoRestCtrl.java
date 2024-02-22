package bo.gob.bja.servicios.controllers;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.servicios.entitiesDtos.PaqueteHabilitadosDTO;
import bo.gob.bja.servicios.response.ServicesResponse;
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
@Tag(name = "Paquetes Habilitados Todos")
public class PaqueteHabilitadoRestCtrl {

    @Autowired
    private IPaqueteHabilitadoService paquetehabilitadoService;

    @Operation(summary = "Este endpoint devuelve un listado JSON de paquetes habilitados por beneficiaria.")
    @GetMapping("/paqueteHabilitado/todos/{nroDocumento}/{fechaNacimiento}")
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Petición Correcta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PaqueteHabilitadosDTO.class))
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
    public ResponseEntity<?> listarPaquetesHabilitadosTodos(
            @Parameter(description = "Campo texto que identifica al nro. de documento de la beneficiaria", example = "6358113") @PathVariable String nroDocumento,
            @Parameter(description = "Campo texto que identifica la fecha de nacimiento de la beneficiaria con formato yyyy-MM-dd", example = "1984-05-30") @PathVariable String fechaNacimiento) {

        try {
            java.sql.Date.valueOf(fechaNacimiento);
        } catch (Exception e) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("La fecha de nacimiento es requerida y debe tener el formato yyyy-MM-dd, ej: 1984-05-30");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (nroDocumento == null || "".equals(nroDocumento)) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("El nro de documento es requerido.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        String[] fn = fechaNacimiento.split("-");
        String anioFn = fn[2]; // anio
        String mesFn = fn[1]; // mes
        String diaFn = fn[0]; // dia

        fechaNacimiento = diaFn + "-" + mesFn + "-" + anioFn;

        LocalDate fechaNacimientoBeneficiaria = LocalDate.parse(fechaNacimiento);

        try {
            /*PaqueteHabilitadoResponse res = new PaqueteHabilitadoResponse();
            res.setCode("200");
            res.setMessage("Petición Correcta");
            res.setState("SUCCESS");
            res.setPaqueteHabilitados(paquetehabilitadoService.paqueteHabilitadoASedem(nroDocumento, java.sql.Date.valueOf(fechaNacimientoBeneficiaria)));
            */
            return new ResponseEntity<>(paquetehabilitadoService.allPaquetesHabilitados(nroDocumento, java.sql.Date.valueOf(fechaNacimientoBeneficiaria)), HttpStatus.OK);
        } catch (Exception e) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("500");
            res.setMessage("Error en el procesamiento del servidor");
            res.setState("ERROR");
            return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @Operation(summary = "Este endpoint devuelve un listado JSON de paquetes habilitados por beneficiaria.")
    @GetMapping("/paqueteHabilitado/{nroDocumento}/{fechaNacimiento}")
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Petición Correcta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PaqueteHabilitadosDTO.class))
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
            @Parameter(description = "Campo texto que identifica al nro. de documento de la beneficiaria", example = "6358113") @PathVariable String nroDocumento,
            @Parameter(description = "Campo texto que identifica la fecha de nacimiento de la beneficiaria con formato yyyy-MM-dd", example = "1984-05-30") @PathVariable String fechaNacimiento) {

        try {
            java.sql.Date.valueOf(fechaNacimiento);
        } catch (Exception e) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("La fecha de nacimiento es requerida y debe tener el formato yyyy-MM-dd, ej: 1984-05-30");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (nroDocumento == null || "".equals(nroDocumento)) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("El nro de documento es requerido.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }

        String[] fn = fechaNacimiento.split("-");
        String anioFn = fn[2]; // anio
        String mesFn = fn[1]; // mes
        String diaFn = fn[0]; // dia

        fechaNacimiento = diaFn + "-" + mesFn + "-" + anioFn;

        LocalDate fechaNacimientoBeneficiaria = LocalDate.parse(fechaNacimiento);

        try {
            /*PaqueteHabilitadoResponse res = new PaqueteHabilitadoResponse();
            res.setCode("200");
            res.setMessage("Petición Correcta");
            res.setState("SUCCESS");
            res.setPaqueteHabilitados(paquetehabilitadoService.paqueteHabilitadoASedem(nroDocumento, java.sql.Date.valueOf(fechaNacimientoBeneficiaria)));
            */
            return new ResponseEntity<>(paquetehabilitadoService.paqueteHabilitadoASedem(nroDocumento, java.sql.Date.valueOf(fechaNacimientoBeneficiaria)), HttpStatus.OK);
        } catch (Exception e) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("500");
            res.setMessage("Error en el procesamiento del servidor");
            res.setState("ERROR");
            return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
