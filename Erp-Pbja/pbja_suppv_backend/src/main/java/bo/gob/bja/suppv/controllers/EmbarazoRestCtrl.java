package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.entities.Beneficiario;
import bo.gob.bja.suppv.entities.BeneficiarioCondicion;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.CorresponsabilidadGestante;
import bo.gob.bja.suppv.entities.Embarazo;
import bo.gob.bja.suppv.entities.Municipio;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entities.TipoBeneficiario;
import bo.gob.bja.suppv.entitiesDtos.EmbarazoDTO;
import bo.gob.bja.suppv.services.IAsignacionCentroSaludService;
import bo.gob.bja.suppv.services.IBeneficiarioCondicionService;
import bo.gob.bja.suppv.services.IBeneficiarioService;
import bo.gob.bja.suppv.services.IControlSubsidioService;
import bo.gob.bja.suppv.services.ICorresponsabilidadGestanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.services.IEmbarazoService;
import bo.gob.bja.suppv.services.IMunicipioService;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import bo.gob.bja.suppv.services.IPersonaDTOService;
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ITipoBeneficiarioService;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import bo.gob.bja.suppv.utils.Utils;

@RestController
@RequestMapping("/api")
public class EmbarazoRestCtrl {

    @Autowired
    private IEmbarazoService embarazoService;

    @Autowired
    private ITipoBeneficiarioService tipoBeneficiarioService;

    @Autowired
    private IBeneficiarioService beneficiarioService;

    @Autowired
    private IBeneficiarioCondicionService beneficiarioCondicionService;

    @Autowired
    private ISubsidioService subsidioService;

    @Autowired
    private ICorresponsabilidadGestanteService corresponsabilidadGestanteService;

    @Autowired
    private IControlSubsidioService controlSubsidioService;

    @Autowired
    private IPersonaDTOService personaService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Autowired
    private IAsignacionCentroSaludService asignacionCentroSaludService;

    @Autowired
    private IMunicipioService municipioService;
    
    @GetMapping("/embarazo/corresponsabilidades/{id}")
    public List<Embarazo> show(@PathVariable Long id) {
        return embarazoService.findEmbarazoByIdPersona(id);
    }

    @PostMapping("/embarazo")
    public synchronized ResponseEntity<?> create(@RequestBody EmbarazoDTO embarazoDTO) {

        Map<String, Object> response = new HashMap<>();
        Embarazo embarazoNew = null;
        Subsidio subsidioNew = null;
        ControlSubsidio controlSubsidioNew = null;

        if (verificarSubsidioEnProceso(embarazoDTO.getIdPersona())==0) {
            //if (verificarNroEmbarazo(embarazoDTO.getIdPersona(), embarazoDTO.getNumeroEmbarazo())) {
                try {
                    TipoBeneficiario tipoBeneficiario = tipoBeneficiarioService.findById(16L);

                    Beneficiario beneficiario = beneficiarioService.findById(embarazoDTO.getIdPersona());

                    BeneficiarioCondicion beneficiariaCondicionNew = new BeneficiarioCondicion();

                    BeneficiarioCondicion registeredBeneficiary = beneficiarioCondicionService.findBeneficiarioCondicionActive(embarazoDTO.getIdPersona());

                    Embarazo embarazo = new Embarazo();

                    if( registeredBeneficiary == null ) {

                        BeneficiarioCondicion beneficiariaCondicion = new BeneficiarioCondicion();
    
                        beneficiariaCondicion.setEstado(Boolean.TRUE);
                        beneficiariaCondicion.setEstadoRegistro(Boolean.TRUE);
                        beneficiariaCondicion.setTipoBeneficiario(tipoBeneficiario);
                        beneficiariaCondicion.setBeneficiario(beneficiario);
    
                        beneficiariaCondicionNew = beneficiarioCondicionService.save(beneficiariaCondicion);
                        embarazo.setBeneficiarioCondicion(beneficiariaCondicionNew);
                    } else {
                        embarazo.setBeneficiarioCondicion(registeredBeneficiary);
                    }
                    
                    embarazo.setAro(embarazoDTO.getAro());
                    embarazo.setFechaInscripcionSistema(LocalDate.now());
                    embarazo.setFechaUltimaMenstruacion(embarazoDTO.getFechaUltimaMenstruacion());
                    embarazo.setFechaUltimoParto(embarazoDTO.getFechaUltimoParto());
                    embarazo.setIdInscripcion(embarazoDTO.getIdInscripcion());
                    embarazo.setNumeroEmbarazo(embarazoDTO.getNumeroEmbarazo());
                    embarazo.setTalla(embarazoDTO.getTalla());
                    embarazo.setTipoEmbarazo(embarazoDTO.getTipoEmbarazo());
                    embarazo.setEstado("ACTIVO");
                    embarazoNew = embarazoService.save(embarazo);

                    CorresponsabilidadGestante corresponsabilidadGestante = new CorresponsabilidadGestante();
                    corresponsabilidadGestante.setEmbarazo(embarazo);
                    corresponsabilidadGestante.setNumeroControl(1);
                    corresponsabilidadGestante.setFechaControl(embarazoDTO.getFechaControl());
                    corresponsabilidadGestanteService.save(corresponsabilidadGestante);

                    Subsidio subsidio = new Subsidio();

                    subsidio.setEmbarazo(embarazo);
                    subsidio.setEstadoRegistro(Boolean.TRUE);
                    subsidio.setFechaHabilitacion(LocalDate.now());
                    subsidio.setIdCorresponsabilidadMigrado(embarazoDTO.getIdCorresponsabilidad());
                    subsidio.setIdMadreSuppvMigrado(beneficiario.getIdBeneficiarioMigrado());
                   // subsidio.setNumeroFormularioSuppv(obtenerNumeroFormularioSubsidio());
                    subsidio.setIdTipoEdadGestacional(embarazoDTO.getIdTipoEdadGestacional());

                    subsidioNew = subsidioService.save(subsidio);

                    ControlSubsidio controlSubsidio = new ControlSubsidio();
                    controlSubsidio.setEstadoRegistro(true);
                    controlSubsidio.setFechaControl(embarazoDTO.getFechaControl());
                    controlSubsidio.setEstadoControlSubsidio("HABILITADO");
                    controlSubsidio.setSubsidio(subsidioNew);
                    controlSubsidio.setPrimeraHabilitacion(true);

                    controlSubsidioNew = controlSubsidioService.save(controlSubsidio);

                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al realizar la consulta en la base de datos");
                    response.put("codigo", 0);
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                }
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("codigo", 1);
                response.put("embarazo", embarazoNew);
                response.put("subsidio", subsidioNew);
                response.put("controlSubsidio", controlSubsidioNew);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            // } else {
            //     response.put("mensaje", "El nro de embarazo no puede repetirse");
            //     response.put("codigo", 0);
            //     return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            // }

        } else {            
            response.put("mensaje", "Existe un registro de subsidio en proceso");
            response.put("codigo", 2);            
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

    }

    public String obtenerNumeroFormularioSubsidio() {
        Integer nro = 0;
        try {
            Subsidio subsidio = subsidioService.getNroUltimoFormulario();
            nro = Integer.valueOf(subsidio.getNumeroFormularioSuppv());
        } catch (Exception e) {
            System.out.println("error "+e);
        }
        String nroForm = padLeftZeros(Utils.generarNroFormulario(nro).toString(), 8);
        
        return nroForm;
    }
    
    public String padLeftZeros(String inputString, int length) {
        if (inputString.length() >= length) {
            return inputString;
        }
        StringBuilder sb = new StringBuilder();
        while (sb.length() < length - inputString.length()) {
            sb.append('0');
        }
        sb.append(inputString);

        return sb.toString();
    }

    public Boolean verificarNroEmbarazo(Long idPersona, Integer nroEmbarazo) {

        List<Embarazo> embarazos = embarazoService.verificarNroEmbarazo(idPersona, nroEmbarazo);
        if (!embarazos.isEmpty()) {
            return false;
        }
        return true;
    }

    public Integer verificarSubsidioEnProceso(Long id) {
        List<Subsidio> subsidios = subsidioService.verificarSubsidioEnProceso(id);
        if(!subsidios.isEmpty()){
            for (int i = 0; i < subsidios.size() ; i++) {            
            if (subsidios.get(i)!=null) {
                    anularSubsidioEnProceso(subsidios.get(i).getIdSubsidio());
                }
            }
            return 1;
        }else{
            return 0;
        }           
    }

    @GetMapping("/embarazo/getEmbarazoIdSubsidio/{id}")
    public ResponseEntity<?> getEmbarazoIdSubsidio(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("embarazo", embarazoService.findEmbarazoByIdSubsidio(id));        
        response.put("subsidio", subsidioService.findById(id));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public void anularSubsidioEnProceso(Long id) {

        Subsidio subsidioActual = subsidioService.findById(id);
        subsidioActual.setEstadoRegistro(Boolean.FALSE);
        subsidioActual.setEstadoSubsidio("ANULADO");
        subsidioActual.setFechaConclusion(LocalDate.now());
        subsidioActual.setMotivo("REGISTRO NO CONCLUIDO");

        subsidioService.save(subsidioActual);
    }

    @GetMapping("/embarazo/getEmbarazoDetalleIdSubsidio/{id}")
    public ResponseEntity<?> getEmbarazoDetalleIdSubsidio(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.findPrimerPaqueteHabilitadoBySubsidio(id);
        AsignacionCentroSalud asignacionCentroSalud = asignacionCentroSaludService.findById(paqueteHabilitado.getAsignacionCentroSalud().getIdAsignacionCentrosalud());
        Municipio municipio = municipioService.findById(asignacionCentroSalud.getCentroSalud().getMunicipio().getIdMunicipio());

        response.put("embarazo", embarazoService.findEmbarazoByIdSubsidio(id));
        response.put("subsidio", subsidioService.findById(id));
        response.put("titular", personaService.getTitularSubsidio(id));
        response.put("municipio", municipio.getDescripcion());
        response.put("provincia", municipio.getProvincia().getDescripcion());
        response.put("departamento", municipio.getProvincia().getDepartamento().getDescripcion());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
