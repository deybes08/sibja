package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.services.IDepartamentoService;
import io.swagger.annotations.Tag;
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
public class DepartamentoRestCtrl {
    
    @Autowired
    private IDepartamentoService departamentoService;
    
    @GetMapping("/departamentos")
    public ResponseEntity<?> listarDepartamentos() {
        Map<String, Object> response = new HashMap<>();

        response.put("code", 200);
        response.put("message", "Consulta exitosa");
        response.put("state", "SUCCESS");
        response.put("departamentos", departamentoService.findAll());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
