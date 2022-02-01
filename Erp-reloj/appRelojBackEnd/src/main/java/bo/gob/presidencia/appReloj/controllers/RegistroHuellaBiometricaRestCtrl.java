package bo.gob.presidencia.appReloj.controllers;

import bo.gob.presidencia.appReloj.entities.RegistroHuellaBiometrica;
import bo.gob.presidencia.appReloj.services.IRegistroHuellaBiometricaService;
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

@RestController
@RequestMapping("/api")
public class RegistroHuellaBiometricaRestCtrl {
    
    @Autowired
    private IRegistroHuellaBiometricaService reghuellabioService;
    
    @GetMapping("/registrohuellabio")
    public List<RegistroHuellaBiometrica> index(){
        return reghuellabioService.findByAll();
    }
    
    @GetMapping("registrohuellabio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        RegistroHuellaBiometrica reghuellabio = null;
        Map<String, Object> response = new HashMap<>();
        try {
            reghuellabio = reghuellabioService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (reghuellabio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<RegistroHuellaBiometrica>(reghuellabio, HttpStatus.OK);
    }
    
    @PostMapping("/registrohuellabio")
    public ResponseEntity<?> create(@RequestBody RegistroHuellaBiometrica reghuellabio) {
        RegistroHuellaBiometrica reghuellabionew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            reghuellabionew = reghuellabioService.save(reghuellabio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Registro de Huella", reghuellabionew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/registrohuellabio/{id}")
    public ResponseEntity<?> update (@RequestBody RegistroHuellaBiometrica reghuellabio, @PathVariable Long id){
        
        RegistroHuellaBiometrica reghuellabioActual = reghuellabioService.findById(id);
        RegistroHuellaBiometrica reghuellabioUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (reghuellabioActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            reghuellabioActual.setHuella(reghuellabio.getHuella());
            reghuellabioUpdate = reghuellabioService.save(reghuellabioActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Entidad", reghuellabioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
}
