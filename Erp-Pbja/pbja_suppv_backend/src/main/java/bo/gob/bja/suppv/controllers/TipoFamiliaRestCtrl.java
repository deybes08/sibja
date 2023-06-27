package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.TipoFamilia;
import bo.gob.bja.suppv.services.ITipoFamiliaService;

@RestController
@RequestMapping("/api")
public class TipoFamiliaRestCtrl {
    
    @Autowired
    private ITipoFamiliaService tipoFamiliaService;
    
    @GetMapping("/tipoFamilia")
    public List<TipoFamilia> index(){
        return tipoFamiliaService.findAll();
    }

    @GetMapping("/tipoFamilia/{page}/{descripcionTipoFamilia}")
    public Page<TipoFamilia> index(@PathVariable Integer page, @PathVariable String descripcionTipoFamilia){

        if(descripcionTipoFamilia == null) { descripcionTipoFamilia = "*"; }
        
        return tipoFamiliaService.findByDescripcion(descripcionTipoFamilia, PageRequest.of(page, 10));
    }

    @GetMapping("/tipoFamilia/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoFamilia tipoFamilia = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoFamilia = tipoFamiliaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoFamilia == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoFamilia>(tipoFamilia, HttpStatus.OK);
    }

    @PostMapping("/tipoFamilia")
    public ResponseEntity<?> create(@RequestBody TipoFamilia tipoFamilia) {

        TipoFamilia tipoFamiliaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoFamiliaNew = tipoFamiliaService.save(tipoFamilia);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoFamilia", tipoFamiliaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoFamilia/{id}")
    public ResponseEntity<?> update(@RequestBody TipoFamilia tipoFamilia, @PathVariable Long id) {
        
        TipoFamilia tipoFamiliaActual = tipoFamiliaService.findById(id);
        TipoFamilia tipoFamiliaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoFamiliaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoFamiliaActual.setDescripcionTipoFamilia(tipoFamilia.getDescripcionTipoFamilia());
            tipoFamiliaActual.setEstadoRegistro(tipoFamilia.getEstadoRegistro());

            tipoFamiliaUpdate = tipoFamiliaService.save(tipoFamiliaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoFamilia", tipoFamiliaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipoFamilia/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoFamiliaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
