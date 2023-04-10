package bo.gob.bja.rrhhbackend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.CentroSalud;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IAsignacionCentroSaludService;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;

@RestController
@RequestMapping("/api")
public class AsignacionCentroSaludRestCtrl {
    
    @Autowired
    private IAsignacionCentroSaludService asignacionCentroSaludService;

    @Autowired
    private IUsuarioService usuarioService;
    
    @GetMapping("/asignacionCentroSalud")
    public List<AsignacionCentroSalud> index(){
        return asignacionCentroSaludService.findAll();
    }

    @GetMapping("/asignacionCentroSalud/asignadoMedico")
    public List<AsignacionCentroSalud> findByPersonas(){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        return asignacionCentroSaludService.findCentrosSaludAsignadosMedico(usuario.getPersona().getIdpersona());
    }

    @GetMapping("/asignacionCentroSalud/asignados/{idAsignacionCentroSalud}")
    public List<AsignacionCentroSalud> getCentrosSaludAsignados(@PathVariable Long idAsignacionCentroSalud){
        return asignacionCentroSaludService.findCentroSaludAsignados(idAsignacionCentroSalud);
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

    @PutMapping("/asignacionCentroSalud/{idAsignacionCentrosalud}")
    public ResponseEntity<?> update(@RequestBody AsignacionCentroSalud asignacionCentroSalud, @PathVariable Long idAsignacionCentrosalud) {
        System.out.println("entra a put baja...");
        
        AsignacionCentroSalud asignacionCentroSaludActual = asignacionCentroSaludService.findById(idAsignacionCentrosalud);
        AsignacionCentroSalud asignacionCentroSaludUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionCentroSaludActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idAsignacionCentrosalud.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionCentroSaludActual.setActivo(asignacionCentroSalud.getActivo());
            asignacionCentroSaludActual.setEstadoRegistro(Boolean.FALSE);
            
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

    @GetMapping("/asignacionCentroSalud/BuscaMedicoCentrosSalud/{documentoMedico}/{codigoEstablecimiento}")
    public List<AsignacionCentroSalud> findMedicoCentrosSalud(@PathVariable String documentoMedico, @PathVariable String codigoEstablecimiento){
        return asignacionCentroSaludService.findMedicoCentrosSalud(documentoMedico, codigoEstablecimiento);
    }
    
    @GetMapping("/asignacionCentroSalud/centrosSaludAsignadosMedico/{idpersona}")
    public List<CentroSalud> findAllCentrosSaludAsignadosMedico(@PathVariable Long idpersona){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        return asignacionCentroSaludService.findAllCentrosSaludAsignadosMedico(usuario.getPersona().getIdpersona());
    }
}
