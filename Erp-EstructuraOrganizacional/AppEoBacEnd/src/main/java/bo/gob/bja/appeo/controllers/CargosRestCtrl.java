package bo.gob.presidencia.appeo.controllers;

import bo.gob.presidencia.appeo.entities.Cargos;
import bo.gob.presidencia.appeo.services.ICargosService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
public class CargosRestCtrl {
    
    @Autowired
    private ICargosService cargoService;
    
    @GetMapping("/cargos")
    public List<Cargos> index(){
        return cargoService.findByEstadoRegistro();
    }
    
    @GetMapping("cargos/page/{page}/{descripcion}")
    public Page<Cargos> index(@PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return cargoService.findCargos(descripcion, PageRequest.of(page, 10));
    }
    
    @GetMapping("cargos/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Cargos cargo = null;
        Map<String, Object> response = new HashMap<>();
        try {
            cargo = cargoService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (cargo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Cargos>(cargo, HttpStatus.OK);
    }
    
    
    @PostMapping("/cargos")
    public ResponseEntity<?> create(@RequestBody Cargos cargo) {
        Cargos cargosnew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            cargosnew = cargoService.save(cargo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Cargo", cargosnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/cargos/{id}")
    public ResponseEntity<?> update (@RequestBody Cargos cargo, @PathVariable Long id){
        
        Cargos cargoActual = cargoService.findById(id);
        Cargos cargoUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (cargoActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            cargoActual.setCodigo(cargo.getCodigo());
            cargoActual.setDescripcion(cargo.getDescripcion());
            cargoActual.setFechaInicio(cargo.getFechaInicio());
            cargoActual.setFechaFin(cargo.getFechaFin());
            cargoActual.setEstado(cargo.getEstado());
            cargoActual.setEstadoRegistro(cargo.getEstadoRegistro());
            cargoUpdate = cargoService.save(cargoActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Cargo", cargoActual);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
}
