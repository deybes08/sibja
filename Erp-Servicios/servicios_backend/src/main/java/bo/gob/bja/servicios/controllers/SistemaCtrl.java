package bo.gob.bja.servicios.controllers;

import java.util.HashMap;
import java.util.Map;

import bo.gob.bja.servicios.entities.Sistema;
import bo.gob.bja.servicios.services.ISistemaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SistemaCtrl {

//    @Autowired
//    private ISistemaService sistemaService;
//
//    @GetMapping("/sistema/{sigla}")
//    public ResponseEntity<?> show(@PathVariable String sigla) {
//
//        Sistema sistema = null;
//        Map<String, Object> response = new HashMap<>();
//
//        try {
//            sistema = sistemaService.findBySigla(sigla);
//        } catch (DataAccessException e) {
//            response.put("mensaje", "Error al realizar la consulta en la base de datos");
//            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
//            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//        if (sistema == null) {
//            response.put("mensaje", "El ClienteID: ".concat(sigla).concat(" no existe en la Base de Datos"));
//            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
//        }
//
//        response.put("mensaje", "Se ha obtenido los datos correctamente");
//        response.put("sistema", sistema);
//        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
//    };
}