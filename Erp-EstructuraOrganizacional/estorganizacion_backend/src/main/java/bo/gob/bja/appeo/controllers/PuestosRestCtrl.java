package bo.gob.bja.appeo.controllers;

import bo.gob.bja.appeo.entities.Puestos;
import bo.gob.bja.appeo.services.IPuestosService;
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
public class PuestosRestCtrl {
    
    @Autowired
    private IPuestosService puestoService;
    
    @GetMapping("/puestos")
    public List<Puestos> index(){
        return puestoService.findByEstadoRegistro();
    }

    @GetMapping("/puestos/byEscalaSalarial/{idEscalaSalarial}")
    public List<Puestos> puestoByEscalaSalarial(@PathVariable Long idEscalaSalarial){
        return puestoService.findPuestosByEscalaSalarial(idEscalaSalarial);
    }
    
    @GetMapping("puestos/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Puestos puesto = null;
        Map<String, Object> response = new HashMap<>();
        try {
            puesto = puestoService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (puesto == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Puestos>(puesto, HttpStatus.OK);
    }
    
    @GetMapping("puestos/page/{page}/{descripcion}")
    public Page<Puestos> index(@PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return puestoService.findPuestos(descripcion, PageRequest.of(page, 10));
    }
    
    @PostMapping("/puestos")
    public ResponseEntity<?> create(@RequestBody Puestos puesto) {
        Puestos puestonew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            puestonew = puestoService.save(puesto);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Puesto", puestonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/puestos/{id}")
    public ResponseEntity<?> update (@RequestBody Puestos puesto, @PathVariable Long id){
        
        Puestos puestoActual = puestoService.findById(id);
        Puestos puestoUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (puestoActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            puestoActual.setCodigo(puesto.getCodigo());
            puestoActual.setDescripcion(puesto.getDescripcion());
            puestoActual.setFechaInicio(puesto.getFechaInicio());
            puestoActual.setFechaFin(puesto.getFechaFin());
            puestoActual.setEstado(puesto.getEstado());
            puestoActual.setEstadoRegistro(puesto.getEstadoRegistro());            
            puestoUpdate = puestoService.save(puestoActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Puesto", puestoActual);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
}
