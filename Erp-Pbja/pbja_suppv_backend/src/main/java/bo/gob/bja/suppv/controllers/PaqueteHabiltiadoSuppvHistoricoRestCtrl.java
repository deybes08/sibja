package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.PaqueteHabiltiadoSuppvHistorico;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IPaqueteHabiltiadoSuppvHistoricoService;
import bo.gob.bja.suppv.services.IUsuarioService;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api")
public class PaqueteHabiltiadoSuppvHistoricoRestCtrl {
    
    @Autowired
    private IPaqueteHabiltiadoSuppvHistoricoService paqueteService;

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/paqueteHistorico/persona/{id}")
    public List<PaqueteHabiltiadoSuppvHistorico> index(@PathVariable Long id) {

        List<PaqueteHabiltiadoSuppvHistorico> paqueteHabiltiadoSuppvHistorico = paqueteService.findPaquetesByPersonaPostgres(id);
        return paqueteHabiltiadoSuppvHistorico;
    }
    
    @GetMapping("/paqueteHistorico/usuario")
    public List<PaqueteHabiltiadoSuppvHistorico> listPaqueteByUsuario() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        
        List<PaqueteHabiltiadoSuppvHistorico> paqueteHabiltiadoSuppvHistorico = paqueteService.findPaquetesByUsuario(usuario.getUsuario());
        return paqueteHabiltiadoSuppvHistorico;
    }

    @GetMapping("/paqueteHistorico/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        PaqueteHabiltiadoSuppvHistorico paqueteHistorico = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteHistorico = paqueteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paqueteHistorico == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(paqueteHistorico, HttpStatus.OK);
    }

    @PostMapping("/paqueteHistorico")
    public ResponseEntity<?> create(@RequestBody PaqueteHabiltiadoSuppvHistorico paqueteHabiltiadoSuppvHistorico) {
                
        PaqueteHabiltiadoSuppvHistorico paqueteHabiltiadoSuppvHistoricoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteHabiltiadoSuppvHistoricoNew = paqueteService.save(paqueteHabiltiadoSuppvHistorico);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("status", 201);
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paqueteHabilitado", paqueteHabiltiadoSuppvHistoricoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/paqueteHistorico/update/{id}")
    public ResponseEntity<?> updateActivity(@RequestBody PaqueteHabiltiadoSuppvHistorico paqueteHabiltiadoSuppvHistorico, @PathVariable Long id) {

        PaqueteHabiltiadoSuppvHistorico paqueteHabilitadoSuppvHistoricoActual = paqueteService.findById(id);
        PaqueteHabiltiadoSuppvHistorico paqueteHabilitadoSuppvHistoricoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (paqueteHabilitadoSuppvHistoricoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        
        paqueteHabilitadoSuppvHistoricoActual.setFechaEntrega(paqueteHabiltiadoSuppvHistorico.getFechaEntrega());
        paqueteHabilitadoSuppvHistoricoActual.setMesGestacion(paqueteHabiltiadoSuppvHistorico.getMesGestacion());
        paqueteHabilitadoSuppvHistoricoActual.setNroFormulario(paqueteHabiltiadoSuppvHistorico.getNroFormulario());
        paqueteHabilitadoSuppvHistoricoActual.setSeguimiento(paqueteHabiltiadoSuppvHistorico.getSeguimiento());
        paqueteHabilitadoSuppvHistoricoActual.setTipoArea(paqueteHabiltiadoSuppvHistorico.getTipoArea());
        paqueteHabilitadoSuppvHistoricoActual.setNroPaquete(paqueteHabiltiadoSuppvHistorico.getNroPaquete());
        paqueteHabilitadoSuppvHistoricoActual.setDepartamento(paqueteHabiltiadoSuppvHistorico.getDepartamento());
        paqueteHabilitadoSuppvHistoricoActual.setTomo(paqueteHabiltiadoSuppvHistorico.getTomo());
        paqueteHabilitadoSuppvHistoricoActual.setPuntoDistribucionHistorico(paqueteHabiltiadoSuppvHistorico.getPuntoDistribucionHistorico());

        try {

            paqueteHabilitadoSuppvHistoricoUpdate = paqueteService.save(paqueteHabilitadoSuppvHistoricoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("paquete", paqueteHabilitadoSuppvHistoricoUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/paqueteHistorico/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            paqueteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
