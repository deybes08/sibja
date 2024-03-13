package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Beneficiario;
import bo.gob.bja.suppv.entities.Causa;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entities.SuspencionSubsidio;
import bo.gob.bja.suppv.entitiesDtos.FormularioDTO;
import bo.gob.bja.suppv.entitiesDtos.PersonaSedemDto;
import bo.gob.bja.suppv.entitiesDtos.ResponseSedemPersonaDTO;
import bo.gob.bja.suppv.services.ICausaService;

import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ISuspencionSubsidioService;
import java.time.Clock;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api")
public class SubsidioRestCtrl {

    @Autowired
    private ISubsidioService subsidioService;

    @Autowired
    private ICausaService causaService;

    @Autowired
    private ISuspencionSubsidioService suspencioSubsidioService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;
    
    @Autowired
    private EmbarazoRestCtrl embarazoRestCtrl;

  	//@Autowired
    //private IFormularioDTOService formularioDTOService;


    @GetMapping("/subsidio/{id}")
    public Subsidio show(@PathVariable Long id) {
        return subsidioService.findById(id);
    }

    @GetMapping("/subsidio/verificarSubsidios/{idPersona}")
    public List<Subsidio> verificar(@PathVariable Long idPersona) {
    	
    	embarazoRestCtrl.verificarSubsidioEnProceso(idPersona);
        return subsidioService.verificarSubsidiosActivos(idPersona);
    }

    @GetMapping("/subsidio/subsidiosAsignados/{idPersona}")
    public List<Subsidio> subsidiosAsignados(@PathVariable Long idPersona) {
        return subsidioService.subsidiosAsignados(idPersona);
    }

    @PutMapping("/subsidio/cambiaEstado/{id}/{estado}")
    public ResponseEntity<?> update(@RequestBody Subsidio subsidio, @PathVariable Long id, @PathVariable String estado) {
                
        Map<String, Object> response = new HashMap<>();
        
        if(cambiosPermitidos(id) && "FINALIZADO".equals(estado)){
            Subsidio subsidioActual = subsidioService.findById(id);
            Subsidio subsidioUpdate = null;        

            if (subsidioActual == null) {
                response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }

            if (verificarSubsidioCompleto(subsidio.getIdSubsidio())) {
                subsidioActual.setSubsidioCompleto(Boolean.TRUE);
            }            
            
            Clock cl = Clock.systemUTC();            
            LocalDate lt = LocalDate.now(cl);
        
            if(subsidio.getFechaConclusion().isAfter(lt)){
                response.put("mensaje", "La fecha de conclusiòn no puede ser superior a la fecha actual");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
            
            if(verificarFechaMinima(id, subsidio.getFechaConclusion())){
                response.put("mensaje", "La fecha de conclusiòn no puede ser menor a la fecha máxima de entrega del último paquete");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

            try {

                subsidioActual.setEstadoSubsidio(estado);
                subsidioActual.setMotivo(subsidio.getMotivo());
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
        }else{
            response.put("mensaje", "La actualización no es permitida");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }        
    }

    @PutMapping("/subsidio/anular/{id}")
    public ResponseEntity<?> anular(@RequestBody Subsidio subsidio, @PathVariable Long id) {

        Subsidio subsidioActual = subsidioService.findById(id);
        Subsidio subsidioUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (subsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            subsidioActual.setEstadoRegistro(Boolean.FALSE);
            subsidioActual.setEstadoSubsidio("ANULADO");
            subsidioActual.setFechaConclusion(LocalDate.now());
            subsidioActual.setMotivo(subsidio.getMotivo());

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

    @PutMapping("/subsidio/suspenderSubsidio/{idSubsidio}/{id}")
    public ResponseEntity<?> suspender(@RequestBody Subsidio subsidio, @PathVariable Long idSubsidio, @PathVariable Long id) {
        
        Map<String, Object> response = new HashMap<>();
        
        if(cambiosPermitidos(idSubsidio)){
            Subsidio subsidioActual = subsidioService.findById(idSubsidio);
            Subsidio subsidioUpdate = null;
            Causa causa = causaService.findById(id);

            SuspencionSubsidio suspencion = new SuspencionSubsidio();
            suspencion.setComprobanteCausal("");
            suspencion.setFechaSuspencion(subsidio.getFechaConclusion());
            suspencion.setSubsidio(subsidioActual);
            suspencion.setCausa(causa);        

            if (subsidioActual == null) {
                response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
            
            Clock cl = Clock.systemUTC();            
            LocalDate lt = LocalDate.now(cl);
        
            if(subsidio.getFechaConclusion().isAfter(lt)){
                response.put("mensaje", "La fecha de suspención no puede ser superior a la fecha actual");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
            
            try {
                subsidioActual.setMotivo(causa.getDescripcion());
                subsidioActual.setEstadoSubsidio("SUSPENDIDO");
                subsidioActual.setFechaConclusion(subsidio.getFechaConclusion());

                subsidioUpdate = subsidioService.save(subsidioActual);
                suspencioSubsidioService.save(suspencion);

            } catch (DataAccessException e) {
                response.put("mensaje", "Error al actualizar en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
            response.put("causa", subsidioUpdate);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }else{
            response.put("mensaje", "La actualización no es permitida");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }        
        
    }

    @PutMapping("/subsidio/finalizarPrimeraHabilitacion/{id}")
    public ResponseEntity<?> finalizarPrimeraHabilitacion(@RequestBody Subsidio subsidio, @PathVariable Long id) {

        Subsidio subsidioActual = subsidioService.findById(id);
        Subsidio subsidioUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (subsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            subsidioActual.setEstadoSubsidio("ACTIVO");
            subsidioActual.setFechaConclusion(LocalDate.now());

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

    public Boolean verificarSubsidioCompleto(Long id) {
        List<PaqueteHabilitado> paquetesHabilitados = paqueteHabilitadoService.findPaqueteHabilitadosBySubsidio(id);
        Integer contador = 0;
        for (int i = 0; i < paquetesHabilitados.size(); i++) {
            if ("ACTIVO".equals(paquetesHabilitados.get(i).getEstado())) {
                contador++;
            }
        }
        if (contador == 4) {
            return true;
        }
        return false;
    }
    
    @GetMapping("/subsidio/verificarSubsidioProcesado/{id}")
    public Subsidio verificarSubsidioProcesado(@PathVariable Long id) {
        return subsidioService.findByIdSubsidioAndEstadoSubsidio(id,"EN PROCESO");
    }
    
    public Boolean cambiosPermitidos (Long id){
        if(subsidioService.findByIdSubsidioAndEstadoSubsidio(id, "ACTIVO")==null){
            return false;
        }
        return true;
    }
    
    public Boolean verificarFechaMinima(Long id, LocalDate fechaConlusion){        
        PaqueteHabilitado paquete = paqueteHabilitadoService.getFechaUltimoPaquete(id);        
        if(paquete.getControlSubsidio().getFechaControl().isBefore(fechaConlusion)){
            return false;
        }        
        return true;
    }

     @GetMapping("/subsidio/FormulariosSuppv/{idPersona}")
		public ResponseEntity<?> findFormulariosSuppv(@PathVariable Long idPersona){
				List<FormularioDTO> formulariosSuppv = null;
			Map<String, Object> response = new HashMap<>();
	
			try {
				formulariosSuppv = subsidioService.findFormularioByIdPersona(idPersona);		
				if (formulariosSuppv.isEmpty()) {
					response.put("mensaje", "El Id de la persona : ".concat(idPersona.toString()).concat(" no tiene registros en la gestion"));
					return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
				} 
				
			} catch (DataAccessException e) {
				response.put("mensaje", "Error al realizar la consulta en la base de datos");
				response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
				return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
			}
	
			response.put("mensaje", "Se ha obtenido los datos correctamente");
			response.put("formulario", formulariosSuppv);
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
		}  	

        
    @PutMapping("/subsidio/actualizarFormulario/{id}")
    public ResponseEntity<?> updateFormulario(@RequestBody Subsidio subsidio, @PathVariable Long id) {
        Subsidio subsidioActual = subsidioService.findById(id);
        Subsidio subsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (subsidioActual == null) {
            response.put("mensaje", "Error: no se pudo editar el formulario, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        try {
            subsidioActual.setNumeroFormularioSuppv(subsidio.getNumeroFormularioSuppv());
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
