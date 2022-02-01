package bo.gob.presidencia.appReloj.controllers;

import bo.gob.presidencia.appReloj.entities.BiometricaEmpleado;
import bo.gob.presidencia.appReloj.services.IBiometricaEmpleadoService;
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
public class BiometricaEmpleadoRestCtrl {
    
    @Autowired
    private IBiometricaEmpleadoService bioempleadoService;
    
    @GetMapping("/biometricaempleado")
    public List<BiometricaEmpleado> index(){
        return bioempleadoService.findByAll();
    }
    
    @GetMapping("biometricaempleado/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        BiometricaEmpleado bioempleado = null;
        Map<String, Object> response = new HashMap<>();
        try {
            bioempleado = bioempleadoService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (bioempleado == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<BiometricaEmpleado>(bioempleado, HttpStatus.OK);
    }
    
    @PostMapping("/biometricaempleado")
    public ResponseEntity<?> create(@RequestBody BiometricaEmpleado bioempleado) {
        BiometricaEmpleado bioempleadonew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            bioempleadonew = bioempleadoService.save(bioempleado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Biometrico de Empleado", bioempleadonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/biometricaempleado/{id}")
    public ResponseEntity<?> update (@RequestBody BiometricaEmpleado bioempleado, @PathVariable Long id){
        
        BiometricaEmpleado bioempleadoActual = bioempleadoService.findById(id);
        BiometricaEmpleado bioempleadoUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (bioempleadoActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            bioempleadoActual.setClave(bioempleado.getClave());
            bioempleadoActual.setFlag(bioempleado.getFlag()); //getTipoUsuario
            bioempleadoUpdate = bioempleadoService.save(bioempleadoActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Biometrico de Empleado", bioempleadoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
}
