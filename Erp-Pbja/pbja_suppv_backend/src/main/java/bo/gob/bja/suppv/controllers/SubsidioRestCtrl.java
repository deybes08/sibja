package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.services.IAsignacionTitularSuppvService;
import bo.gob.bja.suppv.services.ISubsidioService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SubsidioRestCtrl {

    @Autowired
    private ISubsidioService subsidioService;

    @Autowired
    private IAsignacionTitularSuppvService asignacionTitularSuppvService;

    @GetMapping("/subsidio/{id}")
    public Subsidio show(@PathVariable Long id) {
        return subsidioService.findById(id);
    }

    @GetMapping("/subsidio/verificarSubsidios/{idPersona}")
    public List<Subsidio> verificar(@PathVariable Long idPersona) {
        return subsidioService.verificarSubsidiosActivos(idPersona);
    }
    
    @GetMapping("/subsidio/subsidiosAsignados/{idPersona}")
    public List<Subsidio> subsidiosAsignados(@PathVariable Long idPersona) {
        return subsidioService.subsidiosAsignados(idPersona);
    }

    @PutMapping("/subsidio/finaliza/{id}")
    public ResponseEntity<?> update(@RequestBody Subsidio subsidio, @PathVariable Long id) {

        Subsidio subsidioActual = subsidioService.findById(id);
        Subsidio subsidioUpdate = null;
        AsignacionTitularSuppv asignacionTitularSuppv = asignacionTitularSuppvService.findAsignacionTitularSuppvByIdSubsidio(id);

        Map<String, Object> response = new HashMap<>();

        if (subsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            asignacionTitularSuppv.setEstado(Boolean.FALSE);
            asignacionTitularSuppvService.save(asignacionTitularSuppv);

            subsidioActual.setEstadoSubsidio("INACTIVO");
            subsidioActual.setMotivoFinalizacion(subsidio.getMotivoFinalizacion());
            subsidioActual.setFechaConclusion(subsidio.getFechaConclusion());

            subsidioUpdate = subsidioService.save(subsidioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("causa", subsidioUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
