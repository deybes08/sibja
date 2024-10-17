package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.services.IDocumentoAsignacionService;
import bo.gob.bja.rrhhbackend.services.IMemorandumService;

@RestController
@RequestMapping("/api")
public class DocumentoAsignacionRestCtrl {
    
    @Autowired
    private IDocumentoAsignacionService documentoAsignacionService;

    @Autowired
    private IMemorandumService memorandumService;
    
    @GetMapping("/documentoAsignacion")
    public List<DocumentoAsignacion> index(){
        return documentoAsignacionService.findAll();
    }

    @GetMapping("/documentoAsignacion/activo/{medico}")
    public DocumentoAsignacion asignacionCentroSaludActivo(@PathVariable Medico medico){
        return documentoAsignacionService.findByActivoTrueAndMedico(medico);
    }

    @GetMapping("/documentoAsignacion/{page}/{idPersona}/{nroDocumentoAsignacion}")
    public Page<DocumentoAsignacion> index(@PathVariable Integer page, @PathVariable Long idPersona, @PathVariable String nroDocumentoAsignacion){
      
        if( nroDocumentoAsignacion.equals("*") ){
            nroDocumentoAsignacion = "%";
        }
        return documentoAsignacionService.findAsignacionByMemorandum(idPersona, nroDocumentoAsignacion, PageRequest.of(page, 10));
    }

    @GetMapping("/documentoAsignacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        DocumentoAsignacion documentoAsignacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            documentoAsignacion = documentoAsignacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (documentoAsignacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<DocumentoAsignacion>(documentoAsignacion, HttpStatus.OK);
    }

    @PostMapping("/documentoAsignacion")
    public ResponseEntity<?> create(@RequestBody DocumentoAsignacion documentoAsignacion) {

        DocumentoAsignacion documentoAsignacionNew = null;
        Memorandum memorandum = memorandumService.findMemorandumGrupoActivo(documentoAsignacion.getMedico().getIdpersona());

        Map<String, Object> response = new HashMap<>();

        if( memorandum != null) {
            try {
                documentoAsignacion.setMemorandum(memorandum);
                documentoAsignacionNew = documentoAsignacionService.save(documentoAsignacion);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("status", 200);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("documentoAsignacion", documentoAsignacionNew);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        } else {
            response.put("status", 204);
            response.put("mensaje", "No se encontro un memorandum activo");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        }
    }

    @PutMapping("/documentoAsignacion/{id}")
    public ResponseEntity<?> update(@RequestBody DocumentoAsignacion asignacionCentroSalud, @PathVariable Long id) {
        
        DocumentoAsignacion documentoAsignacionActual = documentoAsignacionService.findById(id);
        DocumentoAsignacion documentoAsignacionUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (documentoAsignacionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            
            documentoAsignacionActual.setActivo(asignacionCentroSalud.getActivo());
            documentoAsignacionActual.setEstadoRegistro(asignacionCentroSalud.getEstadoRegistro());
            documentoAsignacionActual.setMedico(asignacionCentroSalud.getMedico());
            documentoAsignacionActual.setNroDocumentoAsignacion(asignacionCentroSalud.getNroDocumentoAsignacion());
            documentoAsignacionActual.setFechaAsignacion(asignacionCentroSalud.getFechaAsignacion());
            documentoAsignacionUpdate = documentoAsignacionService.save(documentoAsignacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("documentoAsignacion", documentoAsignacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/documentoAsignacion/alta/{id}")
    public ResponseEntity<?> altaDocumentoAsignacion(@RequestBody DocumentoAsignacion asignacionCentroSalud, @PathVariable Long id) {
        
        DocumentoAsignacion documentoAsignacionActual = documentoAsignacionService.findById(id);
        DocumentoAsignacion documentoAsignacionActivo = documentoAsignacionService.findByActivoTrueAndMedico(asignacionCentroSalud.getMedico());
        DocumentoAsignacion documentoAsignacionUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (documentoAsignacionActual==null) {
            response.put("status", 0);
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        if (documentoAsignacionActivo!=null) {
            response.put("status", 0);
            response.put("mensaje", "Error: no se pudo dar de alta por que ya existe otro documento activo");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        }

        try {
            
            documentoAsignacionActual.setActivo(asignacionCentroSalud.getActivo());
            documentoAsignacionActual.setEstadoRegistro(asignacionCentroSalud.getEstadoRegistro());
            documentoAsignacionActual.setMedico(asignacionCentroSalud.getMedico());
            documentoAsignacionActual.setNroDocumentoAsignacion(asignacionCentroSalud.getNroDocumentoAsignacion());
            documentoAsignacionActual.setFechaAsignacion(asignacionCentroSalud.getFechaAsignacion());
            documentoAsignacionUpdate = documentoAsignacionService.save(documentoAsignacionActual);
        } catch (DataAccessException e) {
            response.put("status", 0);
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("status", 1);
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("documentoAsignacion", documentoAsignacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/documentoAsignacion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            documentoAsignacionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
    
    @PutMapping("/documentoAsignacion/finalizarAsignacion/{id}")
    public ResponseEntity<?> finalizarAsignacion(@RequestBody DocumentoAsignacion asignacionCentroSalud, @PathVariable Long id) {
        
        DocumentoAsignacion documentoAsignacionActual = documentoAsignacionService.findById(id);
        DocumentoAsignacion documentoAsignacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (documentoAsignacionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            documentoAsignacionActual.setCerrado(Boolean.TRUE);
            documentoAsignacionUpdate = documentoAsignacionService.save(documentoAsignacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("documentoAsignacion", documentoAsignacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
