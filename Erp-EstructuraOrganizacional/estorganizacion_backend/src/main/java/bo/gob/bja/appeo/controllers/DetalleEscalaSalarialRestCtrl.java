package bo.gob.bja.appeo.controllers;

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

import bo.gob.bja.appeo.entities.DetalleEscalaSalarial;
import bo.gob.bja.appeo.entities.EscalaSalarial;
import bo.gob.bja.appeo.entities.OrganoFinanciador;
import bo.gob.bja.appeo.services.IDetalleEscalaSalarialService;
import bo.gob.bja.appeo.services.IEscalaSalarialService;

@RestController
@RequestMapping("/api")
public class DetalleEscalaSalarialRestCtrl {
    
    @Autowired
    private IDetalleEscalaSalarialService detalleEscalaSalarialService;

    @Autowired
    private IEscalaSalarialService escalaSalarialService;
    
    @GetMapping("/detalleEscalaSalarial")
    public List<DetalleEscalaSalarial> index(){
        return detalleEscalaSalarialService.findByAll();
    }

    @GetMapping("/detalleEscalaSalarial/disponibles/{idEscalaSalarial}")
    public List<DetalleEscalaSalarial> listDetalleEscalaSalarialDisponible(@PathVariable Long idEscalaSalarial){
        return detalleEscalaSalarialService.findByDetalleEscalaSalarialDisponible(idEscalaSalarial);
    }

    @GetMapping("detalleEscalaSalarial/page/{page}/{escalaSalarial}")
    public Page<DetalleEscalaSalarial> index(@PathVariable Integer page, @PathVariable EscalaSalarial escalaSalarial){
        return detalleEscalaSalarialService.findByEscalaSalarialOrderByIdDetalleEscalaSalarialDesc(escalaSalarial, PageRequest.of(page, 10));
    }

    @GetMapping("/detalleEscalaSalarial/escalasalarial/{idGestion}/{organoFinanciador}")
    public List<EscalaSalarial> escalaSalarialByGestionAndOrganoFinanciador(@PathVariable Long idGestion, @PathVariable OrganoFinanciador organoFinanciador){
        return escalaSalarialService.findByGestionIdGestionAndOrganoFinanciador(idGestion, organoFinanciador);
    }
    
    @GetMapping("detalleEscalaSalarial/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DetalleEscalaSalarial detalleEscalaSalarial = null;
        Map<String, Object> response = new HashMap<>();
        try {
            detalleEscalaSalarial = detalleEscalaSalarialService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (detalleEscalaSalarial == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<DetalleEscalaSalarial>(detalleEscalaSalarial, HttpStatus.OK);
    }
    
    
    @PostMapping("/detalleEscalaSalarial")
    public ResponseEntity<?> create(@RequestBody DetalleEscalaSalarial detalleEscalaSalarial) {
        
        DetalleEscalaSalarial detalleEscalaSalarialNew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            detalleEscalaSalarialNew = detalleEscalaSalarialService.save(detalleEscalaSalarial);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("detalleEscalaSalarial", detalleEscalaSalarialNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/detalleEscalaSalarial/{id}")
    public ResponseEntity<?> update (@RequestBody DetalleEscalaSalarial detalleEscalaSalarial, @PathVariable Long id){
        
        DetalleEscalaSalarial detalleEscalaSalarialActual = detalleEscalaSalarialService.findById(id);
        DetalleEscalaSalarial detalleEscalaSalarialUpdate = null;

        Map<String, Object> response = new HashMap<>();
        
        if (detalleEscalaSalarialActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            detalleEscalaSalarialActual.setCantidadItem(detalleEscalaSalarial.getCantidadItem());
            detalleEscalaSalarialActual.setCategorias(detalleEscalaSalarial.getCategorias());
            detalleEscalaSalarialActual.setEscalaSalarial(detalleEscalaSalarial.getEscalaSalarial());           
            detalleEscalaSalarialActual.setHaberBasico(detalleEscalaSalarial.getHaberBasico());
            detalleEscalaSalarialActual.setNivelEscalaSalarial(detalleEscalaSalarial.getNivelEscalaSalarial());

            detalleEscalaSalarialUpdate = detalleEscalaSalarialService.save(detalleEscalaSalarialActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleEscalaSalarial", detalleEscalaSalarialUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
