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

import bo.gob.bja.appeo.entities.EscalaSalarial;
import bo.gob.bja.appeo.entities.FuenteFinanciamiento;
import bo.gob.bja.appeo.entities.OrganoFinanciador;
import bo.gob.bja.appeo.services.IEscalaSalarialService;
import bo.gob.bja.appeo.services.IOrganoFinanciadorService;

@RestController
@RequestMapping("/api")
public class EscalaSalarialRestCtrl {
    
    @Autowired
    private IEscalaSalarialService escalaSalarialService;

    @Autowired
    private IOrganoFinanciadorService organoFinanciadorService;
    
    @GetMapping("escalaSalarial/page/{page}/{idgestion}/{descripcion}")
    public Page<EscalaSalarial> index(@PathVariable Integer page, @PathVariable String descripcion, @PathVariable Long idgestion){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return escalaSalarialService.findEscalaSalarial(descripcion, idgestion, PageRequest.of(page, 10));
    }

    @GetMapping("/escalaSalarial/organoFinaciador/{fuenteFinanciamiento}")
    public List<OrganoFinanciador> organoFinanciadorByFuenteFinanciamiento(@PathVariable FuenteFinanciamiento fuenteFinanciamiento){
        return organoFinanciadorService.findByFuenteFinanciamiento(fuenteFinanciamiento);
    }

    @GetMapping("/escalaSalarial/vigente/{organoFinanciador}")
    public EscalaSalarial escalaSalarialVigente(@PathVariable OrganoFinanciador organoFinanciador){
        return escalaSalarialService.findByEstadoAndOrganoFinanciador(organoFinanciador);
    }

    @GetMapping("escalaSalarial/page/{page}/{idGestion}")
    public Page<EscalaSalarial> listaEscalaSalarial(@PathVariable Integer page, @PathVariable Long idGestion){
        return escalaSalarialService.findByGestionIdGestion(idGestion, PageRequest.of(page, 10));
    }
    
    @PostMapping("/escalaSalarial")
    public ResponseEntity<?> create(@RequestBody EscalaSalarial escalaSalarial) {
        EscalaSalarial escalaSalarialnew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            escalaSalarialnew = escalaSalarialService.save(escalaSalarial);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("EscalaSalarial", escalaSalarialnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/escalaSalarial/{id}")
    public ResponseEntity<?> update (@RequestBody EscalaSalarial escalaSalarial, @PathVariable Long id){
        
        EscalaSalarial escalaSalarialActual = escalaSalarialService.findById(id);
        EscalaSalarial escalaSalarialUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (escalaSalarialActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            escalaSalarialActual.setDenominacion(escalaSalarial.getDenominacion());
            escalaSalarialActual.setEstado(escalaSalarial.getEstado());
            escalaSalarialActual.setFechaFin(escalaSalarial.getFechaFin());
            escalaSalarialActual.setPropio(escalaSalarial.getPropio());

            escalaSalarialUpdate = escalaSalarialService.save(escalaSalarialActual);   
            escalaSalarialService.actulaizarDetalleEscalaSalarial(escalaSalarialActual.getEstado(), escalaSalarialActual.getIdEscalaSalarial());         
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("EscalaSalarial", escalaSalarialUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/escalaSalarial/vigente")
    public List<EscalaSalarial> listaEscalaSalarialVigente(){
        return escalaSalarialService.findByEstado();
    }

}
