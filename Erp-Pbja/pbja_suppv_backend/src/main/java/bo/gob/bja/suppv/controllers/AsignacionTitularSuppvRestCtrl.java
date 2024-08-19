package bo.gob.bja.suppv.controllers;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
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

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import bo.gob.bja.suppv.entities.Persona;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entities.Titular;
import bo.gob.bja.suppv.entitiesDtos.AsignacionTitularSuppvDTO;
import bo.gob.bja.suppv.services.IAsignacionTitularSuppvService;
import bo.gob.bja.suppv.services.IPersonaService;
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ITitularService;

@RestController
@RequestMapping("/api")
public class AsignacionTitularSuppvRestCtrl {

    @Autowired
    private IAsignacionTitularSuppvService asignacionTitularSuppvService;

    @Autowired
    private IPersonaService personaService;

    @Autowired
    private ITitularService titularService;

    @Autowired
    private ISubsidioService subsidioService;

    @PostMapping("/asignacionTitularSuppv")
    public ResponseEntity<?> create(@RequestBody AsignacionTitularSuppvDTO asignacionTitularSuppvDTO) {

        Map<String, Object> response = new HashMap<>();
        if (cambiosPermitidos(asignacionTitularSuppvDTO.getIdSubsidio())) {

            AsignacionTitularSuppv asignacionTitularRegistrado = asignacionTitularSuppvService.findTitularAsignadoRegistrado(asignacionTitularSuppvDTO.getIdPersona(), asignacionTitularSuppvDTO.getIdSubsidio());

            if(asignacionTitularRegistrado==null) {

                AsignacionTitularSuppv asignacionTitularSuppvNew = null;
                try {
                    Subsidio subsidio = subsidioService.findById(asignacionTitularSuppvDTO.getIdSubsidio());
    
                    Titular titularNew = null;
                    Titular titularRegistered = titularService.findTitularAssigned(asignacionTitularSuppvDTO.getIdPersona());
    
                    AsignacionTitularSuppv asignacionTitularSuppv = new AsignacionTitularSuppv();
    
                    if (titularRegistered == null) {
                        Persona persona = personaService.findById(asignacionTitularSuppvDTO.getIdPersona());
                        Titular titular = new Titular();
                        titular.setPersona(persona);
    
                        titularNew = titularService.save(titular);
                        asignacionTitularSuppv.setTitular(titularNew);
                    } else {
                        asignacionTitularSuppv.setTitular(titularRegistered);
                    }
    
                    AsignacionTitularSuppv titulares = asignacionTitularSuppvService.findAsignacionTitularSuppvByIdSubsidio(asignacionTitularSuppvDTO.getIdSubsidio());
                    if (titulares != null) {
                        titulares.setEstado(Boolean.FALSE);
                        asignacionTitularSuppvService.save(titulares);
                    }
    
                    asignacionTitularSuppv.setEstado(Boolean.TRUE);
                    asignacionTitularSuppv.setSubsidio(subsidio);
    
                    asignacionTitularSuppvNew = asignacionTitularSuppvService.save(asignacionTitularSuppv);
    
                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al realizar la consulta en la base de datos ");
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                }
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("asignacionTitularSuppv", asignacionTitularSuppvNew);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            } else {
                response.put("mensaje", "La persona ya se encuentra registrado como su persona autorizado");
                response.put("asignacionTitularSuppv", asignacionTitularRegistrado);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            }
        } else {
            response.put("mensaje", "La consulta no es permitida");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping("/asignacionTitularSuppv/personaAutorizada/{idSubsidio}")
    public ResponseEntity<?> createUsuario(@RequestBody Persona persona, @PathVariable Long idSubsidio) {

        Map<String, Object> response = new HashMap<>();
        if (verificaFechaNacPermitida(persona.getFechaNacimiento().toString())) {

            if (cambiosPermitidos(idSubsidio)) {

                AsignacionTitularSuppv asignacionNuevaRegistrado = asignacionTitularSuppvService.findNuevaTitularAsignadoRegistrado(persona.getNroDocumento(), idSubsidio);

                if(asignacionNuevaRegistrado==null) {
                    
                    Persona personaNew = null;
                    Titular titularNew = null;
                    Titular titular = new Titular();
                    AsignacionTitularSuppv asignacionTitularSuppvNew = null;
                    AsignacionTitularSuppv asignacionTitularSuppv = new AsignacionTitularSuppv();
    
                    try {
                        Subsidio subsidio = subsidioService.findById(idSubsidio);
    
                        AsignacionTitularSuppv titulares = asignacionTitularSuppvService.findAsignacionTitularSuppvByIdSubsidio(idSubsidio);
                        if (titulares != null) {
                            titulares.setEstado(Boolean.FALSE);
                            asignacionTitularSuppvService.save(titulares);
                        }
    
                        persona.setType_class("TITULAR");
                        personaNew = personaService.save(persona);
                        titular.setPersona(personaNew);
                        titularNew = titularService.save(titular);
                        asignacionTitularSuppv.setEstadoRegistro(Boolean.TRUE);
                        asignacionTitularSuppv.setEstado(Boolean.TRUE);
                        asignacionTitularSuppv.setTitular(titularNew);
                        asignacionTitularSuppv.setSubsidio(subsidio);
                        asignacionTitularSuppvNew = asignacionTitularSuppvService.save(asignacionTitularSuppv);
    
                    } catch (DataAccessException e) {
                        response.put("mensaje", "Error al realizar la consulta en la base de datos");
                        response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                    }
                    response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                    response.put("personaAutorizada", asignacionTitularSuppvNew);
                    return new ResponseEntity<>(response, HttpStatus.CREATED);
                } else {
                    response.put("mensaje", "La Nueva persona ya se encuentra registrado como titular");
                    response.put("personaAutorizada", asignacionNuevaRegistrado);
                    return new ResponseEntity<>(response, HttpStatus.CREATED);
                }
            } else {
                response.put("mensaje", "La consulta no es permitida");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        } else {
            response.put("mensaje", "La fecha de nacimiento no es permitada. La persona debe ser mayor de edad");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/asignacionTitularSuppv/listarAnterioresTitulares/{id}")
    public List<AsignacionTitularSuppv> listarAnterioresTitulares(@PathVariable Long id) {        
        return limpiarDuplicados(asignacionTitularSuppvService.listarAnterioresTitulares(id));
    }

    public Boolean cambiosPermitidos(Long id) {
        Subsidio subsidio = subsidioService.findById(id);
        if ("EN PROCESO".equals(subsidio.getEstadoSubsidio())) {
            return true;
        } else {
            if (subsidioService.findByIdSubsidioAndEstadoSubsidio(id, "ACTIVO") == null) {
                return false;
            }
        }
        return true;
    }

    public Boolean verificaFechaNacPermitida(String fechaNacimiento) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fechaNac = LocalDate.parse(fechaNacimiento, fmt);
        LocalDate ahora = LocalDate.now();

        Period periodo = Period.between(fechaNac, ahora);
        if (periodo.getYears() >= 18) {
            return true;
        }
        return false;
    }
    
    public List<AsignacionTitularSuppv> limpiarDuplicados (List<AsignacionTitularSuppv> listado){
        
        for (int i = 0; i < listado.size(); i++) {
            AsignacionTitularSuppv asignacion = listado.get(i);            
                if(i>1){
                    for (int j = 0; j < listado.size(); j++) {
                    if(asignacion.getTitular() == listado.get(j).getTitular()){
                        listado.remove(asignacion);
                    }
                }
            }     
        }        
        for (int i = 0; i < listado.size(); i++) {
            AsignacionTitularSuppv asignacion = listado.get(i);            
                if(i>1){
                    for (int j = 0; j < listado.size(); j++) {
                    if(asignacion.getTitular() == listado.get(j).getTitular()){
                        listado.remove(asignacion);
                    }
                }
            }  
        }
        
        return listado;
    }

}
