package bo.gob.bja.suppv.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.entities.CentroSalud;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.Embarazo;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entities.TipoArea;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.entitiesDtos.DetallePaqueteDTO;
import bo.gob.bja.suppv.entitiesDtos.PackageToActivateDTO;
import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadoDTO;
import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadoListDTO;
import bo.gob.bja.suppv.services.IAsignacionCentroSaludService;
import bo.gob.bja.suppv.services.ICentroSaludService;
import bo.gob.bja.suppv.services.IControlSubsidioService;
import bo.gob.bja.suppv.services.ICronogramaGestacionalService;
import bo.gob.bja.suppv.services.IEmbarazoService;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ITipoAreaService;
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
    private ITipoAreaService tipoAreaService;

    @Autowired
    private ICronogramaGestacionalService cronogramaService;

    @Autowired
    private ISubsidioService subsidioService;

    @Autowired
    private ICronogramaGestacionalService cronogramaGestacionalService;

    @Autowired
    private ICentroSaludService centroSaludService;

    @Autowired
    private IEmbarazoService embarazoService;



    @GetMapping("/paqueteHabilitado/detalle/{idSubsidio}")
    public List<DetallePaqueteDTO> listDetallePaqueteHabilitado(@PathVariable Long idSubsidio) {
        return paquetehabilitadoService.getDetallePaquetesHabilitados(idSubsidio);
    }

    @PostMapping("/paqueteHabilitado")
    public ResponseEntity<?> create(@RequestBody PaqueteHabilitadoDTO paqueteHabilitadoDTO) {
        Map<String, Object> response = new HashMap<>();

        if (verificarPaquete(paqueteHabilitadoDTO.getIdSubsidio()) == 0) {

            List<CronogramaGestacional> cronograma = cronogramaService
                    .findRangoPaquete(paqueteHabilitadoDTO.getIdSubsidio());

            Integer nroPaquete = cronograma.get(0).getNroPaquete();

            List<PaqueteHabilitado> paquetesHabilitados = paquetehabilitadoService.verificarPaqueteHabilitado(
                    paqueteHabilitadoDTO.getIdSubsidio(), nroPaquete);

            if (paquetesHabilitados.isEmpty()) {

                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                Usuario usuario = usuarioService.findByUsuario(auth.getName());

                TipoArea tipoArea = tipoAreaService.findById(paqueteHabilitadoDTO.getIdParametrica());

                AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService.findAsignacionCentroSalud(
                        usuario.getPersona().getIdpersona(), paqueteHabilitadoDTO.getIdCentroSalud());
                ControlSubsidio controlSubsidio = controlSubsidioService
                        .findById(paqueteHabilitadoDTO.getIdControlSubsidio());

                PaqueteHabilitado paqueteHabilitado = new PaqueteHabilitado();
                paqueteHabilitado.setAsignacionCentroSalud(asignacionCentroSalud);

                paqueteHabilitado.setControlSubsidio(controlSubsidio);

                paqueteHabilitado.setNumeroPaquete(nroPaquete);
                paqueteHabilitado.setTipoArea(tipoArea);
                //paqueteHabilitado.setFechaVigente(paqueteHabilitadoDTO.getFechaVigente());

                // Calculo de Fecha de vigencia casos Paquete 1
               // obteneiendo datos del Subsidio
                ControlSubsidio datoControlSubsidio = controlSubsidioService.findById(paqueteHabilitadoDTO.getIdControlSubsidio());
                paqueteHabilitado.setFechaVigente(calcularFechaVigenciaBack(paqueteHabilitadoDTO.getIdParametrica(), datoControlSubsidio.getFechaControl()));

                paqueteHabilitado.setMesGestacion(cronograma.get(0).getMesGestacion());
                paqueteHabilitado.setEstado("ACTIVO");
                paqueteHabilitado.setFechaDesde(cronograma.get(0).getDesde());
                paqueteHabilitado.setFechaHasta(cronograma.get(0).getHasta());
                paqueteHabilitado.setIdCentroSaludExterno(paqueteHabilitadoDTO.getIdCentroSaludExterno());

                PaqueteHabilitado paqueteHabilitadoNew = null;

                try {
                    paqueteHabilitadoNew = paquetehabilitadoService.save(paqueteHabilitado);
                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al realizar la consulta en la base de datos");
                    response.put("codigo", 0);
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                }
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("paqueteHabilitado", paqueteHabilitadoNew);
                response.put("codigo", 1);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            } else {
                PaqueteHabilitado paqueteHabilitadoActual = paquetesHabilitados.get(0);

                response.put("mensaje", "El pauquete número: " + paqueteHabilitadoActual.getNumeroPaquete()
                        + " ya se encuentra registrado");
                response.put("paqueteHabilitado", paqueteHabilitadoActual);
                response.put("codigo", 1);
                return new ResponseEntity<>(response, HttpStatus.OK);
            }

        } else {
            Integer idSubsidio = verificarPaquete(paqueteHabilitadoDTO.getIdSubsidio());
            anularSubsidioEnProceso(idSubsidio.longValue());
            response.put("mensaje", "Existe un paquete habilitado previamente");
            response.put("codigo", 2);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public Integer verificarPaquete(Long id) {
        PaqueteHabilitado paquete = paquetehabilitadoService.verificarPrimerPaquete(id);
        if (paquete != null) {
            return paquete.getControlSubsidio().getSubsidio().getIdSubsidio().intValue();
        }
        return 0;
    }

    public void anularSubsidioEnProceso(Long id) {

        Subsidio subsidioActual = subsidioService.findById(id);
        subsidioActual.setEstadoRegistro(Boolean.FALSE);
        subsidioActual.setEstadoSubsidio("ANULADO");
        subsidioActual.setFechaConclusion(LocalDate.now());
        subsidioActual.setMotivo("REGISTRO NO CONCLUIDO");

        subsidioService.save(subsidioActual);
    }

    @GetMapping("/paqueteHabilitado/calcularFechaVigencia/{id}/{fechaControl}")
    public ResponseEntity<?> calcularFecha(@PathVariable Long id, @PathVariable String fechaControl)
            throws ParseException {

        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(fechaControl);
        Map<String, Object> response = new HashMap<>();

        response.put("fechaVigente", calcularFechaVigencia(id, date));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public String calcularFechaVigencia(Long idParametrica, Date fechaControl) {

        TipoArea tipoArea = tipoAreaService.findById(idParametrica);

        int dias = tipoArea.getDiasLimiteRecojo();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fechaControl);
        calendar.add(Calendar.DATE, dias);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

        return simpleDateFormat.format(calendar.getTime());
    }

    public LocalDate calcularFechaVigenciaBack(Long idParametrica, LocalDate fechaControl) {

        TipoArea tipoArea = tipoAreaService.findById(idParametrica);
        int dias = tipoArea.getDiasLimiteRecojo();
        return  fechaControl.plusDays(dias);
    }

    @GetMapping("/paqueteHabilitado/{idSubsidio}")
    public ResponseEntity<?> getPaquetesHabilitados(@PathVariable Long idSubsidio) throws ParseException {

        List<PaqueteHabilitadoListDTO> paquetesHabilitadoListado = new ArrayList<>();

        List<PaqueteHabilitado> paquetesHabilitado = null;
        CronogramaGestacional cronogramaGestacional = null;
        Subsidio subsidio = null;

        PaqueteHabilitadoListDTO paqueteHabilitado = null;
        Map<String, Object> response = new HashMap<>();

        try {
            paquetesHabilitado = paquetehabilitadoService.findPaqueteHabilitadosBySubsidio(idSubsidio);

            subsidio = subsidioService.findById(idSubsidio);
            Boolean ultimoRegistro = false;

            for (Integer i = 4; i >= 1; i--) {
                cronogramaGestacional = cronogramaGestacionalService.findBySubsidioAndNroPaquete(subsidio, i);

                Boolean controlAdd = true;
                PaqueteHabilitadoListDTO paqueteHabilitadoData = new PaqueteHabilitadoListDTO();

                for (int j = 0; j < paquetesHabilitado.size(); j++) {

                    if (paquetesHabilitado.get(j).getNumeroPaquete().equals(i)) {
                        controlAdd = true;
                        ultimoRegistro = true;
                        paqueteHabilitadoData.setMesGestacion(cronogramaGestacional.getMesGestacion());
                        paqueteHabilitadoData.setFechaDesde(cronogramaGestacional.getDesde());
                        paqueteHabilitadoData.setFechaHasta(cronogramaGestacional.getHasta());
                        paqueteHabilitadoData.setNumeroPaquete(paquetesHabilitado.get(j).getNumeroPaquete());
                        paqueteHabilitadoData.setEstado(paquetesHabilitado.get(j).getEstado());
                        paqueteHabilitadoData
                                .setIdPaqueteHabilitado(paquetesHabilitado.get(j).getIdPaqueteHabilitado());
                        paqueteHabilitadoData
                                .setAsignacionCentroSalud(paquetesHabilitado.get(j).getAsignacionCentroSalud());
                        paqueteHabilitadoData.setControlSubsidio(paquetesHabilitado.get(j).getControlSubsidio());
                        paqueteHabilitadoData.setFechaVigente(paquetesHabilitado.get(j).getFechaVigente());
                        paqueteHabilitadoData.setTipoArea(paquetesHabilitado.get(j).getTipoArea());
                        paqueteHabilitadoData
                                .setIdCentroSaludExterno(paquetesHabilitado.get(j).getIdCentroSaludExterno());

                        paqueteHabilitadoData.setFirmado(paquetesHabilitado.get(j).getFirmado());

                        if (paquetesHabilitado.get(j).getIdCentroSaludExterno() != 0) {
                            CentroSalud centroSaludExterno = centroSaludService
                                    .findById(paquetesHabilitado.get(j).getIdCentroSaludExterno());
                            paqueteHabilitadoData
                                    .setNombreCentroSaludExterno(centroSaludExterno.getNombreCentroSalud());
                        } else {
                            paqueteHabilitadoData.setNombreCentroSaludExterno("");
                        }

                        paquetesHabilitadoListado.add(paqueteHabilitadoData);
                        break;
                    } else {
                        controlAdd = false;
                    }

                }

                if (ultimoRegistro && !controlAdd) {
                    // System.out.println("INACTIVO " + i);
                    paqueteHabilitado = new PaqueteHabilitadoListDTO();

                    paqueteHabilitado.setEstado("INACTIVO");
                    paqueteHabilitado.setNumeroPaquete(i);
                    paqueteHabilitado.setMesGestacion(cronogramaGestacional.getMesGestacion());
                    paqueteHabilitado.setFechaDesde(cronogramaGestacional.getDesde());
                    paqueteHabilitado.setFechaHasta(cronogramaGestacional.getHasta());

                    paquetesHabilitadoListado.add(paqueteHabilitado);
                }

                if (!ultimoRegistro && !controlAdd) {
                    // System.out.println("PENDIENTE " + i);
                    paqueteHabilitado = new PaqueteHabilitadoListDTO();

                    paqueteHabilitado.setEstado("PENDIENTE");
                    paqueteHabilitado.setNumeroPaquete(i);
                    paqueteHabilitado.setMesGestacion(cronogramaGestacional.getMesGestacion());
                    paqueteHabilitado.setFechaDesde(cronogramaGestacional.getDesde());
                    paqueteHabilitado.setFechaHasta(cronogramaGestacional.getHasta());
                    paquetesHabilitadoListado.add(paqueteHabilitado);
                }
            }

            Collections.sort(paquetesHabilitadoListado,
                    (o1, o2) -> o2.getNumeroPaquete().compareTo(o1.getNumeroPaquete()));
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("paquetesHabilitado", paquetesHabilitadoListado);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/paqueteHabilitado/{id}")
    public ResponseEntity<?> update(@RequestBody PaqueteHabilitadoDTO paqueteHabilitado, @PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();

        if (verificarPaqueteEntregado(paqueteHabilitado.getIdPaqueteHabilitado())) {
            response.put("mensaje", "La actualización no es permitida, el paquete ya fue entregado por SEDEM");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (cambiosPermitidos(paqueteHabilitado.getIdSubsidio())) {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Usuario usuario = usuarioService.findByUsuario(auth.getName());

            PaqueteHabilitado paqueteHabilitadoActual = paquetehabilitadoService.findByid(id);
            ControlSubsidio controlSubsidio = controlSubsidioService
                    .findById(paqueteHabilitadoActual.getControlSubsidio().getIdControlSubsidio());
            AsignacionCentroSalud asignacionCentrosalud = asignacionCentroSaludService.findAsignacionCentroSalud(
                    usuario.getPersona().getIdpersona(), paqueteHabilitado.getIdCentroSalud());
            TipoArea tipoArea = tipoAreaService.findById(paqueteHabilitado.getIdParametrica());

            PaqueteHabilitado paqueteHabilitadoUpdate = null;

            if (paqueteHabilitadoActual == null) {
                response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString())
                        .concat(" no existe en la Base de Datos"));
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
            System.out.println("paqueteHabilitado " + paqueteHabilitado);
            try {
                // dato edicion no Medico
                if(asignacionCentrosalud != null){
                    paqueteHabilitadoActual.setAsignacionCentroSalud(asignacionCentrosalud);
                }

                paqueteHabilitadoActual.setTipoArea(tipoArea);
                paqueteHabilitadoActual.setIdCentroSaludExterno(paqueteHabilitado.getIdCentroSaludExterno());

                controlSubsidio.setFechaControl(paqueteHabilitado.getFechaControl());
                controlSubsidioService.save(controlSubsidio);

                paqueteHabilitadoActual.setFechaVigente(calcularFechaVigenciaBack(paqueteHabilitado.getIdParametrica(), controlSubsidio.getFechaControl()));

                paqueteHabilitadoUpdate = paquetehabilitadoService.save(paqueteHabilitadoActual);

                // Caso: Paquete 1
                if(paqueteHabilitado.getNumeroPaquete() == 1){

                    //Fecha Inscricion
                    Embarazo embarazo = embarazoService.findEmbarazoByIdSubsidio(paqueteHabilitado.getIdSubsidio());
                    embarazo.setFechaInscripcionSistema(paqueteHabilitado.getFechaControl());
                    embarazo = embarazoService.save(embarazo);

                    //cronograma gestacional
                    Subsidio subsidio = subsidioService.findById(paqueteHabilitado.getIdSubsidio());

                    CronogramaGestacional cronogramaGestacional = cronogramaGestacionalService.findBySubsidioAndNroPaquete(subsidio, 1);
                    cronogramaGestacional.setFechaControl(paqueteHabilitado.getFechaControl());
                    cronogramaGestacional = cronogramaGestacionalService.save(cronogramaGestacional);

                }


            } catch (DataAccessException e) {
                response.put("mensaje", "Error al actualizar en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
            response.put("causa", paqueteHabilitadoUpdate);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            response.put("mensaje", "La actualización no es permitida");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/paqueteHabilitado/detalleSubsidio")
    public ResponseEntity<?> paqueteHabilitado(@RequestBody PaqueteHabilitadoDTO paquetehabilitadoDTO) {
        Map<String, Object> response = new HashMap<>();

        if (cambiosPermitidos(paquetehabilitadoDTO.getIdSubsidio())) {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Usuario usuario = usuarioService.findByUsuario(auth.getName());

            PaqueteHabilitado paqueteNew = null;
            ControlSubsidio controlSubsidioNew = null;

            ControlSubsidio controlSubsidio = new ControlSubsidio();
            PaqueteHabilitado paqueteHabilitado = new PaqueteHabilitado();

            LocalDate fechaSistema = LocalDate.now();

            try {

                if(paquetehabilitadoDTO.getFechaControl().compareTo(fechaSistema) > 0) {
                    response.put("codigo", 0);
                    response.put("mensaje", "La fecha de control no puede ser superior a la fecha Actual");
                    response.put("paqueteHabilitado", paqueteNew);
                    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
                } else {

                    List<PaqueteHabilitado> paquetesHabilitados = paquetehabilitadoService.verificarPaqueteHabilitado(
                        paquetehabilitadoDTO.getIdSubsidio(), paquetehabilitadoDTO.getNumeroPaquete());
                    
                    if (paquetesHabilitados.isEmpty()) { 
    
                        TipoArea tipoArea = tipoAreaService.findById(paquetehabilitadoDTO.getIdParametrica());
                        Subsidio subsidio = subsidioService.findById(paquetehabilitadoDTO.getIdSubsidio());
                        AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService.findAsignacionCentroSalud(
                                usuario.getPersona().getIdpersona(), paquetehabilitadoDTO.getIdCentroSalud());
        
                        controlSubsidio.setEstadoRegistro(true);
                        controlSubsidio.setEstadoControlSubsidio("HABILITADO");
                        controlSubsidio.setFechaControl(paquetehabilitadoDTO.getFechaControl());
                        controlSubsidio.setPrimeraHabilitacion(false);
                        controlSubsidio.setSubsidio(subsidio);
                        controlSubsidioNew = controlSubsidioService.save(controlSubsidio);
        
                        CronogramaGestacional cronogramaGestacional = cronogramaGestacionalService
                                .findBySubsidioAndNroPaquete(subsidio, paquetehabilitadoDTO.getNumeroPaquete());
        
                        paqueteHabilitado.setControlSubsidio(controlSubsidioNew);
                        paqueteHabilitado.setEstado("ACTIVO");

                        // Calculo de Fecha de vigencia casos Paquete 2 en adelante !

                        paqueteHabilitado.setFechaVigente(calcularFechaVigenciaBack(paquetehabilitadoDTO.getIdParametrica(), controlSubsidioNew.getFechaControl()));

                        paqueteHabilitado.setNumeroPaquete(paquetehabilitadoDTO.getNumeroPaquete());
                        paqueteHabilitado.setTipoArea(tipoArea);
                        paqueteHabilitado.setMesGestacion(cronogramaGestacional.getMesGestacion());
                        paqueteHabilitado.setFechaDesde(cronogramaGestacional.getDesde());
                        paqueteHabilitado.setFechaHasta(cronogramaGestacional.getHasta());
                        paqueteHabilitado.setAsignacionCentroSalud(asignacionCentroSalud);
                        paqueteHabilitado.setIdCentroSaludExterno(paquetehabilitadoDTO.getIdCentroSaludExterno());
                        paqueteHabilitado.setFirmado(paquetehabilitadoDTO.getFirmado());
        
                        paqueteNew = paquetehabilitadoService.save(paqueteHabilitado);
        
                        response.put("codigo", 1);
                        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                        response.put("paqueteHabilitado", paqueteNew);
                        return new ResponseEntity<>(response, HttpStatus.CREATED);
                    } else {
    
                        PaqueteHabilitado paqueteHabilitadoActual = paquetesHabilitados.get(0);
    
                        response.put("mensaje", "El pauquete número: " + paqueteHabilitadoActual.getNumeroPaquete()
                                + " ya se encuentra registrado");
                        response.put("paqueteHabilitado", paqueteHabilitadoActual);
                        response.put("codigo", 1);
                        return new ResponseEntity<>(response, HttpStatus.OK);
                    } 
                }

            } catch (DataAccessException e) {
                response.put("codigo", 0);
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("paqueteHabilitado", null);
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } else {
            response.put("codigo", 0);
            response.put("mensaje", "El registro no es permitido");
            response.put("paqueteHabilitado", null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/paqueteHabilitado/validacion")
    public ResponseEntity<?> createPaqueteSaneamiento(@RequestBody PaqueteHabilitadoDTO paqueteHabilitadoDTO) {
        Map<String, Object> response = new HashMap<>();

        if (verificarPaquete(paqueteHabilitadoDTO.getIdSubsidio()) == 0) {

            List<CronogramaGestacional> cronograma = cronogramaService
                    .findRangoPaquete(paqueteHabilitadoDTO.getIdSubsidio());
            Integer nroPaquete = cronograma.get(0).getNroPaquete();

            TipoArea tipoArea = tipoAreaService.findById(paqueteHabilitadoDTO.getIdParametrica());

            AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService
                    .findAsignacionIdCentroSaludValidacion(paqueteHabilitadoDTO.getIdCentroSalud());
            ControlSubsidio controlSubsidio = controlSubsidioService
                    .findById(paqueteHabilitadoDTO.getIdControlSubsidio());

            PaqueteHabilitado paqueteHabilitado = new PaqueteHabilitado();
            paqueteHabilitado.setAsignacionCentroSalud(asignacionCentroSalud);

            paqueteHabilitado.setControlSubsidio(controlSubsidio);

            paqueteHabilitado.setNumeroPaquete(nroPaquete);
            paqueteHabilitado.setTipoArea(tipoArea);
            paqueteHabilitado.setFechaVigente(paqueteHabilitadoDTO.getFechaVigente());
            paqueteHabilitado.setMesGestacion(cronograma.get(0).getMesGestacion());
            paqueteHabilitado.setEstado("ACTIVO");
            paqueteHabilitado.setFechaDesde(cronograma.get(0).getDesde());
            paqueteHabilitado.setFechaHasta(cronograma.get(0).getHasta());
            paqueteHabilitado.setMesGestacion(cronograma.get(0).getMesGestacion());
            paqueteHabilitado.setIdCentroSaludExterno(0L);
            paqueteHabilitado.setFirmado(Boolean.FALSE);

            PaqueteHabilitado paqueteHabilitadoNew = null;

            try {
                paqueteHabilitadoNew = paquetehabilitadoService.save(paqueteHabilitado);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("codigo", 0);
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("paqueteHabilitado", paqueteHabilitadoNew);
            response.put("codigo", 1);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            Integer idSubsidio = verificarPaquete(paqueteHabilitadoDTO.getIdSubsidio());
            anularSubsidioEnProceso(idSubsidio.longValue());
            response.put("mensaje", "Existe un paquete habilitado previamente");
            response.put("codigo", 2);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/paqueteHabilitado/validacion/detalleSubsidio")
    public ResponseEntity<?> paqueteHabilitadoSaneamiento(@RequestBody PaqueteHabilitadoDTO paquetehabilitadoDTO) {
        Map<String, Object> response = new HashMap<>();

        if (cambiosPermitidos(paquetehabilitadoDTO.getIdSubsidio())) {

            PaqueteHabilitado paqueteNew = null;
            ControlSubsidio controlSubsidioNew = null;

            ControlSubsidio controlSubsidio = new ControlSubsidio();
            PaqueteHabilitado paqueteHabilitado = new PaqueteHabilitado();

            try {
                TipoArea tipoArea = tipoAreaService.findById(paquetehabilitadoDTO.getIdParametrica());
                Subsidio subsidio = subsidioService.findById(paquetehabilitadoDTO.getIdSubsidio());
                AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService
                        .findAsignacionIdCentroSaludValidacion(paquetehabilitadoDTO.getIdCentroSalud());

                controlSubsidio.setEstadoRegistro(true);
                controlSubsidio.setEstadoControlSubsidio("HABILITADO");
                controlSubsidio.setFechaControl(paquetehabilitadoDTO.getFechaControl());
                controlSubsidio.setPrimeraHabilitacion(false);
                controlSubsidio.setSubsidio(subsidio);
                controlSubsidioNew = controlSubsidioService.save(controlSubsidio);

                CronogramaGestacional cronogramaGestacional = cronogramaGestacionalService
                        .findBySubsidioAndNroPaquete(subsidio, paquetehabilitadoDTO.getNumeroPaquete());

                paqueteHabilitado.setControlSubsidio(controlSubsidioNew);
                paqueteHabilitado.setEstado("ACTIVO");
                paqueteHabilitado.setFechaVigente(paquetehabilitadoDTO.getFechaVigente());
                paqueteHabilitado.setNumeroPaquete(paquetehabilitadoDTO.getNumeroPaquete());
                paqueteHabilitado.setTipoArea(tipoArea);
                paqueteHabilitado.setMesGestacion(cronogramaGestacional.getMesGestacion());
                paqueteHabilitado.setAsignacionCentroSalud(asignacionCentroSalud);
                paqueteHabilitado.setIdCentroSaludExterno(0L);
                paqueteHabilitado.setFirmado(Boolean.FALSE);

                paqueteNew = paquetehabilitadoService.save(paqueteHabilitado);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("causa", paqueteNew);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            response.put("mensaje", "El registro no es permitido");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
    
    @PutMapping("/paqueteHabilitado/validacion/{id}")
    public ResponseEntity<?> updatePaqueteSaneamiento(@RequestBody PaqueteHabilitadoDTO paqueteHabilitado, @PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();

        if (verificarPaqueteEntregado(paqueteHabilitado.getIdPaqueteHabilitado())) {
            response.put("mensaje", "La actualización no es permitida, el paquete ya fue entregado por SEDEM");
            response.put("codigo", 0);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        if (cambiosPermitidos(paqueteHabilitado.getIdSubsidio())) {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Usuario usuario = usuarioService.findByUsuario(auth.getName());

            PaqueteHabilitado paqueteHabilitadoActual = paquetehabilitadoService.findByid(id);
            ControlSubsidio controlSubsidio = controlSubsidioService.findById(paqueteHabilitadoActual.getControlSubsidio().getIdControlSubsidio());
            AsignacionCentroSalud asignacionCentrosalud = asignacionCentroSaludService.findAsignacionIdCentroSaludValidacion(paqueteHabilitado.getIdCentroSalud());
            TipoArea tipoArea = tipoAreaService.findById(paqueteHabilitado.getIdParametrica());

            PaqueteHabilitado paqueteHabilitadoUpdate = null;

            if (paqueteHabilitadoActual == null) {
                response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString())
                        .concat(" no existe en la Base de Datos"));
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
            System.out.println("paqueteHabilitado "+ paqueteHabilitado);
            try {
                paqueteHabilitadoActual.setFechaVigente(paqueteHabilitado.getFechaVigente());
                paqueteHabilitadoActual.setAsignacionCentroSalud(asignacionCentrosalud);
                paqueteHabilitadoActual.setTipoArea(tipoArea);
                paqueteHabilitadoActual.setIdCentroSaludExterno(paqueteHabilitado.getIdCentroSaludExterno());

                controlSubsidio.setFechaControl(paqueteHabilitado.getFechaControl());
                controlSubsidioService.save(controlSubsidio);

                paqueteHabilitadoUpdate = paquetehabilitadoService.save(paqueteHabilitadoActual);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al actualizar en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
            response.put("causa", paqueteHabilitadoUpdate);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            response.put("mensaje", "La actualización no es permitida");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public Boolean cambiosPermitidos(Long id) {
        if (subsidioService.findByIdSubsidioAndEstadoSubsidio(id, "ACTIVO") == null) {
            return false;
        }
        return true;
    }

    public Boolean verificarPaqueteEntregado(Long id) {
        if (paquetehabilitadoService.findByIdPaqueteHabilitadoAndEstado(id, "ENTREGADO") == null) {
            return false;
        }
        return true;
    }

    //Listado Paquetes en vigencia = 0, no en vigencia = 1
    @GetMapping("/paqueteHabilitado/paqueteHabilitadosVigentes/{param}")
    public ResponseEntity<?> getPaquetesHabilitadosVigentes(@PathVariable("param") Integer param)  {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        List<PackageToActivateDTO> packagesToActive = null;
        Map<String, Object> response = new HashMap<>();

        try {
            packagesToActive = paquetehabilitadoService.paquetesHabilitadoNoVigentes(auth.getName(),param);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("paquetesNoVigente", packagesToActive);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
