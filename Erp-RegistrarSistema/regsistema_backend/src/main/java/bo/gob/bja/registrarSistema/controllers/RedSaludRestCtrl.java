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
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IRedSaludService;

@RestController
@RequestMapping("/api")
public class RedSaludRestCtrl {
    
    @Autowired
    private IRedSaludService redSaludService;
    
    @GetMapping("/redSalud")
    public List<RedSalud> index(){
        return redSaludService.findAll();
    }

    @GetMapping("/redSalud/activos/{minicipio}")
    public List<RedSalud> redSaludActivosPorDepartamento(@PathVariable Municipio municipio){
        return redSaludService.findByMunicipioAndEstadoTrue(municipio);
    }

    @GetMapping("/redSalud/noAsignados/{idMunicipio}/{idCentroSalud}")
    public List<RedSalud> findNoAsignados(@PathVariable Long idMunicipio, @PathVariable Long idCentroSalud){
        return redSaludService.findNoAsignados(idMunicipio, idCentroSalud);
    }

    @GetMapping("/redSalud/page/{page}/{descripcion}/{departamento}")
    public Page<RedSalud> findByDescripcionAndDepartamento(@PathVariable Integer page, @PathVariable String descripcion,
        @PathVariable Departamento departamento){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return redSaludService.findByNombreRedSaludAndDepartamentoOrderByNombreRedSaludDesc(descripcion, departamento, PageRequest.of(page, 10));
    }

    @GetMapping("/redSalud/provincia/page/{page}/{descripcion}/{departamento}/{provincia}")
    public Page<RedSalud> findByDescripcionAndDepartamentoProvincia(@PathVariable Integer page, @PathVariable String descripcion,
        @PathVariable Departamento departamento, @PathVariable Provincia provincia){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return redSaludService.findByNombreRedSaludAndDepartamentoProvincia(descripcion, departamento, provincia, PageRequest.of(page, 10));
    }

    @GetMapping("/redSalud/municipio/page/{page}/{descripcion}/{departamento}/{provincia}/{municipio}")
    public Page<RedSalud> findByDescripcionAndDepartamentoProvincia(@PathVariable Integer page, @PathVariable String descripcion,
        @PathVariable Departamento departamento, @PathVariable Provincia provincia, @PathVariable Municipio municipio){
        if(descripcion.isEmpty()){
            descripcion="";
        }
        return redSaludService.findByNombreRedSaludAndDepartamentoProvinciaMunicipio(descripcion, departamento, provincia, municipio, PageRequest.of(page, 10));
    }

    @GetMapping("/redSalud/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        RedSalud redSalud = null;
        Map<String, Object> response = new HashMap<>();

        try {
            redSalud = redSaludService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (redSalud == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<RedSalud>(redSalud, HttpStatus.OK);
    }

    @PostMapping("/redSalud")
    public ResponseEntity<?> create(@RequestBody RedSalud redSalud) {

        RedSalud redSaludNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            redSaludNew = redSaludService.save(redSalud);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("redSalud", redSaludNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/redSalud/{id}")
    public ResponseEntity<?> update(@RequestBody RedSalud redSalud, @PathVariable Long id) {
        
        RedSalud redSaludActual = redSaludService.findById(id);
        RedSalud redSaludUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (redSaludActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            redSaludActual.setCodigo(redSalud.getCodigo());
            redSaludActual.setMunicipio(redSalud.getMunicipio());
            redSaludActual.setNombreRedSalud(redSalud.getNombreRedSalud());
            redSaludActual.setEstado(redSalud.getEstado());

            redSaludUpdate = redSaludService.save(redSaludActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("redSalud", redSaludUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/redSalud/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            redSaludService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
