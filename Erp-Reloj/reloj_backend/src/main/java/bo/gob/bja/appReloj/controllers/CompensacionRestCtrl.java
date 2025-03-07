package bo.gob.bja.appReloj.controllers;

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

import bo.gob.bja.appReloj.entitiesSecondary.Compensacion;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionCB;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionSP;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionScP;
import bo.gob.bja.appReloj.entitiesSecondary.CompensacionTO;
import bo.gob.bja.appReloj.services.ICompensacionCBService;
import bo.gob.bja.appReloj.services.ICompensacionSPService;
import bo.gob.bja.appReloj.services.ICompensacionScPService;
import bo.gob.bja.appReloj.services.ICompensacionService;
import bo.gob.bja.appReloj.services.ICompensacionTOService;

@RestController
@RequestMapping("/api")
public class CompensacionRestCtrl {
    
    @Autowired
    private ICompensacionService compensacionService;

    @Autowired
    private ICompensacionSPService compensacionSPService;

    @Autowired
    private ICompensacionScPService compensacionScPService;

    @Autowired
    private ICompensacionCBService compensacionCBService;

    @Autowired
    private ICompensacionTOService compensacionTOService;
    
    @GetMapping("/compensacion")
    public List<Compensacion> index(){
        return compensacionService.findAll();
    }

    @GetMapping("/compensacion/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Compensacion compensacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacion = compensacionService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (compensacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Compensacion>(compensacion, HttpStatus.OK);
    }

    @GetMapping("/compensacion/detalle/{id}")
    public ResponseEntity<?> detalleCompensacion(@PathVariable Long id){
        
        List<Compensacion> compensacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacion = compensacionService.detalleByIdCompensacion(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (compensacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<List<Compensacion>>(compensacion, HttpStatus.OK);
    }

    @GetMapping("/compensacion/sp/detalle/{id}")
    public ResponseEntity<?> detalleCompensacionSP(@PathVariable Long id){
        
        List<CompensacionSP> compensacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacion = compensacionSPService.detalleByIdCompensacion(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (compensacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<List<CompensacionSP>>(compensacion, HttpStatus.OK);
    }

    @GetMapping("/compensacion/scp/detalle/{id}")
    public ResponseEntity<?> detalleCompensacionScP(@PathVariable Long id){
        
        List<CompensacionScP> compensacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacion = compensacionScPService.detalleByIdCompensacion(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (compensacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<List<CompensacionScP>>(compensacion, HttpStatus.OK);
    }

    @GetMapping("/compensacion/cb/detalle/{id}")
    public ResponseEntity<?> detalleCompensacionCB(@PathVariable Long id){
        
        List<CompensacionCB> compensacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacion = compensacionCBService.detalleByIdCompensacion(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (compensacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<List<CompensacionCB>>(compensacion, HttpStatus.OK);
    }

    @GetMapping("/compensacion/to/detalle/{id}")
    public ResponseEntity<?> detalleCompensacionTO(@PathVariable Long id){
        
        List<CompensacionTO> compensacion = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacion = compensacionTOService.detalleByIdCompensacion(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (compensacion==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<List<CompensacionTO>>(compensacion, HttpStatus.OK);
    }

    @PostMapping("/compensacion")
    public ResponseEntity<?> create(@RequestBody Compensacion compensacion) {
        
        Compensacion compensacionNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacionNew = compensacionService.save(compensacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("compensacion", compensacionNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/compensacion/sp")
    public ResponseEntity<?> createSP(@RequestBody CompensacionSP compensacionSP) {
        
        CompensacionSP compensacionSPNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacionSPNew = compensacionSPService.save(compensacionSP);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("compensacion", compensacionSPNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/compensacion/scp")
    public ResponseEntity<?> createScP(@RequestBody CompensacionScP compensacionScP) {
        
        CompensacionScP compensacionSPNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacionSPNew = compensacionScPService.save(compensacionScP);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("compensacion", compensacionSPNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/compensacion/cb")
    public ResponseEntity<?> createCB(@RequestBody CompensacionCB compensacionCB) {
        
        CompensacionCB compensacionCBNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacionCBNew = compensacionCBService.save(compensacionCB);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("compensacion", compensacionCBNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/compensacion/to")
    public ResponseEntity<?> createTO(@RequestBody CompensacionTO compensacionTO) {
        
        CompensacionTO compensacionTONew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            compensacionTONew = compensacionTOService.save(compensacionTO);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("compensacion", compensacionTONew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/compensacion/{id}")
    public ResponseEntity<?> update(@RequestBody Compensacion compensacion, @PathVariable Long id) {
        
        Compensacion compensacionActual = compensacionService.findById(id);
        Compensacion compensacionUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (compensacionActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            compensacionActual.setFecha(compensacion.getFecha());

            compensacionUpdate = compensacionService.save(compensacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("compensacion", compensacionUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/compensacion/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            compensacionService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
