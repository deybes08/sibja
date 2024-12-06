package bo.gob.bja.appReloj.controllers;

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

import bo.gob.bja.appReloj.entitiesSecondary.DetalleHora;
import bo.gob.bja.appReloj.services.IDetalleHoraService;

@RestController
@RequestMapping("/api")
public class DetalleHoraRestCtrl {
    
    @Autowired
    private IDetalleHoraService detalleHoraService;
    
    @GetMapping("/detalleHora")
    public List<DetalleHora> index(){
        return detalleHoraService.findAll();
    }

    @GetMapping("/detalleHora/detalle/{idHoraIngreso}")
    public List<DetalleHora> findByHorarIngreso(@PathVariable Long idHoraIngreso){
        return detalleHoraService.findByHoraIngresoIdHorarioIngreso(idHoraIngreso);
    }

    @GetMapping("/detalleHora/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DetalleHora detalleHora = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleHora = detalleHoraService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (detalleHora==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<DetalleHora>(detalleHora, HttpStatus.OK);
    }

    @PostMapping("/detalleHora")
    public ResponseEntity<?> create(@RequestBody DetalleHora detalleHora) {

        DetalleHora detalleHoraNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            detalleHoraNew = detalleHoraService.save(detalleHora);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detalleHora", detalleHoraNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detalleHora/{id}")
    public ResponseEntity<?> update(@RequestBody DetalleHora detalleHora, @PathVariable Long id) {
        
        DetalleHora detalleHoraActual = detalleHoraService.findById(id);
        DetalleHora detalleHoraUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (detalleHoraActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            detalleHoraActual.setHoraEntrada(detalleHora.getHoraEntrada());
            detalleHoraActual.setHoraFinEntrada(detalleHora.getHoraFinEntrada());
            detalleHoraActual.setHoraFinSalida(detalleHora.getHoraFinSalida());
            detalleHoraActual.setHoraIngreso(detalleHora.getHoraIngreso());
            detalleHoraActual.setHoraInicioEntrada(detalleHora.getHoraInicioEntrada());
            detalleHoraActual.setHoraInicioSalida(detalleHora.getHoraInicioSalida());
            detalleHoraActual.setHoraSalida(detalleHora.getHoraSalida());
            detalleHoraActual.setTipo(detalleHora.getTipo());
            detalleHoraActual.setTolerancia(detalleHora.getTolerancia());

            detalleHoraUpdate = detalleHoraService.save(detalleHora);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleHora", detalleHoraUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/detalleHora/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            detalleHoraService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
