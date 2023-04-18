package bo.gob.bja.suppv.controllers;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.EdadGestacional;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.services.ICronogramaGestacionalService;
import bo.gob.bja.suppv.services.IEdadGestacionalService;

@RestController
@RequestMapping("/api")
public class CronogramaGestacinalRestCtrl {

    @Autowired
    private ICronogramaGestacionalService cronogramaGestacionalService;

    @Autowired
    private IEdadGestacionalService edadGestacionalService;

    @PostMapping("/cronogramaGestacional")
    public ResponseEntity<?> show(@RequestBody ControlSubsidio controlSubsidio) {

        LocalDate fechaDesde = null;
        LocalDate fechaHasta = null;

        List<EdadGestacional> edadesGestacional = null;
        CronogramaGestacional cronogramaGestacional = new CronogramaGestacional();
        List<CronogramaGestacional> cronogramasGestacional = null;

        Map<String, Object> response = new HashMap<>();

        try {
            edadesGestacional = edadGestacionalService.findEdadGestacionalMayorCuartoMes();

            for (EdadGestacional edadGestacional : edadesGestacional) {

                fechaDesde = controlSubsidio.getSubsidio().getEmbarazo().getFechaUltimaMenstruacion().plusWeeks(edadGestacional.getSemanaInicial());
                fechaDesde.plusDays(1);

                fechaHasta = controlSubsidio.getSubsidio().getEmbarazo().getFechaUltimaMenstruacion().plusWeeks(edadGestacional.getSemanaFinal());

                cronogramaGestacional.setDesde(fechaDesde);
                cronogramaGestacional.setHasta(fechaHasta);

                if (equals(edadGestacional.getDescripcion() == "5°")) {
                    cronogramaGestacional.setNroPaquete(1);
                }

                if(equals(edadGestacional.getDescripcion() == "6°")) {
                    cronogramaGestacional.setNroPaquete(2);
                }

                if(equals(edadGestacional.getDescripcion() == "7°")) {
                    cronogramaGestacional.setNroPaquete(3);
                }

                if(equals(edadGestacional.getDescripcion() == "8°") || equals(edadGestacional.getDescripcion() == "9°")) {
                    cronogramaGestacional.setNroPaquete(4);

                    if(equals(edadGestacional.getDescripcion() == "8°")) {
                        fechaDesde = controlSubsidio.getSubsidio().getEmbarazo().getFechaUltimaMenstruacion().plusWeeks(edadGestacional.getSemanaInicial());
                        fechaDesde.plusDays(1);
                    }

                    if(equals(edadGestacional.getDescripcion() == "9°")) {
                        fechaHasta = controlSubsidio.getSubsidio().getEmbarazo().getFechaUltimaMenstruacion().plusWeeks(edadGestacional.getSemanaFinal());
                    }
                }

                if ((controlSubsidio.getFechaControl().compareTo(fechaDesde) == 0
                        || controlSubsidio.getFechaControl().compareTo(fechaDesde) > 0)
                    && (controlSubsidio.getFechaControl().compareTo(fechaHasta) == 0
                        || controlSubsidio.getFechaControl().compareTo(fechaHasta) < 0)) {
                            cronogramaGestacional.setFechaControl(controlSubsidio.getFechaControl());
                }

                cronogramasGestacional.add(cronogramaGestacional);

            }

            response.put("mensaje", "Operacion correcta");
            response.put("cronogramas", cronogramasGestacional);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
