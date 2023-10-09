package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.services.IMunicipioService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class MunicipioRestCtrl {

    @Autowired
    private IMunicipioService municipioService;

    @GetMapping("/municipios/{idDepartamento}")
    public ResponseEntity<?> listarMunicipios(@PathVariable Long idDepartamento) {
        Map<String, Object> response = new HashMap<>();

        response.put("code", 200);
        response.put("message", "Consulta exitosa");
        response.put("state", "SUCCESS");
        response.put("departamentos", municipioService.findByIdDepartamento(1L));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
