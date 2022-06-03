package bo.gob.bja.pbja.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.Departamento;
import bo.gob.bja.pbja.entities.PaqueteDepartamento;
import bo.gob.bja.pbja.services.IPaqueteDepartamentoService;

@RestController
@RequestMapping("/api")
public class PaqueteDepartamentoRestCtrl {
    
    @Autowired
    private IPaqueteDepartamentoService paqueteDepartamentoService;
    
    @GetMapping("/paqueteDepartamento")
    public List<PaqueteDepartamento> index(){
        return paqueteDepartamentoService.findAll();
    }

    @GetMapping("paqueteDepartamento/page/{page}/{descripcion}")
    public Page<PaqueteDepartamento> index(@PathVariable Integer page, @PathVariable String descripcion){  
        if(descripcion.isEmpty()){
            descripcion="";
        }      
        return paqueteDepartamentoService.findPaqueteDepartamentos(descripcion, PageRequest.of(page, 10));
    }

    @GetMapping("/paqueteDepartamento/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        PaqueteDepartamento paqueteDepartamento = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteDepartamento = paqueteDepartamentoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paqueteDepartamento == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<PaqueteDepartamento>(paqueteDepartamento, HttpStatus.OK);
    }

    @PostMapping("/paqueteDepartamento")
    public ResponseEntity<?> create(@RequestBody PaqueteDepartamento paqueteDepartamento) {

        PaqueteDepartamento paqueteDepartamentoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteDepartamentoNew = paqueteDepartamentoService.save(paqueteDepartamento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paqueteDepartamento", paqueteDepartamentoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/paqueteDepartamento/{id}")
    public ResponseEntity<?> update(@RequestBody PaqueteDepartamento paqueteDepartamento, @PathVariable Long id) {
        
        PaqueteDepartamento paqueteDepartamentoActual = paqueteDepartamentoService.findById(id);
        PaqueteDepartamento paqueteDepartamentoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (paqueteDepartamentoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            paqueteDepartamentoActual.setEstado(paqueteDepartamento.getEstado());
            paqueteDepartamentoActual.setDepartamento(paqueteDepartamento.getDepartamento());
            paqueteDepartamentoActual.setPaquete(paqueteDepartamento.getPaquete());
            paqueteDepartamentoUpdate = paqueteDepartamentoService.save(paqueteDepartamentoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("causa", paqueteDepartamentoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/paqueteDepartamento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            paqueteDepartamentoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/paqueteDepartamento/listaPaquetes/{paquete}")
    public List<PaqueteDepartamento> listaPaquetes(@PathVariable Paquete paquete){
        return paqueteDepartamentoService.findByPaquete(paquete);
    }

    @GetMapping("/paqueteDepartamento/listaPorDepartamento/{idDepartamento}")
    public List<PaqueteDepartamento> listaPorDepartamento(@PathVariable Long idDepartamento){
        return paqueteDepartamentoService.findByDepartamentoIdDepartamento(idDepartamento);
    }
}