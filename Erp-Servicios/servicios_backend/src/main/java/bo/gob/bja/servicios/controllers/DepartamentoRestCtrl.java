package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.Departamento;
import bo.gob.bja.servicios.response.DepartamentoResponse;
import bo.gob.bja.servicios.response.ErrorResponse;
import bo.gob.bja.servicios.services.IDepartamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Departamentos")
public class DepartamentoRestCtrl {

    @Autowired
    private IDepartamentoService departamentoService;

    @Operation(summary = "Este endpoint devuelve un listado JSON de departamentos activos.")
    @GetMapping("/departamentos")
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Petición Correcta",
            content = {
                @Content(mediaType = "application/json",
                schema = @Schema(implementation = Departamento.class))
            }
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Error en el servidor",
            content = {
                @Content(mediaType = "application/json",
                schema = @Schema(implementation = ErrorResponse.class))
            }
        )
    })
    public ResponseEntity<?> listarDepartamentos() {
        Map<String, Object> response = new HashMap<>();        
        try {
            DepartamentoResponse departamento = new DepartamentoResponse();
            departamento.setCode("200");
            departamento.setMessage("Consulta exitosa");
            departamento.setState("SUCCESS");
            
            
            response.put("departamentos", departamento);
            response.put("departamentos", departamentoService.findAll());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            ErrorResponse error = new ErrorResponse();
            error.setCode("500");
            error.setMessage("Error en el procesamiento del servidor");            
            error.setState("ERROR");
            return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        }        
    }
}
