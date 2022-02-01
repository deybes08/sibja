package bo.gob.presidencia.appeo.controllers;

import bo.gob.presidencia.appeo.entities.DireccionAdministrativa;
import bo.gob.presidencia.appeo.entities.Entidad;
import bo.gob.presidencia.appeo.services.IDireccionAdministrativaService;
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
public class DireccionAdministrativaRestCtrl {
    
    @Autowired
    private IDireccionAdministrativaService daService;
        
    @GetMapping("/da")
    public List<DireccionAdministrativa> index(){
        return daService.findByEstadoRegistro();    
    }
    
    @GetMapping("da/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DireccionAdministrativa da= null;
        Map<String, Object> response = new HashMap<>();
        try {
            da = daService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (da == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<DireccionAdministrativa>(da, HttpStatus.OK);
    }
    
    @GetMapping("da/entidad/{entidad}")
    public List<DireccionAdministrativa> findByEntidad(@PathVariable Entidad entidad){        
        return daService.findByEntidad(entidad);
    }
    
    @GetMapping("da/page/{page}/{identidad}/{descripcion}")
    public Page<DireccionAdministrativa> index(@PathVariable Integer page, @PathVariable Long identidad,@PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return daService.findDireccionAdministrativa(descripcion, identidad, PageRequest.of(page, 10));
    }
    
    @PostMapping("/da")
    public ResponseEntity<?> create(@RequestBody DireccionAdministrativa da) {
        DireccionAdministrativa danew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            danew = daService.save(da);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("direccionadministrativa", danew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/da/{id}")
    public ResponseEntity<?> update (@RequestBody DireccionAdministrativa da, @PathVariable Long id){
        
        DireccionAdministrativa daActual = daService.findById(id);
        DireccionAdministrativa daUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (daActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {            
            daActual.setCodigo(da.getCodigo());
            daActual.setDescripcion(da.getDescripcion());
            daActual.setEstado(da.getEstado());
            daActual.setEstadoRegistro(da.getEstadoRegistro());
            daActual.setFechaInicio(da.getFechaInicio());
            daActual.setFechaFin(da.getFechaFin());
            daActual.setSigla(da.getSigla());
            daUpdate = daService.save(daActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("direccionadministrativa",daUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
