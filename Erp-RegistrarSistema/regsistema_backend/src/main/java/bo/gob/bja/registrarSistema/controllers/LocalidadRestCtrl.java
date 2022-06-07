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

import bo.gob.bja.registrarSistema.entities.Localidad;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.services.ILocalidadService;

@RestController
@RequestMapping("/api")
public class LocalidadRestCtrl {
    
    @Autowired
    private ILocalidadService localidadService;
    
    @GetMapping("/localidad")
    public List<Localidad> index(){
        return localidadService.findAll();
    }
    
    @GetMapping("/localidad/page/{page}/{descripcion}/{municipio}")
    public Page<Localidad> index(@PathVariable Integer page, @PathVariable String descripcion,
        @PathVariable Municipio municipio){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return localidadService.findByDescripcionAndMunicipio(
            descripcion, municipio, PageRequest.of(page, 10));
    }

    @GetMapping("/localidad/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Localidad localidad = null;
        Map<String, Object> response = new HashMap<>();

        try {
            localidad = localidadService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (localidad == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Localidad>(localidad, HttpStatus.OK);
    }

    @PostMapping("/localidad")
    public ResponseEntity<?> create(@RequestBody Localidad localidad) {

        Localidad localidadNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            localidadNew = localidadService.save(localidad);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("localidad", localidadNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/localidad/{id}")
    public ResponseEntity<?> update(@RequestBody Localidad localidad, @PathVariable Long id) {
        
        Localidad localidadActual = localidadService.findById(id);
        Localidad localidadUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (localidadActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            localidadActual.setCodigo(localidad.getCodigo());
            localidadActual.setDescripcion(localidad.getDescripcion());
            localidadActual.setEstado(localidad.getEstado());
            localidadActual.setMunicipio(localidad.getMunicipio());

            localidadUpdate = localidadService.save(localidadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("localidad", localidadUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/localidad/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            localidadService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @GetMapping("/localidad/activos/{municipio}")
    public List<Localidad> localidadesActivasPorMunicipio(@PathVariable Municipio municipio){
        return localidadService.findByMunicipioAndEstadoTrue(municipio);
    }
}
