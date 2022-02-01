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

import bo.gob.presidencia.rrhhbackend.entities.Cas;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.services.ICasService;

@RestController
@RequestMapping("/api")
public class CasRestCtrl {
    
    @Autowired
    private ICasService casService;
    
    @GetMapping("/cas")
    public List<Cas> index(){
        return casService.findAll();
    }

    @GetMapping("/cas/{page}/{codigo}/{idFilePersonal}")
    public Page<Cas> index(@PathVariable Integer page, @PathVariable String codigo, @PathVariable Long idFilePersonal){
        return casService.findByCasAndFilePersonal(codigo, idFilePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/cas/vigente/{filePersonal}")
    public Cas casVigente(@PathVariable FilePersonal filePersonal){
        return casService.findByFilePersonalAndEstadoTrue(filePersonal);
    }

    @GetMapping("/cas/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Cas cas = null;
        Map<String, Object> response = new HashMap<>();

        try {
            cas = casService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (cas==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Cas>(cas, HttpStatus.OK);
    }

    @PostMapping("/cas")
    public ResponseEntity<?> create(@RequestBody Cas cas) {
        Cas casnew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            casnew = casService.save(cas);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("cas", casnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/cas/{id}")
    public ResponseEntity<?> update(@RequestBody Cas cas, @PathVariable Long id) {
        
        Cas casActual = casService.findById(id);
        Cas casUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (casActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            casActual.setAnio(cas.getAnio());
            casActual.setCodigo(cas.getCodigo());
            casActual.setDias(cas.getDias());
            casActual.setEstado(cas.getEstado());
            casActual.setFechaTramite(cas.getFechaTramite());
            casActual.setFilePersonal(cas.getFilePersonal());
            casActual.setMes(cas.getMes());
            casActual.setNroTramite(cas.getNroTramite());
            casUpdate = casService.save(casActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("cas", casUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/cas/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            casService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
