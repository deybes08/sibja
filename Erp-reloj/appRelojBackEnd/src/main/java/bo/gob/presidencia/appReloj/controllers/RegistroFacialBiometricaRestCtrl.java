package bo.gob.presidencia.appReloj.controllers;

import bo.gob.presidencia.appReloj.entities.RegistroFacialBiometrica;
import bo.gob.presidencia.appReloj.services.IRegistroFacialBiometricaService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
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

@RestController
@RequestMapping("/api")
public class RegistroFacialBiometricaRestCtrl {
    
    @Autowired
    private IRegistroFacialBiometricaService registrofacialbioService;
    
    @GetMapping("/registrofacialbio")
    public List<RegistroFacialBiometrica> index(){
        return registrofacialbioService.findByAll();
    }
    
    @GetMapping("registrofacialbio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        RegistroFacialBiometrica regfacialbio = null;
        Map<String, Object> response = new HashMap<>();
        try {
            regfacialbio = registrofacialbioService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (regfacialbio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<RegistroFacialBiometrica>(regfacialbio, HttpStatus.OK);
    }
    
    @PostMapping("/registrofacialbio")
    public ResponseEntity<?> create(@RequestBody RegistroFacialBiometrica regfacialbio) {
        RegistroFacialBiometrica regfacialbionew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            regfacialbionew = registrofacialbioService.save(regfacialbio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Entidad", regfacialbionew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/registrofacialbio/{id}")
    public ResponseEntity<?> update (@RequestBody RegistroFacialBiometrica regfacialbio, @PathVariable Long id){
        
        RegistroFacialBiometrica regfacialbioActual = registrofacialbioService.findById(id);
        RegistroFacialBiometrica regfacialbioUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (regfacialbioActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {           
            regfacialbioUpdate = registrofacialbioService.save(regfacialbioActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Registro Facial", regfacialbioActual);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/registrofacialbio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            registrofacialbioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
