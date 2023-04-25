package bo.gob.bja.suppv.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entities.TipoPaquete;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadoDTO;
import bo.gob.bja.suppv.services.IAsignacionCentroSaludService;
import bo.gob.bja.suppv.services.IControlSubsidioService;
import bo.gob.bja.suppv.services.ICronogramaGestacionalService;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import bo.gob.bja.suppv.services.ITipoPaqueteService;
import bo.gob.bja.suppv.services.IUsuarioService;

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

    @Autowired
    private ITipoPaqueteService tipoPaqueteService;

    @Autowired
    private ICronogramaGestacionalService cronogramaService;

    @PostMapping("/paqueteHabilitado")
    public ResponseEntity<?> create(@RequestBody PaqueteHabilitadoDTO paqueteHabilitadoDTO) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        List<CronogramaGestacional> cronograma = cronogramaService
                .findRangoPaquete(paqueteHabilitadoDTO.getIdSubsidio());
        Integer nroPaquete = cronograma.get(0).getNroPaquete();

        TipoPaquete tipoPaquete = tipoPaqueteService.findById(paqueteHabilitadoDTO.getId_tipo_paquete());

        AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService.findAsignacionCentroSalud(
                usuario.getPersona().getIdpersona(), paqueteHabilitadoDTO.getIdCentroSalud());
        ControlSubsidio controlSubsidio = controlSubsidioService.findById(paqueteHabilitadoDTO.getIdControlSubsidio());

        PaqueteHabilitado paqueteHabilitado = new PaqueteHabilitado();
        paqueteHabilitado.setAsignacionCentroSalud(asignacionCentroSalud);

        paqueteHabilitado.setControlSubsidio(controlSubsidio);

        paqueteHabilitado.setFechaVigente(paqueteHabilitadoDTO.getFechaVigente());
        paqueteHabilitado.setNumeroFormularioSuppv(paqueteHabilitadoDTO.getNumeroFormularioSuppv());
        paqueteHabilitado.setNumeroPaquete(nroPaquete);
        paqueteHabilitado.setTipoPaquete(tipoPaquete);
        paqueteHabilitado.setFechaVigente(paqueteHabilitadoDTO.getFechaVigente());
        paqueteHabilitado.setEstado("ACTIVO");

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

    @GetMapping("/paqueteHabilitado/calcularFechaVigencia/{id}/{fechaControl}")
    public ResponseEntity<?> calcularFecha(@PathVariable Long id, @PathVariable String fechaControl)
            throws ParseException {

        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(fechaControl);
        Map<String, Object> response = new HashMap<>();

        response.put("fechaVigente", calcularFechaVigencia(id, date));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public String calcularFechaVigencia(Long id_tipo_paquete, Date fechaControl) {

        int dias = 45;
        if (id_tipo_paquete == 2) {
            dias = 90;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaControl);
        calendar.add(Calendar.DATE, dias);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

        return simpleDateFormat.format(calendar.getTime());
    }

    @GetMapping("/paqueteHabilitado/{idSubsidio}")
    public ResponseEntity<?> getPaquetesHabilitados(@PathVariable Long idSubsidio) throws ParseException {

        List<PaqueteHabilitado> paquetesHabilitado = null;

        PaqueteHabilitado paqueteHabilitado = null;
        Map<String, Object> response = new HashMap<>();
        Integer indice = -1;

        try {
            paquetesHabilitado = paquetehabilitadoService.findPaqueteHabilitadosBySubsidio(idSubsidio);

            for (Integer i = 1; i <= 4; i++) {
                Boolean controlAdd = true;
                for (PaqueteHabilitado paqueteHabilitadoData : paquetesHabilitado) {
                    if (paqueteHabilitadoData.getNumeroPaquete().equals(i)) {
                        controlAdd = true;
                        indice = paqueteHabilitadoData.getNumeroPaquete();
                        break;
                    } else {
                        controlAdd = false;
                    }
                }

                if (controlAdd == false) {
                    paqueteHabilitado = new PaqueteHabilitado();

                    paqueteHabilitado.setNumeroPaquete(i);

                    if(indice.equals(-1)) {
                        paqueteHabilitado.setEstado("INACTIVO");
                    }

                    if((indice.equals(-1) == false) && i > indice) {
                        paqueteHabilitado.setEstado("PENDIENTE");
                    }

                    paquetesHabilitado.add(paqueteHabilitado);
                    controlAdd = true;
                }

            }

            Collections.sort(paquetesHabilitado, (o1, o2) -> o2.getNumeroPaquete().compareTo(o1.getNumeroPaquete()));
        } catch (DataAccessException e) {
            response.put("mensajensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("paquetesHabilitado", paquetesHabilitado);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
