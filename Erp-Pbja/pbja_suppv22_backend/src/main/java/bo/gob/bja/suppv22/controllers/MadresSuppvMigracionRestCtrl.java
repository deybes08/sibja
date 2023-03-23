package bo.gob.bja.suppv22.controllers;

import java.util.List;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;

import bo.gob.bja.suppv22.entitiesSecondary.MadresSuppvMigracion;
import bo.gob.bja.suppv22.services.IMadresSuppvMigracionService;

@RestController
@RequestMapping("/api")
public class MadresSuppvMigracionRestCtrl {
    
    @Autowired
    private IMadresSuppvMigracionService madresSuppvMigracionService;

    @GetMapping("/madresSuppvMigracion/buscaGestanteSuppv/{idMadre}")
    public List<MadresSuppvMigracion> buscaGestanteSuppvMigrado(@PathVariable Long idMadre) {
        return madresSuppvMigracionService.buscaGestanteSuppvMigrado(idMadre);
    }

    @PutMapping("/madresSuppvMigracion/{fum}/{idMadre}")
    public ResponseEntity<?> update(@PathVariable String fum, @PathVariable Long idMadre) {
        
        Map<String, Object> response = new HashMap<>();
        int resp = 0;

        try {
            resp = madresSuppvMigracionService.actualizaGestanteSuppvMigrado(fum,idMadre);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if(resp > 0)
            response.put("mensaje", "OK");
        else
            response.put("mensaje", "NO");
        
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
