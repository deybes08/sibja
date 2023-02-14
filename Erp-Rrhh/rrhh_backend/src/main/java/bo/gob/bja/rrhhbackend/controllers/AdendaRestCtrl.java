package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.Adenda;
import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.services.IAdendaService;
import bo.gob.bja.rrhhbackend.services.IContratoService;

@RestController
@RequestMapping("/api")
public class AdendaRestCtrl {
    
    @Autowired
    private IAdendaService adendaService;

    @Autowired
    private IContratoService contratoService;
    
    @GetMapping("/adenda")
    public List<Adenda> index(){
        return adendaService.findAll();
    }

    @GetMapping("/adenda/byIdContrato/{contrato}")
    public List<Adenda> listAdendaByContrato (@PathVariable Contrato contrato){
        return adendaService.findByContrato(contrato);
    }

    @GetMapping("/adenda/activo/{contrato}")
    public List<Adenda> listAdendaActivoByContrato (@PathVariable Contrato contrato){
        return adendaService.findByContratoAndEstadoTrue(contrato);
    }

    @GetMapping("/adenda/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Adenda adenda = null;
        Map<String, Object> response = new HashMap<>();

        try {
            adenda = adendaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (adenda==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Adenda>(adenda, HttpStatus.OK);
    }

    @PostMapping("/adenda")
    public ResponseEntity<?> create(@RequestBody Adenda adenda) {

        Adenda adendaNew = null;
        List<Adenda> listAdendaActivos = adendaService.findByContratoAndEstadoTrue(adenda.getContrato());
        Contrato contrato = contratoService.findById(adenda.getContrato().getIdCondicionLaboral());

        Map<String, Object> response = new HashMap<>();

        if(listAdendaActivos.isEmpty()) {
            try {
                contrato.setAdenda(true);
                adenda.setFechaVigencia(adenda.getFechaFin());
                adendaNew = adendaService.save(adenda);
                contrato.setFechaVigencia(adenda.getFechaFin());
                contratoService.save(contrato);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("adenda", adendaNew);
        } else {
            response.put("status", 406);
            response.put("mensaje", "No se realizo el registro, por que tiene una adenda activa");
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/adenda/{id}")
    public ResponseEntity<?> update(@RequestBody Adenda adenda, @PathVariable Long id) {
        
        Adenda adendaActual = adendaService.findById(id);
        Adenda adendaUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (adendaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            adendaActual.setContrato(adenda.getContrato());
            adendaActual.setFechaFin(adenda.getFechaFin());
            adendaActual.setFechaInicio(adenda.getFechaInicio());
            adendaActual.setNroContratoAdenda(adenda.getNroContratoAdenda());
            adendaActual.setTipoAdenda(adenda.getTipoAdenda());
            
            adendaUpdate = adendaService.save(adendaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("adenda", adendaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/adenda/recindir/{id}")
    public ResponseEntity<?> recindirAdenda(@RequestBody Adenda adenda, @PathVariable Long id) {
        
        Adenda adendaActual = adendaService.findById(id);
        Adenda adendaUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (adendaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            adendaActual.setFechaRecindir(adenda.getFechaRecindir());
            adendaActual.setFechaVigencia(adenda.getFechaRecindir());
            adendaActual.setMotivoRecindir(adenda.getMotivoRecindir());
            adendaActual.setEstado(false);
            
            adendaUpdate = adendaService.save(adendaActual);
            contratoService.actulaizarFechaVigencia(adenda.getFechaRecindir(), adenda.getContrato().getIdCondicionLaboral());
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("adenda", adendaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/adenda/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            adendaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
