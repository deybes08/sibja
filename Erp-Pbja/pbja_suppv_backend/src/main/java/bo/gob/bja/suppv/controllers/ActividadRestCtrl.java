package bo.gob.bja.suppv.controllers;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

import bo.gob.bja.suppv.Parametros.ParameterBrigade;
import bo.gob.bja.suppv.entities.Actividad;
import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import bo.gob.bja.suppv.entities.Departamento;
import bo.gob.bja.suppv.entities.Gestion;
import bo.gob.bja.suppv.entities.TipoActividad;
import bo.gob.bja.suppv.services.IActividadBeneficiariaService;
import bo.gob.bja.suppv.services.IActividadService;

@RestController
@RequestMapping("/api")
public class ActividadRestCtrl {

    @Autowired
    private IActividadService actividadService;

    @Autowired
    private IActividadBeneficiariaService actividadBeneficiariaService;

    @PostMapping("/actividad/search")
    public Page<Actividad> index(@RequestBody ParameterBrigade parameterBrigade) {
                
        if("0".equals(parameterBrigade.mes)) {
            parameterBrigade.mes = "*";
        }
        
        if(parameterBrigade.departamento==null){
            parameterBrigade.departamento = new Departamento();
            parameterBrigade.departamento.setDescripcion("%");
        }else if(parameterBrigade.departamento.getIdDepartamento() == 0){
            parameterBrigade.departamento.setDescripcion("%");
        }
        
        if(parameterBrigade.tipoActividad==null || parameterBrigade.tipoActividad.idParametrica==0){
            parameterBrigade.tipoActividad = new TipoActividad();
            parameterBrigade.tipoActividad.setDescripcion("%");
        }else if(parameterBrigade.departamento.getIdDepartamento() == 0){
            parameterBrigade.tipoActividad.setDescripcion("%");
        }
        
        if(parameterBrigade.gestion==null){
            parameterBrigade.gestion = new Gestion();
            parameterBrigade.gestion.setIdGestion(4L);
        }
        
        return actividadService.findAllActividadWithPagination(parameterBrigade.mes, 
                                                                parameterBrigade.departamento.getDescripcion(), 
                                                                PageRequest.of(parameterBrigade.pagina, 10), 
                                                                parameterBrigade.gestion.getIdGestion(),
                                                                parameterBrigade.tipoActividad.getDescripcion());
    }
    
    @GetMapping("/actividad/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Actividad actividad = null;
        Map<String, Object> response = new HashMap<>();

        try {
            actividad = actividadService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (actividad == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(actividad, HttpStatus.OK);
    }

    @PostMapping("/actividad")
    public ResponseEntity<?> create(@RequestBody Actividad actividad) {
                
        Actividad actividadNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate dateSystem = LocalDate.now();
        String year = String.valueOf(dateSystem.getYear());
        
        if(actividad.getDesde().compareTo(actividad.getHasta())>0){
            response.put("status", 400);
            response.put("mensaje", "La fecha final no puede ser mayor a la fecha inicial");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        if (year.equals(actividad.getGestion().getGestion())) {
            try {
                actividadNew = actividadService.save(actividad);
            } catch (DataAccessException e) {
                response.put("status", 500);
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }
            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("causa", actividadNew);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

            
        } else {
            response.put("status", 200);
            response.put("mensaje",
                    "No es posible realizar el registro, para realizar el registro debe seleccionar la gestión actual, gracias");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @PutMapping("/actividad/finish/{id}")
    public ResponseEntity<?> finishActivity(@RequestBody Actividad actividad, @PathVariable Long id) {

        Actividad actividadActual = actividadService.findById(id);
        Actividad actividadUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (actividadActual == null) {
            response.put("status", 404);
            response.put("mensaje", "Alerta: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        List<ActividadBeneficiaria> actividades = actividadBeneficiariaService.findByActividadIdActividad(actividadActual.getIdActividad());

        if(actividades.isEmpty()){
            response.put("status", 200);
            response.put("mensaje", "No se finalizó la actividad con ID: ".concat(id.toString()).concat(" debe tener por lo menos una beneficiaria registrada"));
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        
        try {
            actividadActual.setEstadoActividad("FINALIZADO");
            actividadUpdate = actividadService.save(actividadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("status", 201);
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("causa", actividadUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/actividad/cancel/{id}")
    public ResponseEntity<?> cancelActivity(@RequestBody Actividad actividad, @PathVariable Long id) {

        Actividad actividadActual = actividadService.findById(id);
        Actividad actividadUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (actividadActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        
        actividadActual.setEstadoActividad("ANULADO");

        try {

            actividadUpdate = actividadService.save(actividadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("causa", actividadUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/actividad/update/{id}")
    public ResponseEntity<?> updateActivity(@RequestBody Actividad actividad, @PathVariable Long id) {

        Actividad actividadActual = actividadService.findById(id);
        Actividad actividadUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (actividadActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        if (actividadActual.getEstadoActividad().equals("FINALIZADO")){
            response.put("mensaje", "Warning: no se pudo editar, el ID: ".concat(id.toString()).concat(" el registro se encuentra en estado FINALIZADO"));
            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        if (actividadActual.getEstadoActividad().equals("ANULADO")){
            response.put("mensaje", "Warning: no se pudo editar, el ID: ".concat(id.toString()).concat(" el registro se encuentra en estado ANULADO"));
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        
        actividadActual.setDesde(actividad.getDesde());
        actividadActual.setHasta(actividad.getHasta());
        actividadActual.setMes(actividad.getMes());
        actividadActual.setLugar(actividad.getLugar());
        actividadActual.setNombreBrigada(actividad.getNombreBrigada());
        actividadActual.setTipoActividad(actividad.getTipoActividad());
        actividadActual.setTipoArea(actividad.getTipoArea());

        try {

            actividadUpdate = actividadService.save(actividadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("actividad", actividadUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/actividad/updateInformatico/{id}")
    public ResponseEntity<?> updateActivityInformatico(@RequestBody Actividad actividad, @PathVariable Long id) {

        Actividad actividadActual = actividadService.findById(id);
        Actividad actividadUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (actividadActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        
        actividadActual.setDesde(actividad.getDesde());
        actividadActual.setHasta(actividad.getHasta());
        actividadActual.setMes(actividad.getMes());
        actividadActual.setLugar(actividad.getLugar());
        actividadActual.setNombreBrigada(actividad.getNombreBrigada());
        actividadActual.setTipoActividad(actividad.getTipoActividad());
        actividadActual.setTipoArea(actividad.getTipoArea());

        try {

            actividadUpdate = actividadService.save(actividadActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("actividad", actividadUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/actividad/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            actividadService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
