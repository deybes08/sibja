package go.gob.presidencia.sai.controllers;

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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import go.gob.presidencia.sai.entities.SolicitudApoyo;
import go.gob.presidencia.sai.services.ISolicitudApoyoService;

@RestController
@RequestMapping("/api")
public class SolicitudApoyoRestCtrl {
    
    @Autowired
    private ISolicitudApoyoService solicitudApoyoService;
    
    @GetMapping("/solicitudApoyo")
    public List<SolicitudApoyo> index(){
        return solicitudApoyoService.findAll();
    }

    @GetMapping("/solicitudApoyo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        SolicitudApoyo solicitudApoyo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            solicitudApoyo = solicitudApoyoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (solicitudApoyo==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<SolicitudApoyo>(solicitudApoyo, HttpStatus.OK);
    }

    @PostMapping("/solicitudApoyo")
    public ResponseEntity<?> create(@RequestBody SolicitudApoyo solicitudApoyo) {

        SolicitudApoyo solicitudApoyoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            solicitudApoyoNew = solicitudApoyoService.save(solicitudApoyo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("solicitudApoyo", solicitudApoyoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/solicitudApoyo/{id}")
    public ResponseEntity<?> update(@RequestBody SolicitudApoyo solicitudApoyo, @PathVariable Long id) {
        
        SolicitudApoyo solicitudApoyoActual = solicitudApoyoService.findById(id);
        SolicitudApoyo solicitudApoyoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (solicitudApoyoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            solicitudApoyoActual.setDescripcion_problema(solicitudApoyo.getDescripcion_problema());
            
            solicitudApoyoUpdate = solicitudApoyoService.save(solicitudApoyoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("solicitudApoyo", solicitudApoyoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
