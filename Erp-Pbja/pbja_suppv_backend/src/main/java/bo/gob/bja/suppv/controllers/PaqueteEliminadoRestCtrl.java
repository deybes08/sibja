package bo.gob.bja.suppv.controllers;

import java.text.ParseException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.PaqueteEliminado;
import bo.gob.bja.suppv.services.IPaqueteEliminadoService;

@RestController
@RequestMapping("/api")
public class PaqueteEliminadoRestCtrl {

    @Autowired
    private IPaqueteEliminadoService paqueteEliminadoService;
    
    @GetMapping("/paqueteEliminado/{nroDocumento}/{fechaNacimiento}")
    public ResponseEntity<?> getPaquetesHabilitados(@PathVariable String nroDocumento,@PathVariable String fechaNacimiento) throws ParseException {

        List<PaqueteEliminado> paqueteEliminado = null;
        Map<String, Object> response = new HashMap<>();

        try {
        	paqueteEliminado = paqueteEliminadoService.getAllPaqueteEliminado(nroDocumento, LocalDate.parse(fechaNacimiento));

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("paqueteEliminado", paqueteEliminado);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @PostMapping("/paqueteEliminado")
    public ResponseEntity<?> create(@RequestBody PaqueteEliminado paqueteEliminado) {
        
    	Map<String, Object> response = new HashMap<>();

    	PaqueteEliminado paqueteEliminadoNew = null;

        try {
        	paqueteEliminadoNew = paqueteEliminadoService.save(paqueteEliminado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha eliminado correctamente el Paquete");
        response.put("paqueteEliminado", paqueteEliminadoNew);
        response.put("codigo", 1);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
