package bo.gob.presidencia.appeo.controllers;

import bo.gob.presidencia.appeo.entities.Organigrama;
import bo.gob.presidencia.appeo.services.IOrganigramaDetalleService;
import bo.gob.presidencia.appeo.services.IOrganigramaService;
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
public class OrganigramaRestCtrl {
    
    @Autowired
    private IOrganigramaService organigramaService;

    @Autowired
    private IOrganigramaDetalleService organigramaDetalleService;
    
    @GetMapping("/organigrama/page/{page}")
    public Page<Organigrama> findByEstadoRegistro(@PathVariable Integer page){
        return organigramaService.findByEstadoRegistro(true, PageRequest.of(page, 10));
    }
    
    @GetMapping("/organigrama")
    public List<Organigrama> findByEstadoRegistro(){
        return organigramaService.findByEstadoRegistro(true);
    }
    
    @GetMapping("organigrama/buscador/{page}/{descripcion}")
    public Page<Organigrama> index(@PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return organigramaService.findOrganigrama(descripcion, PageRequest.of(page, 10));
    }
    
    @GetMapping("organigrama/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Organigrama organigrama = null;
        Map<String, Object> response = new HashMap<>();
        try {
            organigrama = organigramaService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (organigrama == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Organigrama>(organigrama, HttpStatus.OK);
    }
    
    @GetMapping("organigrama/clonar/{idorganigrama}")
    public Integer clonarOrganigrama(@PathVariable Integer idorganigrama){
        Integer id;
        id=0;
        try {
            id = organigramaService.clonarOrganigrama(idorganigrama);
        }catch (DataAccessException e){
            return id;
        }    
        return id;
    }

    @PostMapping("/organigrama")
    public ResponseEntity<?> create(@RequestBody Organigrama organigrama) {
        Organigrama organigramanew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            organigramanew = organigramaService.save(organigrama);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("organigrama", organigramanew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/organigrama/{id}")
    public ResponseEntity<?> update (@RequestBody Organigrama organigrama, @PathVariable Long id){
        
        Organigrama organigramaActual = organigramaService.findById(id);
        Organigrama organigramaUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (organigramaActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {            
            organigramaActual.setDescripcion(organigrama.getDescripcion());            
            organigramaActual.setFechaInicio(organigrama.getFechaInicio());
            organigramaActual.setFechaFin(organigrama.getFechaFin());
            organigramaActual.setEstado(organigrama.getEstado());            
            organigramaActual.setEstadoRegistro(organigrama.getEstadoRegistro());   
            organigramaActual.setVersion(organigrama.getVersion());
            organigramaUpdate = organigramaService.save(organigramaActual);  
            organigramaDetalleService.actulaizarOrganigramaDetalle(organigrama.getEstado(), organigrama.getIdorganigrama());
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("organigrama", organigramaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    

    @GetMapping("/organigrama/estado/{estado}")
    public Organigrama findByEstado(@PathVariable String estado){
        return organigramaService.findByEstado(estado);
    }
}
