package bo.gob.presidencia.rrhhbackend.controllers;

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

import bo.gob.presidencia.rrhhbackend.entities.Documento;
import bo.gob.presidencia.rrhhbackend.entities.Requisito;
import bo.gob.presidencia.rrhhbackend.services.IDocumentoService;
import bo.gob.presidencia.rrhhbackend.services.IRequisitoService;

@RestController
@RequestMapping("/api")
public class DocumentoRestCtrl {
    
    @Autowired
    private IDocumentoService documentoService;

    @Autowired
    private IRequisitoService requisitoService;
    
    @GetMapping("/documento")
    public List<Documento> index(){
        return documentoService.findAll();
    }

    @GetMapping("/documento/requisito")
    public List<Requisito> listaRequisito(){
        return requisitoService.findByEstadoTrue();
    }

    @GetMapping("/documento/requisito/{requisito}")
    public List<Documento> listaDocumentoByRequisito(@PathVariable Requisito requisito){
        return documentoService.findByRequisito(requisito);
    }

    @GetMapping("/documento/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Documento documento = null;
        Map<String, Object> response = new HashMap<>();

        try {
            documento = documentoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (documento==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Documento>(documento, HttpStatus.OK);
    }

    @PostMapping("/documento")
    public ResponseEntity<?> create(@RequestBody Documento documento) {

        Documento documentoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            documentoNew = documentoService.save(documento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("documento", documentoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/documento/{id}")
    public ResponseEntity<?> update(@RequestBody Documento documento, @PathVariable Long id) {
        
        Documento documentoActual = documentoService.findById(id);
        Documento documentoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (documentoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            documentoActual.setObservacion(documento.getObservacion());
            documentoActual.setEstado(documento.getEstado());

            documentoUpdate = documentoService.save(documentoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("documento", documentoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/documento/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            documentoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
