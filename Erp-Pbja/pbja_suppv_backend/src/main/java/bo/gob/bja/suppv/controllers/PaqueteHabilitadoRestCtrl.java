package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadoDTO;
import bo.gob.bja.suppv.services.IAsignacionCentroSaludService;
import bo.gob.bja.suppv.services.IControlSubsidioService;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import bo.gob.bja.suppv.services.IUsuarioService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api")
public class PaqueteHabilitadoRestCtrl {

    @Autowired
    private IPaqueteHabilitadoService paquetehabilitadoService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private IAsignacionCentroSaludService asignacionCentroSaludService;
    
    @Autowired
    private IControlSubsidioService controlSubsidioService;

    @PostMapping("/paqueteHabilitado")
    public ResponseEntity<?> create(@RequestBody PaqueteHabilitadoDTO paqueteHabilitadoDTO) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService.findAsignacionCentroSalud(usuario.getPersona().getIdpersona(), paqueteHabilitadoDTO.getIdCentroSalud()) ;
        ControlSubsidio controlSubsidio = controlSubsidioService.findById(paqueteHabilitadoDTO.getIdControlSubsidio());
        
        PaqueteHabilitado paqueteHabilitado = new PaqueteHabilitado();
        paqueteHabilitado.setAsignacionCentroSalud(asignacionCentroSalud);
        
        paqueteHabilitado.setControlSubsidio(controlSubsidio);
        
        paqueteHabilitado.setFechaVigente(paqueteHabilitadoDTO.getFechaVigente());
        paqueteHabilitado.setNumeroFormularioSuppv(paqueteHabilitadoDTO.getNumeroFormularioSuppv());
        paqueteHabilitado.setNumeroPaquete(1);
        
        PaqueteHabilitado paqueteHabilitadoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteHabilitadoNew = paquetehabilitadoService.save(paqueteHabilitado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paqueteHabilitado", paqueteHabilitadoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
