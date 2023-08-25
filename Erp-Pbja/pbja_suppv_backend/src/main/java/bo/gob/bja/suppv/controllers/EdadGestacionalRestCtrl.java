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

import bo.gob.bja.suppv.entities.EdadGestacional;
import bo.gob.bja.suppv.services.IEdadGestacionalService;

@RestController
@RequestMapping("/api")
public class EdadGestacionalRestCtrl {
    
    @Autowired
    private IEdadGestacionalService edadGestacionalService;
    
    @GetMapping("/edadGestacional")
    public List<EdadGestacional> index(){
        return edadGestacionalService.findAll();
    }

    @GetMapping("/edadGestacional/mayorCuartoMes")
    public List<EdadGestacional> edadGestacionalMayorCuartoMes(){
        return edadGestacionalService.findEdadGestacionalMayorCuartoMes();
    }

    @GetMapping("/edadGestacional/page/{page}/{mesGestacion}/{idTipoEdadGestacional}")
    public Page<EdadGestacional> findByMesGestacion(@PathVariable Integer page, 
                                                    @PathVariable Long idTipoEdadGestacional,
                                                    @PathVariable String mesGestacion){

        if( mesGestacion.equals("*")) {
            mesGestacion = "%";
        }

        Page<EdadGestacional> edadGestacional = edadGestacionalService.findByMesGestacion(mesGestacion, idTipoEdadGestacional, PageRequest.of(page, 10));

        if (edadGestacional.isEmpty() && page != 0) {
            edadGestacional = edadGestacionalService.findByMesGestacion(mesGestacion, idTipoEdadGestacional, PageRequest.of(0, 10));
        }
        return edadGestacional;
    }

    @GetMapping("/edadGestacional/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        EdadGestacional edadGestacional = null;
        Map<String, Object> response = new HashMap<>();

        try {
            edadGestacional = edadGestacionalService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (edadGestacional == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<EdadGestacional>(edadGestacional, HttpStatus.OK);
    }

    @PostMapping("/edadGestacional")
    public ResponseEntity<?> create(@RequestBody EdadGestacional edadGestacional) {

        EdadGestacional edadGestacionalNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            edadGestacionalNew = edadGestacionalService.save(edadGestacional);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("edadGestacional", edadGestacionalNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/edadGestacional/{id}")
    public ResponseEntity<?> update(@RequestBody EdadGestacional edadGestacional, @PathVariable Long id) {
        
        EdadGestacional edadGestacionalActual = edadGestacionalService.findById(id);
        EdadGestacional edadGestacionalUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (edadGestacionalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            edadGestacionalActual.setAbreviatura(edadGestacional.getAbreviatura());
            edadGestacionalActual.setDescripcion(edadGestacional.getDescripcion());
            edadGestacionalActual.setEstado(edadGestacional.getEstado());
            edadGestacionalActual.setSemanaInicial(edadGestacional.getSemanaInicial());
            edadGestacionalActual.setSemanaFinal(edadGestacional.getSemanaFinal());
            edadGestacionalActual.setDiasInicial(edadGestacional.getDiasInicial());
            edadGestacionalActual.setDiasFinal(edadGestacional.getDiasFinal());

            edadGestacionalUpdate = edadGestacionalService.save(edadGestacionalActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("edadGestacional", edadGestacionalUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/edadGestacional/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            edadGestacionalService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
