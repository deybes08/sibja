package bo.gob.bja.rrhhbackend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.services.IAsignacionCentroSaludService;

@RestController
@RequestMapping("/api")
public class AsignacionCentroSaludRestCtrl {
    
    @Autowired
    private IAsignacionCentroSaludService asignacionCentroSaludService;
    
    @GetMapping("/asignacionCentroSalud")
    public List<AsignacionCentroSalud> index(){
        return asignacionCentroSaludService.findAll();
    }

    @GetMapping("/asignacionCentroSalud/activo/{medico}")
    public AsignacionCentroSalud asignacionCentroSaludActivo(@PathVariable Medico medico){
        return asignacionCentroSaludService.findByActivoTrueAndMedico(medico);
    }

    @GetMapping("/asignacionCentroSalud/{page}/{idPersona}/{nroDocumentoAsignacion}")
    public Page<AsignacionCentroSalud> index(@PathVariable Integer page, @PathVariable Long idPersona, @PathVariable String nroDocumentoAsignacion){
        if( nroDocumentoAsignacion.equals("*") ){
            nroDocumentoAsignacion = "%";
        }
        return asignacionCentroSaludService.findAsignacionByMemorandum(idPersona, nroDocumentoAsignacion, PageRequest.of(page, 10));
    }

    @GetMapping("/asignacionCentroSalud/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        AsignacionCentroSalud asignacionCentroSalud = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionCentroSalud = asignacionCentroSaludService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (asignacionCentroSalud==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<AsignacionCentroSalud>(asignacionCentroSalud, HttpStatus.OK);
    }

    @PostMapping("/asignacionCentroSalud")
    public ResponseEntity<?> create(@RequestBody AsignacionCentroSalud asignacionCentroSalud) {

        AsignacionCentroSalud asignacionCentroSaludNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionCentroSaludNew = asignacionCentroSaludService.save(asignacionCentroSalud);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionCentroSalud", asignacionCentroSaludNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionCentroSalud/{id}")
    public ResponseEntity<?> update(@RequestBody AsignacionCentroSalud asignacionCentroSalud, @PathVariable Long id) {
        
        AsignacionCentroSalud asignacionCentroSaludActual = asignacionCentroSaludService.findById(id);
        AsignacionCentroSalud asignacionCentroSaludUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionCentroSaludActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionCentroSaludActual.setActivo(asignacionCentroSalud.getActivo());
            asignacionCentroSaludActual.setEstadoRegistro(asignacionCentroSalud.getEstadoRegistro());
            asignacionCentroSaludActual.setMedico(asignacionCentroSalud.getMedico());
            asignacionCentroSaludActual.setNroDocumentoAsignacion(asignacionCentroSalud.getNroDocumentoAsignacion());
            asignacionCentroSaludUpdate = asignacionCentroSaludService.save(asignacionCentroSaludActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionCentroSalud", asignacionCentroSaludUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/asignacionCentroSalud/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            asignacionCentroSaludService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
