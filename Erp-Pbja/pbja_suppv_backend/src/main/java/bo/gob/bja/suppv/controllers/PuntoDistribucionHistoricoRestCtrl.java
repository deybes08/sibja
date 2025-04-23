package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.PuntoDistribucionHistorico;
import bo.gob.bja.suppv.services.IPuntoDistribucionHistoricoService;

@RestController
@RequestMapping("/api")
public class PuntoDistribucionHistoricoRestCtrl {
    
    @Autowired
    private IPuntoDistribucionHistoricoService puntoDistribucionService;
    
    @GetMapping("/puntoDistribucionHistorico")
    public List<PuntoDistribucionHistorico> index(){
        return puntoDistribucionService.findAll();
    }

    @GetMapping("/puntoDistribucionHistorico/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        PuntoDistribucionHistorico puntoDistribucionHistorico = null;
        Map<String, Object> response = new HashMap<>();

        try {
            puntoDistribucionHistorico = puntoDistribucionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (puntoDistribucionHistorico == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<PuntoDistribucionHistorico>(puntoDistribucionHistorico, HttpStatus.OK);
    }

    @PostMapping("/puntoDistribucionHistorico")
    public ResponseEntity<?> create(@RequestBody PuntoDistribucionHistorico puntoDistribucionHistorico) {

        PuntoDistribucionHistorico puntoDistribucionHistoricoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            puntoDistribucionHistoricoNew = puntoDistribucionService.save(puntoDistribucionHistorico);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("puntoDistribucionHistorico", puntoDistribucionHistoricoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/puntoDistribucionHistorico/{id}")
    public ResponseEntity<?> update(@RequestBody PuntoDistribucionHistorico puntoDistribucionHistorico, @PathVariable Long id) {
        
        PuntoDistribucionHistorico puntoDistribucionHistoricoActual = puntoDistribucionService.findById(id);
        PuntoDistribucionHistorico puntoDistribucionHistoricoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (puntoDistribucionHistoricoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            puntoDistribucionHistorico.setDireccion(puntoDistribucionHistorico.getDireccion());
            puntoDistribucionHistorico.setNombre(puntoDistribucionHistorico.getNombre());

            puntoDistribucionHistoricoUpdate = puntoDistribucionService.save(puntoDistribucionHistoricoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("puntoDistribucionHistorico", puntoDistribucionHistoricoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
