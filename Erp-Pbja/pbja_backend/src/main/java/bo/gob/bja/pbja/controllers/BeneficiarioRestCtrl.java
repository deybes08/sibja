package bo.gob.bja.pbja.controllers;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.services.IBeneficiarioService;

@RestController
@RequestMapping("/api")
public class BeneficiarioRestCtrl {
    
    @Autowired
    private IBeneficiarioService beneficiarioService;
    
    @Value("${ruta.archivos}")
    private String rutaarchivos;

	@PostMapping("/beneficiario")
    public ResponseEntity<?> create(@RequestBody Beneficiario beneficiario) {

        Beneficiario beneficiarioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioNew = beneficiarioService.save(beneficiario);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("beneficiario", beneficiarioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

	@GetMapping("/beneficiario/{nroDocumento}/{fechaNacimiento}")
    public List<Beneficiario> index(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento){
        return beneficiarioService.findByDocumentoAndFechaNacimiento(nroDocumento, Date.valueOf(fechaNacimiento));
    }
}
