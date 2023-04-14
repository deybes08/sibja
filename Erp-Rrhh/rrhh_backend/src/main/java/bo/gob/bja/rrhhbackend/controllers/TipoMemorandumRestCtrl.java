package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.TipoMemorandum;
import bo.gob.bja.rrhhbackend.services.ITipoMemorandumService;

@RestController
@RequestMapping("/api")
public class TipoMemorandumRestCtrl {

    @Autowired
    private ITipoMemorandumService tipoMemorandumService;
    
    @GetMapping("/tipomemorandum")
    public List<TipoMemorandum> index(){
        return tipoMemorandumService.findAll();
    }

    @GetMapping("/tipomemorandum/administrativo")
    public List<TipoMemorandum> listTipoMemorandumsAdminstrativo(){
        return tipoMemorandumService.findTipoMemorandumByAdministrativos();
    }

    @GetMapping("/tipomemorandum/grupoTrue/{tipo}")
    public List<TipoMemorandum> listTipoMemorandumsGrupoTrueByTipo(@PathVariable String tipo){

        List<TipoMemorandum> tipoMemorandum;

        if(tipo.equals("medico")) {
            tipoMemorandum = tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaMedicoTrue();
        } else {
            tipoMemorandum = tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaAdministrativoTrue();
        }
        return tipoMemorandum;
    }

    @GetMapping("/tipomemorandum/grupoFalse/{tipo}")
    public List<TipoMemorandum> listTipoMemorandumsGrupoFalseByTipo(@PathVariable String tipo){

        List<TipoMemorandum> tipoMemorandum;

        if(tipo.equalsIgnoreCase("medico")) {
            tipoMemorandum = tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaMedicoTrue();
        } else {
            tipoMemorandum = tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaAdministrativoTrue();
        }
        return tipoMemorandum;
    }

    @GetMapping("/tipomemorandum/grupoTrueAndMedico")
    public List<TipoMemorandum> listTipoMemorandumsGrupoTrueAndMedico(){
        return tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaMedicoTrue();
    }

    @GetMapping("/tipomemorandum/grupoFalseAndMedico")
    public List<TipoMemorandum> listTipoMemorandumsGrupoFalseAndMedico(){
        return tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaMedicoTrue();
    }

    @GetMapping("/tipomemorandum/grupoTrueAndAdministrativo")
    public List<TipoMemorandum> listTipoMemorandumsGrupoTrueAndAdministrativo(){
        return tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaAdministrativoTrue();
    }

    @GetMapping("/tipomemorandum/grupoFalseAndAdministrativo")
    public List<TipoMemorandum> listTipoMemorandumsGrupoFalseAndAdministrativo(){
        return tipoMemorandumService.findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaAdministrativoTrue();
    }

    @GetMapping("/tipomemorandum/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoMemorandum tipoMemorandum = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoMemorandum = tipoMemorandumService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (tipoMemorandum==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoMemorandum>(tipoMemorandum, HttpStatus.OK);
    }

    @PostMapping("/tipomemorandum")
    public ResponseEntity<?> create(@RequestBody TipoMemorandum tipoMemorandum) {
        TipoMemorandum tipoMemorandumNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoMemorandumNew = tipoMemorandumService.save(tipoMemorandum);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("tipoMemorandum", tipoMemorandumNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipomemorandum/{id}")
    public ResponseEntity<?> update(@RequestBody TipoMemorandum tipoMemorandum, @PathVariable Long id) {
        
        TipoMemorandum tipoMemorandumActual = tipoMemorandumService.findById(id);
        TipoMemorandum tipoMemorandumUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoMemorandumActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoMemorandumActual.setDescripcion(tipoMemorandum.getDescripcion());
            tipoMemorandumActual.setHabilitarParaMedico(tipoMemorandum.getHabilitarParaMedico());
            tipoMemorandumActual.setGrupoAsignacion(tipoMemorandum.getGrupoAsignacion());
            tipoMemorandumActual.setHabilitarParaAdministrativo(tipoMemorandum.getHabilitarParaAdministrativo());
            tipoMemorandumActual.setVerFechaFin(tipoMemorandum.getVerFechaFin());
            tipoMemorandumActual.setAsignacionMunicipio(tipoMemorandum.getAsignacionMunicipio());

            tipoMemorandumUpdate = tipoMemorandumService.save(tipoMemorandumActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoMemorandum", tipoMemorandumUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/tipomemorandum/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoMemorandumService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
