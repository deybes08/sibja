package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entitiesDtos.ActividadBeneficiariaDTO;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import bo.gob.bja.servicios.services.IActividadBeneficiariaService;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1")
public class ActividadBeneficiariaRestCtrl {

    @Autowired
    private IActividadBeneficiariaService actividadBeneficiariaService;

    @GetMapping("/actividadBeneficiaria/{idDoctor}/{idMunicipio}/{fechaBrigada}")
    public ResponseEntity<?> actividadBeneficiaria(@PathVariable Long idDoctor, @PathVariable Long idMunicipio, @PathVariable String fechaBrigada) throws ParseException {
        Map<String, Object> response = new HashMap<>();

        Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaBrigada);

        List<ActividadBeneficiariaDTO> listado = actividadBeneficiariaService.beneficiariasHabilitadasActividades(idDoctor, idMunicipio, fecha);

        response.put("code", 200);
        response.put("message", "Consulta exitosa");
        response.put("state", "SUCCESS");
        response.put("actividadBeneficiaria", listado);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
