package go.gob.presidencia.sai.controllers;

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

import go.gob.presidencia.sai.entities.Telefono;
import go.gob.presidencia.sai.services.ITelefonoService;

@RestController
@RequestMapping("/api")
public class TelefonoRestCtrl {
    
    @Autowired
    private ITelefonoService telefonoService;
    
    @GetMapping("/telefono")
    public List<Telefono> index(){
        return telefonoService.findAll();
    }

    @GetMapping("/telefono/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Telefono telefono = null;
        Map<String, Object> response = new HashMap<>();

        try {
            telefono = telefonoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (telefono==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Telefono>(telefono, HttpStatus.OK);
    }

    @PostMapping("/telefono")
    public ResponseEntity<?> create(@RequestBody Telefono telefono) {

        Telefono telefonoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            telefonoNew = telefonoService.save(telefono);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("telefono", telefonoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/telefono/{id}")
    public ResponseEntity<?> update(@RequestBody Telefono telefono, @PathVariable Long id) {
        
        Telefono telefonoActual = telefonoService.findById(id);
        Telefono telefonoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (telefonoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            telefonoActual.setCodigoActivo(telefono.getCodigoActivo());
            telefonoActual.setDid(telefono.getDid());
            telefonoActual.setInterno(telefono.getInterno());
            telefonoActual.setModeloTelefonoIpSoftPhone(telefono.getModeloTelefonoIpSoftPhone());
            telefonoActual.setPin(telefono.getPin());
            telefonoActual.setPuerto(telefono.getPuerto());
            telefonoActual.setPuntoDeRed(telefono.getPuntoDeRed());
            telefonoActual.setSwitch(telefono.getSwitch());
            telefonoActual.setTipo(telefono.getTipo());
            
            telefonoUpdate = telefonoService.save(telefonoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("telefono", telefonoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/telefono/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        
        Map<String, Object> response = new HashMap<>();
        try {
            telefonoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
