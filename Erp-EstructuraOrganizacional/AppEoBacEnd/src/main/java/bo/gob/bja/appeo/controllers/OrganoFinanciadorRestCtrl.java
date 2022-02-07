package bo.gob.presidencia.appeo.controllers;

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

import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;
import bo.gob.presidencia.appeo.services.IOrganoFinanciadorService;

@RestController
@RequestMapping("/api")
public class OrganoFinanciadorRestCtrl {
    
    @Autowired
    private IOrganoFinanciadorService organoFinanciadorService;
    
    @GetMapping("/organofinanciador")
    public List<OrganoFinanciador> index(){
        return organoFinanciadorService.findByAll();
    }

    @GetMapping("organofinanciador/{page}/{fuenteFinanciamiento}")
    public Page<OrganoFinanciador> index(@PathVariable Integer page, @PathVariable FuenteFinanciamiento fuenteFinanciamiento){
        return organoFinanciadorService.findByFuenteFinanciamiento(fuenteFinanciamiento, PageRequest.of(page, 10));
    }

    @GetMapping("organofinanciador/fuente/{fuenteFinanciamiento}")
    public List<OrganoFinanciador> organoFinanciadorByFuenteFinanciamiento(@PathVariable FuenteFinanciamiento fuenteFinanciamiento){
        return organoFinanciadorService.findByFuenteFinanciamiento(fuenteFinanciamiento);
    }
    
    @GetMapping("/organofinanciador/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        OrganoFinanciador organoFinanciador = null;
        Map<String, Object> response = new HashMap<>();
        try {
            organoFinanciador = organoFinanciadorService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (organoFinanciador == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<OrganoFinanciador>(organoFinanciador, HttpStatus.OK);
    }
    
    
    @PostMapping("/organofinanciador")
    public ResponseEntity<?> create(@RequestBody OrganoFinanciador organoFinanciador) {
        
        OrganoFinanciador organoFinanciadorNew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            organoFinanciadorNew = organoFinanciadorService.save(organoFinanciador);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("organoFinanciador", organoFinanciadorNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/organofinanciador/{id}")
    public ResponseEntity<?> update (@RequestBody OrganoFinanciador organoFinanciador, @PathVariable Long id){
        
        OrganoFinanciador organoFinanciadorActual = organoFinanciadorService.findById(id);
        OrganoFinanciador organoFinanciadorUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (organoFinanciadorActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            organoFinanciadorActual.setCodigo(organoFinanciador.getCodigo());
            organoFinanciadorActual.setDescripcion(organoFinanciador.getDescripcion());
            organoFinanciadorActual.setIdOrganoFinanciador(organoFinanciador.getIdOrganoFinanciador());

            organoFinanciadorUpdate = organoFinanciadorService.save(organoFinanciadorActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("organoFinanciador", organoFinanciadorUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
