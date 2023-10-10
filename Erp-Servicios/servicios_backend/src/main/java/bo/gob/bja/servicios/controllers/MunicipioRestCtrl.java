package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.services.IMunicipioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Municipios")
public class MunicipioRestCtrl {

    @Autowired
    private IMunicipioService municipioService;
        
    @Operation(summary = "Este endpoint devuelve un listado JSON de municipios activos por ID Departamento.")
    @GetMapping("/municipios/{idDepartamento}")    
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                         description = "Petición Correcta",
                         content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "500",
                         description = "Error en el servidor",
                         content = @Content(mediaType = "application/json")),
            @ApiResponse(responseCode = "400",
                         description = "Petición incorrecta"),
            @ApiResponse(responseCode = "404",
                         description = "Servicio no encontrado",
                         content = @Content(mediaType = MediaType.ALL_VALUE))
    })
    public ResponseEntity<?> listarMunicipios(@Parameter(description = "Campo entero único que identifica cada departamento", example = "30") @PathVariable Long idDepartamento) {
        Map<String, Object> response = new HashMap<>();

        response.put("code", 200);
        response.put("message", "Consulta exitosa");
        response.put("state", "SUCCESS");
        response.put("departamentos", municipioService.findByIdDepartamento(idDepartamento));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
