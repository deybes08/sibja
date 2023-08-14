package bo.gob.bja.registrarSistema.controllers;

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

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.services.IDepartamentoService;

@RestController
@RequestMapping("/api")
public class DepartamentoRestCtrl {
    
    @Autowired
    private IDepartamentoService departamentoService;

    @GetMapping("/departamento/buscar/{buscar}")
    public List<Departamento> findByDepartamentos(@PathVariable String buscar){
        return departamentoService.findByDepartamentos(buscar);
    }
    
    @GetMapping("/departamento")
    public List<Departamento> index(){
        return departamentoService.findAll();
    }

    @GetMapping("/departamento/activos")
    public List<Departamento> departamentoActivos(){
        return departamentoService.findByEstadoTrue();
    }

    @GetMapping("/departamento/reporteActivos")
    public List<Departamento> departamentoActivosReporte(){
        List<Departamento> departamentos = departamentoService.findByEstadoTrue();
        Departamento departamento = new Departamento();

        departamento.setCodigo("0");
        departamento.setIdDepartamento(0L);
        departamento.setDescripcion("Todos");
        departamento.setEstado(true);
        departamento.setLatitud("0");
        departamento.setLongitud("0");
        departamento.setZoom(0);

        departamentos.add(0, departamento);

        return departamentos;
    }

    

    @GetMapping("/departamento/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Departamento departamento = null;
        Map<String, Object> response = new HashMap<>();

        try {
            departamento = departamentoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (departamento == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Departamento>(departamento, HttpStatus.OK);
    }

    @PostMapping("/departamento")
    public ResponseEntity<?> create(@RequestBody Departamento departamento) {

        Departamento departamentoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            departamentoNew = departamentoService.save(departamento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("departamento", departamentoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/departamento/{id}")
    public ResponseEntity<?> update(@RequestBody Departamento departamento, @PathVariable Long id) {
        
        Departamento departamentoActual = departamentoService.findById(id);
        Departamento departamentoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (departamentoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            departamentoActual.setCodigo(departamento.getCodigo());
            departamentoActual.setDescripcion(departamento.getDescripcion());
            departamentoActual.setEstado(departamento.getEstado());
            departamentoActual.setLatitud(departamento.getLatitud());
            departamentoActual.setLongitud(departamento.getLongitud());
            departamentoActual.setZoom(departamento.getZoom());
            
            departamentoUpdate = departamentoService.save(departamentoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("departamento", departamentoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/departamento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            departamentoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
        
    @GetMapping("/departamento/departamentosUsuario/{idusuario}")
    public ResponseEntity<?> departamentosUsuario(@PathVariable Long idusuario){

        List<Departamento> departamentos = null;
        Departamento departamentoBase = null;
        
        Map<String, Object> response = new HashMap<>();    
        
        try {           
            departamentos = departamentoService.departamentosAsignados(idusuario);
            departamentoBase = departamentoService.departamentosBaseTrabajo(idusuario);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        if (departamentoBase == null) {
            response.put("mensaje", "El ID: ".concat(idusuario.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }        
        
        response.put("mensaje", "Se ha obtenido correctamente los datos");
        response.put("departamentos", departamentos);        
        response.put("departamento", departamentoBase);
        
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @GetMapping("/departamento/noasignados/{idusuario}")
    public List<Departamento> departamentosSinAsignar(@PathVariable Long idusuario){
        return departamentoService.departamentoSinAsignar(idusuario);
    }
    
    @GetMapping("/departamento/infraestructura/{id}")
    public List<Departamento> departamentoActivos(@PathVariable Long id){
        return departamentoService.departamentoInfraestructura(id);
    }

}
