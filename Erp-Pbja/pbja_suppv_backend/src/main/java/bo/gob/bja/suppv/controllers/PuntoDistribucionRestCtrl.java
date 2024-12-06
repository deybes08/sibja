package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.PuntoDistribucionSedem;
import bo.gob.bja.suppv.services.IPuntoDistribucionSedemService;

@RestController
@RequestMapping("/api")
public class PuntoDistribucionRestCtrl {
    
    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;
    
    @GetMapping("/puntoDistribucionSedem")
    public List<PuntoDistribucionSedem> index(){
        return puntoDistribucionSedemService.findAll();
    }

    @GetMapping("puntoDistribucionSedem/page/{page}/{idMunicipio}")
    public Page<PuntoDistribucionSedem> index(@PathVariable Integer page, @PathVariable Long idMunicipio){  
        return puntoDistribucionSedemService.findByMunicipioIdMunicipio(idMunicipio, PageRequest.of(page, 10));
    }

    @GetMapping("/puntoDistribucionSedem/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        PuntoDistribucionSedem puntoDistribucionSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            puntoDistribucionSedem = puntoDistribucionSedemService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (puntoDistribucionSedem == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<>(puntoDistribucionSedem, HttpStatus.OK);
    }

    @PostMapping("/puntoDistribucionSedem")
    public ResponseEntity<?> create(@RequestBody PuntoDistribucionSedem puntoDistribucionSedem) {

        PuntoDistribucionSedem puntoDistribucionSedemNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            puntoDistribucionSedemNew = puntoDistribucionSedemService.save(puntoDistribucionSedem);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("puntoDistribucionSedem", puntoDistribucionSedemNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/puntoDistribucionSedem/{id}")
    public ResponseEntity<?> update(@RequestBody PuntoDistribucionSedem puntoDistribucionSedem, @PathVariable Long id) {
        
        PuntoDistribucionSedem puntoDistribucionSedemActual = puntoDistribucionSedemService.findById(id);
        PuntoDistribucionSedem puntoDistribucionSedemUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (puntoDistribucionSedemActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            puntoDistribucionSedemActual.setDireccion(puntoDistribucionSedem.getDireccion());
            puntoDistribucionSedemActual.setMunicipio(puntoDistribucionSedem.getMunicipio());
            puntoDistribucionSedemActual.setTipoPuntoDistribucion(puntoDistribucionSedem.getTipoPuntoDistribucion());
            puntoDistribucionSedemActual.setLatitud(puntoDistribucionSedem.getLatitud());
            puntoDistribucionSedemActual.setLongitud(puntoDistribucionSedem.getLongitud());
            puntoDistribucionSedemActual.setNombre(puntoDistribucionSedem.getNombre());
            puntoDistribucionSedemActual.setEstadoRegistro(puntoDistribucionSedem.getEstadoRegistro());

            puntoDistribucionSedemUpdate = puntoDistribucionSedemService.save(puntoDistribucionSedemActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("puntoDistribucionSedem", puntoDistribucionSedemUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    @PutMapping("/puntoDistribucionSedem/{codigo}")
    public ResponseEntity<?> update(@RequestBody PuntoDistribucionSedem puntoDistribucionSedem, @PathVariable String codigo) {
        
        PuntoDistribucionSedem puntoDistribucionSedemActual = puntoDistribucionSedemService.findByCodigoPuntoDistribucion(codigo);
        PuntoDistribucionSedem puntoDistribucionSedemUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (puntoDistribucionSedemActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(codigo.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            puntoDistribucionSedemActual.setDireccion(puntoDistribucionSedem.getDireccion());
            puntoDistribucionSedemActual.setMunicipio(puntoDistribucionSedem.getMunicipio());
            puntoDistribucionSedemActual.setTipoPuntoDistribucion(puntoDistribucionSedem.getTipoPuntoDistribucion());
            puntoDistribucionSedemActual.setLatitud(puntoDistribucionSedem.getLatitud());
            puntoDistribucionSedemActual.setLongitud(puntoDistribucionSedem.getLongitud());
            puntoDistribucionSedemActual.setNombre(puntoDistribucionSedem.getNombre());
            puntoDistribucionSedemActual.setEstadoRegistro(puntoDistribucionSedem.getEstadoRegistro());

            puntoDistribucionSedemUpdate = puntoDistribucionSedemService.save(puntoDistribucionSedemActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("puntoDistribucionSedem", puntoDistribucionSedemUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/puntoDistribucionSedem/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            puntoDistribucionSedemService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/puntoDistribucionSedem/codigoPuntoDistribucion/{codigo}")
    public ResponseEntity<?> findByCodigoPuntoDistribucion(@PathVariable String codigo){

        PuntoDistribucionSedem puntoDistribucionSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            puntoDistribucionSedem = puntoDistribucionSedemService.findByCodigoPuntoDistribucion(codigo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (puntoDistribucionSedem == null) {
            response.put("mensaje", "El Código: ".concat(codigo.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } 

        response.put("mensaje", "OK");
        response.put("puntoDistribucionSedem", puntoDistribucionSedem);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/puntoDistribucionSedem/puntoSedem/{idDepartamento}")
    public List<PuntoDistribucionSedem> findAllPuntoDistribucion(@PathVariable Long idDepartamento){
        return puntoDistribucionSedemService.findAllPuntoDistribucion(idDepartamento);
    }



}
