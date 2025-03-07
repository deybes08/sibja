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

import bo.gob.bja.appReloj.entitiesSecondary.Justificativo;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoCB;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoSP;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoScP;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoTO;
import bo.gob.bja.appReloj.services.IJustificativoCBService;
import bo.gob.bja.appReloj.services.IJustificativoSPService;
import bo.gob.bja.appReloj.services.IJustificativoScPService;
import bo.gob.bja.appReloj.services.IJustificativoService;
import bo.gob.bja.appReloj.services.IJustificativoTOService;

@RestController
@RequestMapping("/api")
public class JustificativoRestCtrl {
    
    @Autowired
    private IJustificativoService justificativoService;

    @Autowired
    private IJustificativoSPService justificativoSPService;

    @Autowired
    private IJustificativoScPService justificativoScPService;

    @Autowired
    private IJustificativoCBService justificativoCBService;

    @Autowired
    private IJustificativoTOService justificativoTOService;
    
    @GetMapping("/justificativo")
    public List<Justificativo> index(){
        return justificativoService.findAll();
    }

    @GetMapping("/justificativo/solicitados/{id}")
    public List<Justificativo> listJustificativosSolicitados(@PathVariable Long id){
        return justificativoService.listJustificativoSolicitados(id);
    }

    @GetMapping("/justificativo/solicitados/sp/{id}")
    public List<JustificativoSP> listJustificativosSolicitadosSP(@PathVariable Long id){
        return justificativoSPService.listJustificativoSolicitados(id);
    }

    @GetMapping("/justificativo/solicitados/scp/{id}")
    public List<JustificativoScP> listJustificativosSolicitadosScP(@PathVariable Long id){
        return justificativoScPService.listJustificativoSolicitados(id);
    }

    @GetMapping("/justificativo/solicitados/cb/{id}")
    public List<JustificativoCB> listJustificativosSolicitadosCB(@PathVariable Long id){
        return justificativoCBService.listJustificativoSolicitados(id);
    }

    @GetMapping("/justificativo/solicitados/to/{id}")
    public List<JustificativoTO> listJustificativosSolicitadosTO(@PathVariable Long id){
        return justificativoTOService.listJustificativoSolicitados(id);
    }

    @GetMapping("/justificativo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Justificativo justificativo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            justificativo = justificativoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (justificativo==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Justificativo>(justificativo, HttpStatus.OK);
    }

    @PostMapping("/justificativo")
    public ResponseEntity<?> create(@RequestBody Justificativo justificativo) {
        
        Justificativo justificativoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            if(!justificativo.getTipoBoleta().getDia()) {
                justificativo.setFechaFin(justificativo.getFechaInicio());
            }

            if(justificativo.getTipoBoleta().getReposicion()) {
                justificativo.setEstado("PENDIENTE");
            } else {
                justificativo.setEstado("APROBADO");
            }
            justificativoNew = justificativoService.save(justificativo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/justificativo/sp")
    public ResponseEntity<?> createSP(@RequestBody JustificativoSP justificativoSP) {
        
        JustificativoSP justificativoSPNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            if(!justificativoSP.getTipoBoleta().getDia()) {
                justificativoSP.setFechaFin(justificativoSP.getFechaInicio());
            }

            if(justificativoSP.getTipoBoleta().getReposicion()) {
                justificativoSP.setEstado("PENDIENTE");
            } else {
                justificativoSP.setEstado("APROBADO");
            }
            justificativoSPNew = justificativoSPService.save(justificativoSP);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoSPNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/justificativo/scp")
    public ResponseEntity<?> createScP(@RequestBody JustificativoScP justificativoScP) {
        
        JustificativoScP justificativoScPNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            if(!justificativoScP.getTipoBoleta().getDia()) {
                justificativoScP.setFechaFin(justificativoScP.getFechaInicio());
            }

            if(justificativoScP.getTipoBoleta().getReposicion()) {
                justificativoScP.setEstado("PENDIENTE");
            } else {
                justificativoScP.setEstado("APROBADO");
            }
            justificativoScPNew = justificativoScPService.save(justificativoScP);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoScPNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/justificativo/cb")
    public ResponseEntity<?> createCB(@RequestBody JustificativoCB justificativoCB) {
        
        JustificativoCB justificativoCBNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            if(!justificativoCB.getTipoBoleta().getDia()) {
                justificativoCB.setFechaFin(justificativoCB.getFechaInicio());
            }

            if(justificativoCB.getTipoBoleta().getReposicion()) {
                justificativoCB.setEstado("PENDIENTE");
            } else {
                justificativoCB.setEstado("APROBADO");
            }
            justificativoCBNew = justificativoCBService.save(justificativoCB);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoCBNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/justificativo/to")
    public ResponseEntity<?> createTO(@RequestBody JustificativoTO justificativoTO) {
        
        JustificativoTO justificativoTONew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            if(!justificativoTO.getTipoBoleta().getDia()) {
                justificativoTO.setFechaFin(justificativoTO.getFechaInicio());
            }

            if(justificativoTO.getTipoBoleta().getReposicion()) {
                justificativoTO.setEstado("PENDIENTE");
            } else {
                justificativoTO.setEstado("APROBADO");
            }
            justificativoTONew = justificativoTOService.save(justificativoTO);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("justificativo", justificativoTONew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/{id}")
    public ResponseEntity<?> update(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        Justificativo justificativoActual = justificativoService.findById(id);
        Justificativo justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setEstado(justificativo.getEstado());
            justificativoActual.setHoraInicio(justificativo.getHoraInicio());
            justificativoActual.setHoraFin(justificativo.getHoraFin());

            justificativoUpdate = justificativoService.save(justificativo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/aprobar/{id}")
    public ResponseEntity<?> aprobarJustificativo(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        Justificativo justificativoActual = justificativoService.findById(id);
        Justificativo justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setEstado("APROBADO");

            justificativoUpdate = justificativoService.save(justificativoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/aprobar/sp/{id}")
    public ResponseEntity<?> aprobarJustificativoSP(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        JustificativoSP justificativoActual = justificativoSPService.findById(id);
        JustificativoSP justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setEstado("APROBADO");

            justificativoUpdate = justificativoSPService.save(justificativoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/aprobar/scp/{id}")
    public ResponseEntity<?> aprobarJustificativoScP(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        JustificativoScP justificativoActual = justificativoScPService.findById(id);
        JustificativoScP justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setEstado("APROBADO");

            justificativoUpdate = justificativoScPService.save(justificativoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/aprobar/cb/{id}")
    public ResponseEntity<?> aprobarJustificativoCB(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        JustificativoCB justificativoActual = justificativoCBService.findById(id);
        JustificativoCB justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setEstado("APROBADO");

            justificativoUpdate = justificativoCBService.save(justificativoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/justificativo/aprobar/to/{id}")
    public ResponseEntity<?> aprobarJustificativoTO(@RequestBody Justificativo justificativo, @PathVariable Long id) {
        
        JustificativoTO justificativoActual = justificativoTOService.findById(id);
        JustificativoTO justificativoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (justificativoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            justificativoActual.setEstado("APROBADO");

            justificativoUpdate = justificativoTOService.save(justificativoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("justificativo", justificativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/justificativo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            justificativoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
