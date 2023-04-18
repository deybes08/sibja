package bo.gob.bja.registrarSistema.controllers;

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

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;
import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IAsignacionRedsaludCentrosaludService;

@RestController
@RequestMapping("/api")
public class AsignacionRedsaludCentrosaludRestCtrl {
    
    @Autowired
    private IAsignacionRedsaludCentrosaludService asignacionRedsaludCentrosaludService;

    @PostMapping("/asignacionRedsaludCentrosalud")
    public ResponseEntity<?> create(@RequestBody AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud) {
        
        AsignacionRedsaludCentrosalud asignacionRedsaludCentrosaludNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionRedsaludCentrosaludNew = asignacionRedsaludCentrosaludService.save(asignacionRedsaludCentrosalud);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionRedsaludCentrosalud", asignacionRedsaludCentrosaludNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionRedsaludCentrosalud/{id}")
    public ResponseEntity<?> update(@RequestBody AsignacionRedsaludCentrosalud asignacionRedsaludCentrosalud, @PathVariable Long id) {
        
        AsignacionRedsaludCentrosalud asignacionRedsaludCentrosaludActual = asignacionRedsaludCentrosaludService.findById(id);
        AsignacionRedsaludCentrosalud asignacionRedsaludCentrosaludUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (asignacionRedsaludCentrosaludActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionRedsaludCentrosaludActual.setEstado(asignacionRedsaludCentrosalud.getEstado());

            asignacionRedsaludCentrosaludUpdate = asignacionRedsaludCentrosaludService.save(asignacionRedsaludCentrosaludActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionRedsaludCentrosalud", asignacionRedsaludCentrosaludUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @GetMapping("/asignacionRedsaludCentrosalud/{centroSalud}")
    public List<AsignacionRedsaludCentrosalud> findRedesAsignados(@PathVariable CentroSalud centroSalud){
        return asignacionRedsaludCentrosaludService.findByCentroSaludOrderByEstadoDesc(centroSalud);
    }

    @GetMapping("/asignacionRedsaludCentrosalud/existe/{centroSalud}")
    public AsignacionRedsaludCentrosalud findByCentroSaludActivo(@PathVariable CentroSalud centroSalud){
        return asignacionRedsaludCentrosaludService.findByCentroSaludAndEstadoTrue(centroSalud);
    }

    @GetMapping("/asignacionRedsaludCentrosalud/activos/{redSalud}")
    public List<AsignacionRedsaludCentrosalud> findByRedSaludActivos(@PathVariable RedSalud redSalud){
        return asignacionRedsaludCentrosaludService.findByRedSaludAndEstadoTrue(redSalud);
    }

}
