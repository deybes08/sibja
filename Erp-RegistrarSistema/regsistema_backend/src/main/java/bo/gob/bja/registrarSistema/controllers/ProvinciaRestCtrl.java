package bo.gob.bja.registrarSistema.controllers;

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

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.services.IProvinciaService;

@RestController
@RequestMapping("/api")
public class ProvinciaRestCtrl {
    
    @Autowired
    private IProvinciaService provinciaService;
    
    @GetMapping("/provincia")
    public List<Provincia> index(){
        return provinciaService.findAll();
    }

    @GetMapping("/provincia/activos/{departamento}")
    public List<Provincia> provinciasActivosPorDepartamento(@PathVariable Departamento departamento){
        return provinciaService.findByDepartamentoAndEstadoTrue(departamento);
    }

    @GetMapping("/provincia/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Provincia provincia = null;
        Map<String, Object> response = new HashMap<>();

        try {
            provincia = provinciaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (provincia == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Provincia>(provincia, HttpStatus.OK);
    }

    @GetMapping("/provincia/page/{page}/{descripcion}/{departamento}")
    public Page<Provincia> findByDescripcionAndDepartamento(@PathVariable Integer page, @PathVariable String descripcion,
         @PathVariable Departamento departamento){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return provinciaService.findByDescripcionAndDepartamento(descripcion, departamento, PageRequest.of(page, 10));
    }

    @PostMapping("/provincia")
    public ResponseEntity<?> create(@RequestBody Provincia provincia) {

        Provincia provinciaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            provinciaNew = provinciaService.save(provincia);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("provincia", provinciaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/provincia/{id}")
    public ResponseEntity<?> update(@RequestBody Provincia provincia, @PathVariable Long id) {
        
        Provincia provinciaActual = provinciaService.findById(id);
        Provincia provinciaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (provinciaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            provinciaActual.setCodigo(provincia.getCodigo());
            provinciaActual.setDescripcion(provincia.getDescripcion());
            provinciaActual.setEstado(provincia.getEstado());
            provinciaActual.setDepartamento(provincia.getDepartamento());

            provinciaUpdate = provinciaService.save(provinciaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("provincia", provinciaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/provincia/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            provinciaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
