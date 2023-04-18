package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;

@RestController
@RequestMapping("/api")
public class AsignacionTitularSuppvRestCtrl {

    @Autowired
    private IPaqueteHabilitadoService paquetehabilitadoService;

    @PostMapping("/asignacionTitularSuppv")
    public ResponseEntity<?> create(@RequestBody PaqueteHabilitado paqueteHabilitado) {

        PaqueteHabilitado paqueteHabilitadoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteHabilitadoNew = paquetehabilitadoService.save(paqueteHabilitado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paqueteHabilitado", paqueteHabilitadoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
