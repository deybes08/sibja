package bo.gob.bja.pbja.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.services.IBeneficiarioService;
import bo.gob.bja.pbja.services.IPaqueteService;

@RestController
@RequestMapping("/api")
public class BeneficiarioRestCtrl {

    @Autowired
    private IBeneficiarioService beneficiarioService;

    @Autowired
    private IPaqueteService paqueteService;

    @Value("${ruta.archivos}")
    private String rutaarchivos;

    @GetMapping("/beneficiario")
    public List<Beneficiario> index() {
        return beneficiarioService.findAll();
    }

    @GetMapping("/beneficiario/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Beneficiario beneficiario = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiario = beneficiarioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (beneficiario == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Beneficiario>(beneficiario, HttpStatus.OK);
    }

    @PostMapping("/beneficiario")
    public ResponseEntity<?> create(@RequestBody Beneficiario beneficiario) {

        Beneficiario beneficiarioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioNew = beneficiarioService.save(beneficiario);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("beneficiario", beneficiarioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/beneficiario/{id}")
    public ResponseEntity<?> update(@RequestBody Beneficiario beneficiario, @PathVariable Long id) {

        Beneficiario beneficiarioActual = beneficiarioService.findById(id);
        Beneficiario beneficiarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (beneficiarioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            beneficiarioActual.setDefuncion(beneficiario.getDefuncion());
            beneficiarioActual.setTipoMigrado(beneficiario.getTipoMigrado());
            beneficiarioActual.setPais(beneficiario.getPais());
            beneficiarioActual.setTipoMigrado(beneficiario.getTipoMigrado());
            beneficiarioActual.setIdBeneficiarioMigrado(beneficiario.getIdBeneficiarioMigrado());
            beneficiarioActual.setCodigoUnicoMigrado(beneficiario.getCodigoUnicoMigrado());
            beneficiarioActual.setTercerApellido(beneficiario.getTercerApellido());

            beneficiarioUpdate = beneficiarioService.save(beneficiarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("beneficiario", beneficiarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/beneficiario/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            beneficiarioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

    @GetMapping("/beneficiario/{nroDocumento}/{fechaNacimiento}")
    public List<Beneficiario> index(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento) {
        return beneficiarioService.findByDocumentoAndFechaNacimiento(nroDocumento, Date.valueOf(fechaNacimiento));
    }

    @GetMapping("/beneficiario/habilitado/{nroDocumento}/{fechaNacimiento}")
    public ResponseEntity<?> findBeneficiarioHabilitado(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento) {

        List<Beneficiario> beneficiario = null;
        BeneficiarioHabilitado beneficiarioHabilitado = new BeneficiarioHabilitado();
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiario = beneficiarioService.findByDocumentoAndFechaNacimiento(nroDocumento, Date.valueOf(fechaNacimiento));

            if (beneficiario.isEmpty()) {
                response.put("mensaje", "No se encontro ningun registro con número de documento: ".concat(nroDocumento)
                        + " y fecha de nacimiento:".concat(fechaNacimiento) + " en los datos del sistema");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            }

            List<Paquete> paquetes = paqueteService.findPaqueteByBeneficiario(beneficiario.get(0).getIdpersona());

            beneficiarioHabilitado.setNombres(beneficiario.get(0).getNombres());
            beneficiarioHabilitado.setApellido_paterno(beneficiario.get(0).getPrimerApellido());
            beneficiarioHabilitado.setApellido_materno(beneficiario.get(0).getSegundoApellido());
            beneficiarioHabilitado.setNro_celuda(beneficiario.get(0).getNroDocumento());
            beneficiarioHabilitado.setExpedido(beneficiario.get(0).getExtension());
            beneficiarioHabilitado.setPaquetes(paquetes);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "La busqueda fue exitosa");
        response.put("beneficiarioHabilitado", beneficiarioHabilitado);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
