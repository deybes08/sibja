package bo.gob.bja.pbja.controllers;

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

import bo.gob.bja.pbja.entities.SucursalSedem;
import bo.gob.bja.pbja.services.ISucursalSedemService;

@RestController
@RequestMapping("/api")
public class SucursalSedemRestCtrl {
    
    @Autowired
    private ISucursalSedemService sucursalSedemService;
    
    @GetMapping("/sucursalSedem")
    public List<SucursalSedem> index(){
        return sucursalSedemService.findAll();
    }

    @GetMapping("/sucursalSedem/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        SucursalSedem sucursalSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sucursalSedem = sucursalSedemService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (sucursalSedem == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<SucursalSedem>(sucursalSedem, HttpStatus.OK);
    }

    @PostMapping("/sucursalSedem")
    public ResponseEntity<?> create(@RequestBody SucursalSedem sucursalSedem) {

        SucursalSedem sucursalSedemNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sucursalSedemNew = sucursalSedemService.save(sucursalSedem);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("sucursalSedem", sucursalSedemNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/sucursalSedem/{id}")
    public ResponseEntity<?> update(@RequestBody SucursalSedem sucursalSedem, @PathVariable Long id) {
        
        SucursalSedem sucursalSedemActual = sucursalSedemService.findById(id);
        SucursalSedem sucursalSedemUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (sucursalSedemActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            sucursalSedemActual.setIdGenUbicacion(sucursalSedem.getIdGenUbicacion());
            sucursalSedemActual.setCodDepto(sucursalSedem.getCodDepto());
            sucursalSedemActual.setDepartamento(sucursalSedem.getDepartamento());
            sucursalSedemActual.setCodProvincia(sucursalSedem.getCodProvincia());
            sucursalSedemActual.setProvincia(sucursalSedem.getProvincia());
            sucursalSedemActual.setCodMunicipio(sucursalSedem.getCodMunicipio());
            sucursalSedemActual.setMunicipio(sucursalSedem.getMunicipio());
            sucursalSedemActual.setCodigoPuntoDistribucion(sucursalSedem.getCodigoPuntoDistribucion());
            sucursalSedemActual.setNombre(sucursalSedem.getNombre());
            sucursalSedemActual.setDireccion(sucursalSedem.getDireccion());
            sucursalSedemActual.setLon(sucursalSedem.getLon());
            sucursalSedemActual.setLat(sucursalSedem.getLat());
            sucursalSedemActual.setEstado(sucursalSedem.getEstado());

            sucursalSedemUpdate = sucursalSedemService.save(sucursalSedemActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("sucursalSedem", sucursalSedemUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/sucursalSedem/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            sucursalSedemService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/sucursalSedem/codigoPuntoDistribucion/{codigo}")
    public ResponseEntity<?> findByCodigoPuntoDistribucion(@PathVariable String codigo){

        SucursalSedem sucursalSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sucursalSedem = sucursalSedemService.findByCodigoPuntoDistribucion(codigo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (sucursalSedem == null) {
            response.put("mensaje", "El Código: ".concat(codigo.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } 

        response.put("mensaje", "OK");
        response.put("sucursalSedem", sucursalSedem);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
