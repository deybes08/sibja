package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.response.MunicipioResponse;
import bo.gob.bja.servicios.response.ServicesResponse;
import bo.gob.bja.servicios.services.IDepartamentoService;
import bo.gob.bja.servicios.services.IMunicipioService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Hidden
@RestController
@RequestMapping("/api/v1")
@Tag(name = "Municipios")
public class MunicipioRestCtrl {

    @Autowired
    private IMunicipioService municipioService;
    
    @Autowired
    private IDepartamentoService departamentoService;
    
    @Operation(summary = "Este endpoint devuelve un listado JSON de municipios activos por ID Departamento.")
    @GetMapping("/municipios/{idDepartamento}")
    @ApiResponses(value = {
        @ApiResponse(
                responseCode = "200",
                description = "Petición Correcta",
                content = {
                    @Content(mediaType = "application/json",
                            schema = @Schema(implementation = MunicipioResponse.class))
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
    public ResponseEntity<?> listarMunicipios(@Parameter(description = "Campo entero único que identifica cada departamento", example = "1") @PathVariable Long idDepartamento) {
        
        if (idDepartamento == null || idDepartamento.equals("")) {            
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("El campo: idDepartamento es requerido");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        
        if (departamentoService.findById(idDepartamento) == null) {
            ServicesResponse res = new ServicesResponse();
            res.setCode("400");
            res.setMessage("El departamento con ID: " + idDepartamento + " no existe.");
            res.setState("WARNING");
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        
        try {
            MunicipioResponse res = new MunicipioResponse();
            res.setCode("200");
            res.setMessage("Petición Correcta");
            res.setState("SUCCESS");
            res.setMunicipios(municipioService.findByIdDepartamento(idDepartamento));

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
