package bo.gob.presidencia.appeo.controllers;

import bo.gob.presidencia.appeo.services.IFuenteFinanciamientoService;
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
import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/api")
public class FuenteFinanciamientoRestCtrl {
    
    @Autowired
    private IFuenteFinanciamientoService fuenteFinanciamientoService;
    
    @GetMapping("/fuenteFinanciamiento")
    public List<FuenteFinanciamiento> index(){
        return fuenteFinanciamientoService.findAll();
    }

    @GetMapping("/fuenteFinanciamiento/activos")
    public List<FuenteFinanciamiento> listaFuenteFinanciamientoActivos(){
        return fuenteFinanciamientoService.findByEstadoRegistroTrue();
    }

    @GetMapping("/fuenteFinanciamiento/vigentes")
    public List<FuenteFinanciamiento> listaFuenteFinanciamientosVigentes(String estado){
        return fuenteFinanciamientoService.findByEstado();
    }
    
    @GetMapping("fuenteFinanciamiento/page/{page}/{descripcion}")
    public Page<FuenteFinanciamiento> index(@PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return fuenteFinanciamientoService.findFuenteFinanciamiento(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/fuenteFinanciamiento/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        FuenteFinanciamiento fuenteFinanciamiento = null;
        Map<String, Object> response = new HashMap<>();

        try {
            fuenteFinanciamiento = fuenteFinanciamientoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (fuenteFinanciamiento==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<FuenteFinanciamiento>(fuenteFinanciamiento, HttpStatus.OK);
    }

    @PostMapping("/fuenteFinanciamiento")
    public ResponseEntity<?> create(@RequestBody FuenteFinanciamiento fuenteFinanciamiento) {
        FuenteFinanciamiento fuenteFinanciamientonew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            fuenteFinanciamientonew = fuenteFinanciamientoService.save(fuenteFinanciamiento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("fuenteFinanciamiento", fuenteFinanciamientonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/fuenteFinanciamiento/{id}")
    public ResponseEntity<?> update(@RequestBody FuenteFinanciamiento fuenteFinanciamiento, @PathVariable Long id) {
        
        FuenteFinanciamiento fuenteFinanciamientoActual = fuenteFinanciamientoService.findById(id);
        FuenteFinanciamiento fuenteFinanciamientoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (fuenteFinanciamientoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            fuenteFinanciamientoActual.setFuenteFinanciamiento(fuenteFinanciamiento.getFuenteFinanciamiento());
            fuenteFinanciamientoActual.setCodigo(fuenteFinanciamiento.getCodigo());
            fuenteFinanciamientoActual.setEstado(fuenteFinanciamiento.getEstado());
            fuenteFinanciamientoActual.setEstadoRegistro(fuenteFinanciamiento.getEstadoRegistro());
            fuenteFinanciamientoUpdate = fuenteFinanciamientoService.save(fuenteFinanciamientoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("fuenteFinanciamiento", fuenteFinanciamientoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/fuenteFinanciamiento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            fuenteFinanciamientoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
