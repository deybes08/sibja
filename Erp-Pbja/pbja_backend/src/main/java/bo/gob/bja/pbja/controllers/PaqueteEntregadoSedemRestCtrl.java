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

import bo.gob.bja.pbja.entities.PaqueteEntregadoSedem;
import bo.gob.bja.pbja.services.IPaqueteEntregadoSedemService;

@RestController
@RequestMapping("/api")
public class PaqueteEntregadoSedemRestCtrl {
    
    @Autowired
    private IPaqueteEntregadoSedemService paqueteEntregadoSedemService;
    
    @GetMapping("/paqueteEntregadoSedem")
    public List<PaqueteEntregadoSedem> index(){
        return paqueteEntregadoSedemService.findAll();
    }

    @GetMapping("/paqueteEntregadoSedem/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        PaqueteEntregadoSedem paqueteEntregadoSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteEntregadoSedem = paqueteEntregadoSedemService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paqueteEntregadoSedem == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<PaqueteEntregadoSedem>(paqueteEntregadoSedem, HttpStatus.OK);
    }

    @PostMapping("/paqueteEntregadoSedem")
    public ResponseEntity<?> create(@RequestBody PaqueteEntregadoSedem paqueteEntregadoSedem) {

        PaqueteEntregadoSedem paqueteEntregadoSedemNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteEntregadoSedemNew = paqueteEntregadoSedemService.save(paqueteEntregadoSedem);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paqueteEntregadoSedem", paqueteEntregadoSedemNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/paqueteEntregadoSedem/{id}")
    public ResponseEntity<?> update(@RequestBody PaqueteEntregadoSedem paqueteEntregadoSedem, @PathVariable Long id) {
        
        PaqueteEntregadoSedem paqueteEntregadoSedemActual = paqueteEntregadoSedemService.findById(id);
        PaqueteEntregadoSedem paqueteEntregadoSedemUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (paqueteEntregadoSedemActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            paqueteEntregadoSedemActual.setNroDistribucion(paqueteEntregadoSedem.getNroDistribucion());
            paqueteEntregadoSedemActual.setDocumentoIdentidadBeneficiaria(paqueteEntregadoSedem.getDocumentoIdentidadBeneficiaria());
            paqueteEntregadoSedemActual.setBeneficiaria(paqueteEntregadoSedem.getBeneficiaria());
            paqueteEntregadoSedemActual.setCodigoPaqueteHabilitado(paqueteEntregadoSedem.getCodigoPaqueteHabilitado());
            paqueteEntregadoSedemActual.setNroFormulario(paqueteEntregadoSedem.getNroFormulario());
            paqueteEntregadoSedemActual.setMesGestacion(paqueteEntregadoSedem.getMesGestacion());
            paqueteEntregadoSedemActual.setFechaEntrega(paqueteEntregadoSedem.getFechaEntrega());
            paqueteEntregadoSedemActual.setTipoSubsidio(paqueteEntregadoSedem.getTipoSubsidio());
            paqueteEntregadoSedemActual.setEntregadoBrigada(paqueteEntregadoSedem.getEntregadoBrigada());
            paqueteEntregadoSedemActual.setCodigoPuntoDistribucion(paqueteEntregadoSedem.getCodigoPuntoDistribucion());

            paqueteEntregadoSedemUpdate = paqueteEntregadoSedemService.save(paqueteEntregadoSedemActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("paqueteEntregadoSedem", paqueteEntregadoSedemUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/paqueteEntregadoSedem/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            paqueteEntregadoSedemService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/paqueteEntregadoSedem/nroDistribucion/{idNroDistribucion}")
    public ResponseEntity<?> findByNroDistribucion(@PathVariable Long idNroDistribucion){

        PaqueteEntregadoSedem paqueteEntregadoSedem = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteEntregadoSedem = paqueteEntregadoSedemService.findByNroDistribucion(idNroDistribucion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paqueteEntregadoSedem == null) {
            response.put("mensaje", "El idNroDistribucion: ".concat(idNroDistribucion.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        } 

        response.put("mensaje", "OK");
        response.put("paqueteEntregadoSedem", paqueteEntregadoSedem);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
