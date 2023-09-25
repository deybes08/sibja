package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import bo.gob.bja.suppv.services.IActividadBeneficiariaService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ActividadBeneficiariaRestCtrl {

    @Autowired
    private IActividadBeneficiariaService actividadBeneficiariaService;

    @GetMapping("/actividadBeneficiaria/{idActividad}")
    public List<ActividadBeneficiaria> index(@PathVariable Integer idActividad) {
        return actividadBeneficiariaService.findByIdActividad(idActividad);
    }

    @PostMapping("/actividadBeneficiaria")
    public ResponseEntity<?> create(@RequestBody ActividadBeneficiaria actividadBeneficiaria) {

        ActividadBeneficiaria actividadBeneficiariaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            actividadBeneficiariaNew = actividadBeneficiariaService.save(actividadBeneficiaria);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("causa", actividadBeneficiariaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
