package bo.gob.bja.appeo.controllers;

import bo.gob.bja.appeo.entities.DireccionAdministrativa;
import bo.gob.bja.appeo.entities.UnidadOrganizacional;
import bo.gob.bja.appeo.services.IUnidadOrganizacionalService;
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
public class UnidadOrganizacionalRestCtrl {
    
    @Autowired
    private IUnidadOrganizacionalService uoService;
    
    @GetMapping("/uo")
    public List<UnidadOrganizacional> index(){
        return uoService.findByEstadoRegistro();
    }
    
    @GetMapping("uo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        UnidadOrganizacional uo = null;
        Map<String, Object> response = new HashMap<>();
        try {
            uo = uoService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (uo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<UnidadOrganizacional>(uo, HttpStatus.OK);
    }
    
    @GetMapping("uo/da/{idda}")
    public List<UnidadOrganizacional> findByDirecccionAdministrativa(@PathVariable Long idda){         
        return uoService.findByDirecccionAdministrativa(idda);
    }
    
    @GetMapping("uo/page/{idda}/{page}/{descripcion}")
    public Page<UnidadOrganizacional> index(@PathVariable Long idda, @PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }        
        return uoService.findUnidadOrganizacional(idda, descripcion, PageRequest.of(page, 10));
    }
    
    @PostMapping("/uo")
    public ResponseEntity<?> create(@RequestBody UnidadOrganizacional uo) {
        UnidadOrganizacional uonew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            uonew = uoService.save(uo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("unidadOrganizacional", uonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/uo/{id}")
    public ResponseEntity<?> update (@RequestBody UnidadOrganizacional uo, @PathVariable Long id){
        
        UnidadOrganizacional uoActual = uoService.findById(id);
        UnidadOrganizacional uodUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (uoActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {            
            uoActual.setDescripcion(uo.getDescripcion());
            uoActual.setFuncion(uo.getFuncion());
            uoActual.setFechaInicio(uo.getFechaInicio());
            uoActual.setFechaFin(uo.getFechaFin());
            uoActual.setEstado(uo.getEstado());
            uoActual.setEstadoRegistro(uo.getEstadoRegistro());            
            uoActual.setDireccionAdministrativa(uo.getDireccionAdministrativa());
            uoActual.setSigla(uo.getSigla());
            //uoActual.setPadre(uo.getPadre());
            //uoActual.setHijos(uo.getHijos());
            uodUpdate = uoService.save(uoActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("unidadOrganizacional", uodUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/uo/inf/{id}")
    public List<UnidadOrganizacional> findByIdInfraestructura(@PathVariable Long id){         
        return uoService.findByIdInfraestructura(id);
    }
    
}
