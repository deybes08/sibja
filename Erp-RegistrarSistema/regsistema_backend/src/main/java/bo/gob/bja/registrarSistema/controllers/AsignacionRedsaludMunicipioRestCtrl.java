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

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludMunicipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IAsignacionRedsaludMunicipioService;

@RestController
@RequestMapping("/api")
public class AsignacionRedsaludMunicipioRestCtrl {

    @Autowired
    private IAsignacionRedsaludMunicipioService asignacionRedsaludMunicipioService;

    @GetMapping("/asignacionRedsaludMunicipio/{redSalud}")
    public List<AsignacionRedsaludMunicipio> findRedesAsignados(@PathVariable  RedSalud redSalud){
        return asignacionRedsaludMunicipioService.findByRedSalud(redSalud);
    }

    @PostMapping("/asignacionRedsaludMunicipio")
    public ResponseEntity<?> create(@RequestBody AsignacionRedsaludMunicipio asignacionRedsaludMunicipio) {
        
        AsignacionRedsaludMunicipio asignacionRedsaludMunicipioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionRedsaludMunicipioNew = asignacionRedsaludMunicipioService.save(asignacionRedsaludMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionRedsaludMunicipio", asignacionRedsaludMunicipioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionRedsaludMunicipio/{id}")
    public ResponseEntity<?> update(@RequestBody AsignacionRedsaludMunicipio asignacionRedsaludMunicipio, @PathVariable Long id) {
        
        AsignacionRedsaludMunicipio asignacionRedsaludMunicipioActual = asignacionRedsaludMunicipioService.findById(id);
        AsignacionRedsaludMunicipio asignacionRedsaludMunicipioUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (asignacionRedsaludMunicipioActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionRedsaludMunicipioActual.setEstado(asignacionRedsaludMunicipio.getEstado());

            asignacionRedsaludMunicipioUpdate = asignacionRedsaludMunicipioService.save(asignacionRedsaludMunicipioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionRedsaludMunicipio", asignacionRedsaludMunicipioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
