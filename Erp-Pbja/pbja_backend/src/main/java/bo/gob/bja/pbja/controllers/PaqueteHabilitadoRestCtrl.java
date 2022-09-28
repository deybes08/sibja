package bo.gob.bja.pbja.controllers;

import java.sql.Date;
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

import bo.gob.bja.pbja.dto.BeneficiarioHabilitado;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;
import bo.gob.bja.pbja.services.IPaqueteHabilitadoService;

@RestController
@RequestMapping("/api")
public class PaqueteHabilitadoRestCtrl {

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @GetMapping("/paqueteHabilitado")
    public List<PaqueteHabilitado> index() {
        return paqueteHabilitadoService.findAll();
    }

    @GetMapping("/paqueteHabilitado/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        PaqueteHabilitado paqueteHabilitado = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paqueteHabilitado = paqueteHabilitadoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paqueteHabilitado == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<PaqueteHabilitado>(paqueteHabilitado, HttpStatus.OK);
    }

    @GetMapping("/paqueteHabilitado/beneficiario/sedem/{nroDocumento}/{fechaNacimiento}")
    public ResponseEntity<?> show(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento) {

        List<BeneficiarioHabilitado> beneficiarioHabilitado = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioHabilitado = paqueteHabilitadoService.paqueteHabilitadoASedem(nroDocumento,
                    Date.valueOf(fechaNacimiento));
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (beneficiarioHabilitado == null) {
            response.put("mensaje", "El ID: ".concat(nroDocumento).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<List<BeneficiarioHabilitado>>(beneficiarioHabilitado, HttpStatus.OK);
    }

    @PostMapping("/paqueteHabilitado")
    public ResponseEntity<?> create(@RequestBody PaqueteHabilitado paqueteHabilitado) {

        PaqueteHabilitado paqueteHabilitadoNew = null;
        Map<String, Object> response = new HashMap<>();

        System.out.println("PaqueteHabilitado:" + paqueteHabilitado);

        if( paqueteHabilitado.getNumeroFormularioSuppv() != "" ) {
            System.out.println("Ingresooooooooooooooooooooooooooooooooooooooo");
            paqueteHabilitado.setFechaVigente(paqueteHabilitado.getControlSubsidio().getFechaControl()
                .plusDays(paqueteHabilitado.getControlSubsidio().getSubsidio().getTipoArea().getDiasLimiteRecojo()));
        }

        try {
            paqueteHabilitadoNew = paqueteHabilitadoService.save(paqueteHabilitado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("paqueteHabilitado", paqueteHabilitadoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/paqueteHabilitado/{id}")
    public ResponseEntity<?> update(@RequestBody PaqueteHabilitado paqueteHabilitado, @PathVariable Long id) {

        PaqueteHabilitado paqueteHabilitadoActual = paqueteHabilitadoService.findById(id);
        PaqueteHabilitado paqueteHabilitadoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (paqueteHabilitadoActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            paqueteHabilitadoActual.setAsignacionCentroSalud(paqueteHabilitado.getAsignacionCentroSalud());
            paqueteHabilitadoActual.setControlSubsidio(paqueteHabilitado.getControlSubsidio());
            paqueteHabilitadoActual.setNumeroFormularioSuppv(paqueteHabilitado.getNumeroFormularioSuppv());
            paqueteHabilitadoActual.setNumeroPaquete(paqueteHabilitado.getNumeroPaquete());

            paqueteHabilitadoUpdate = paqueteHabilitadoService.save(paqueteHabilitadoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("detalleCausa", paqueteHabilitadoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/paqueteHabilitado/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            paqueteHabilitadoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    // @GetMapping("/paqueteHabilitado/paquete/{Paquete}")
    // public List<Paquete> listaPaquete(@PathVariable Paquete paquete){
    // return paqueteHabilitadoService.findByPaquete(paquete);
    // }

    @GetMapping("/paqueteHabilitado/controlSubsidio/{ControlSubsidio}")
    public List<ControlSubsidio> listaControlSubsidio(@PathVariable ControlSubsidio controlSubsidio) {
        return paqueteHabilitadoService.findByControlSubsidio(controlSubsidio);
    }

    @GetMapping("/paqueteHabilitado/beneficiario/{idBeneficiario}")
    public List<PaqueteHabilitado> devPaqueteHabilitado(@PathVariable Long idBeneficiario) {
        return paqueteHabilitadoService.devPaqueteHabilitado(idBeneficiario);
    }

}
