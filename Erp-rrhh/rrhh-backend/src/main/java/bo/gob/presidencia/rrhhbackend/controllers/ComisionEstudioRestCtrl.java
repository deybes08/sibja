package bo.gob.presidencia.rrhhbackend.controllers;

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

import bo.gob.presidencia.rrhhbackend.entities.ComisionEstudio;
import bo.gob.presidencia.rrhhbackend.services.IComisionEstudioService;

@RestController
@RequestMapping("/api")
public class ComisionEstudioRestCtrl {
    

    @Autowired
    private IComisionEstudioService comisionEstudioService;
    
    @GetMapping("/comisionEstudio")
    public List<ComisionEstudio> index(){
        return comisionEstudioService.findAll();
    }

    @GetMapping("/comisionEstudio/page/{page}/{idFilePersonal}")
    public Page<ComisionEstudio> index(@PathVariable Integer page, @PathVariable Long idFilePersonal){

        return comisionEstudioService.findByFilePersonalIdFilePersonal(idFilePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/comisionEstudio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        ComisionEstudio comisionEstudio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            comisionEstudio = comisionEstudioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (comisionEstudio==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<ComisionEstudio>(comisionEstudio, HttpStatus.OK);
    }

    @PostMapping("/comisionEstudio")
    public ResponseEntity<?> create(@RequestBody ComisionEstudio comisionEstudio) {
        ComisionEstudio comisionEstudionew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            comisionEstudionew = comisionEstudioService.save(comisionEstudio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("comisionEstudio", comisionEstudionew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/comisionEstudio/{id}")
    public ResponseEntity<?> update(@RequestBody ComisionEstudio comisionEstudio, @PathVariable Long id) {
        
        ComisionEstudio comisionEstudioActual = comisionEstudioService.findById(id);
        ComisionEstudio comisionEstudioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (comisionEstudioActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            comisionEstudioActual.setAdjunto(comisionEstudio.getAdjunto());
            comisionEstudioActual.setCite(comisionEstudio.getCite());
            comisionEstudioActual.setEstadoJustificacion(comisionEstudio.getEstadoJustificacion());
            comisionEstudioActual.setFechaInicio(comisionEstudio.getFechaInicio());
            comisionEstudioActual.setFechaSolicitud(comisionEstudio.getFechaSolicitud());
            comisionEstudioActual.setFechaTermino(comisionEstudio.getFechaTermino());
            comisionEstudioActual.setInstitucion(comisionEstudio.getInstitucion());
            comisionEstudioActual.setInvitacion(comisionEstudio.getInvitacion());
            comisionEstudioActual.setPais(comisionEstudio.getPais());
            comisionEstudioUpdate = comisionEstudioService.save(comisionEstudioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("comisionEstudio", comisionEstudioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/comisionEstudio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            comisionEstudioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
