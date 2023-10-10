package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entitiesDtos.PaqueteHabilitadosDTO;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Paquetes Habilitados")
public class PaqueteHabilitadoRestCtrl {

    @Autowired
    private IPaqueteHabilitadoService paquetehabilitadoService;
    
    @Operation(summary = "Este endpoint devuelve un listado JSON de paquetes habilitados por beneficiaria.")
    @GetMapping("/paqueteHabilitado/{nroDocumento}/{fechaNacimiento}")
    public ResponseEntity<?> show(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento) {

        List<PaqueteHabilitadosDTO> paqueteHabilitados;
        Map<String, Object> response = new HashMap<>();

        try {
            java.sql.Date.valueOf(fechaNacimiento);
        } catch (Exception e) {
            response.put("mensaje", "La fecha de nacimiento no es válida");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (nroDocumento == null || "".equals(nroDocumento)) {
            response.put("mensaje", "El nro de documento y la fecha de nacimiento son requeridos");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } else {

        }
        //spliter
        String[] fn = fechaNacimiento.split("-");
        String anioFn = fn[2]; // anio
        String mesFn = fn[1]; // mes
        String diaFn = fn[0]; // dia

        fechaNacimiento = diaFn + "-" + mesFn + "-" + anioFn;

        LocalDate fechaNacimientoBeneficiaria = LocalDate.parse(fechaNacimiento);

        try {
            paqueteHabilitados = paquetehabilitadoService.paqueteHabilitadoASedem(nroDocumento, java.sql.Date.valueOf(fechaNacimientoBeneficiaria));

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (paqueteHabilitados == null) {
            response.put("mensaje", "El ID: ".concat(nroDocumento).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(paqueteHabilitados, HttpStatus.OK);
    }
}
