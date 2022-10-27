package bo.gob.bja.rrhhbackend.controllers;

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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.CondicionLaboral;
import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Planta;
import bo.gob.bja.rrhhbackend.entities.RecindirCondicionLaboral;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;
import bo.gob.bja.rrhhbackend.services.ICondicionLaboralService;
import bo.gob.bja.rrhhbackend.services.IContratoService;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;
import bo.gob.bja.rrhhbackend.services.IPlantaService;
import bo.gob.bja.rrhhbackend.services.IRecindirCondicionLaboralService;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api")
public class CondicionLaboralCtrl {
    
    @Autowired
    private ICondicionLaboralService condicionLaboralService;

    @Autowired
    private IFilePersonalService filePersonalService;

    @Autowired
    private IContratoService contratoService;

    @Autowired
    private IPlantaService plantaService;

    @Autowired
    private IRecindirCondicionLaboralService recindirCondicionLaboralService;

    @GetMapping("/condicionlaboral/contrato/{page}/{tipoContrato}/{filePersonal}")
    public Page<Contrato> getContratoByFuenteFinanciamientoAndFilePersonal(@PathVariable Integer page, @PathVariable TipoContrato tipoContrato, @PathVariable FilePersonal filePersonal){
        return contratoService.findByTipoContratoAndFilePersonal(tipoContrato, filePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/condicionlaboral/planta/{page}/{filePersonal}")
    public Page<Planta> getPlantaByFilePersonal(@PathVariable Integer page, @PathVariable FilePersonal filePersonal){
        return plantaService.findByFilePersonalOrderByEstadoDesc(filePersonal, PageRequest.of(page, 10));
    }
    
    @GetMapping("/condicionlaboral")
    public List<CondicionLaboral> index(){
        return condicionLaboralService.findAll();
    }

    @GetMapping("/condicionlaboral/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        CondicionLaboral condicionLaboral = null;
        Map<String, Object> response = new HashMap<>();

        try {
            condicionLaboral = condicionLaboralService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (condicionLaboral==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<CondicionLaboral>(condicionLaboral, HttpStatus.OK);
    }

    @GetMapping("/condicionlaboral/filepersonal/{empleado}")
    public ResponseEntity<?> show(@PathVariable Empleado empleado){
        
        FilePersonal filePersonal = null;
        Map<String, Object> response = new HashMap<>();

        try {
            filePersonal = filePersonalService.findByEmpleado(empleado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (filePersonal==null) {
            response.put("mensaje", "El ID: ".concat(empleado.getIdpersona().toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<FilePersonal>(filePersonal, HttpStatus.OK);
    }

    @GetMapping("/condicionlaboral/activo/{filepersonal}")
    public CondicionLaboral datoCondicionLaboral(@PathVariable FilePersonal filepersonal){
        return condicionLaboralService.findByFilePersonalAndEstadoTrue(filepersonal);
    }

    @PostMapping("/condicionlaboral/recindir")
    public ResponseEntity<?> recindir(@RequestBody RecindirCondicionLaboral recindirCondicionLaboral) {

        CondicionLaboral condicionLaboralActual = condicionLaboralService.findById(recindirCondicionLaboral.getCondicionlaboral().getIdCondicionLaboral());
        RecindirCondicionLaboral recindirCondicionLaboralNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            recindirCondicionLaboralNew = recindirCondicionLaboralService.save(recindirCondicionLaboral);

            condicionLaboralActual.setEstado(false);
            condicionLaboralService.save(condicionLaboralActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("recindirCondicionLaboral", recindirCondicionLaboralNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/condicionlaboral/contrato")
    public ResponseEntity<?> create(@RequestBody Contrato contrato) {
        Contrato contratonew = null;
        Map<String, Object> response = new HashMap<>();
        
        LocalDate hoy = LocalDate.now();
        contrato.setFechaIngreso(hoy);
        try {
            contratonew = contratoService.save(contrato);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("contrato", contratonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/condicionlaboral/contrato/{id}")
    public ResponseEntity<?> update(@RequestBody Contrato contrato, @PathVariable Long id) {
    
        Contrato contratoActual = contratoService.findById(id);
        Contrato contratoUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (contratoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            contratoActual.setNroContrato(contrato.getNroContrato());
            contratoActual.setFechaInicio(contrato.getFechaInicio());
            contratoActual.setFechaFin(contrato.getFechaFin());
            contratoActual.setOrganigramaDetalle(contrato.getOrganigramaDetalle());
            contratoActual.setOficina(contrato.getOficina());
            
            contratoUpdate = contratoService.save(contratoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("contrato", contratoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    

    @PostMapping("/condicionlaboral/planta")
    public ResponseEntity<?> createPlanta(@RequestBody Planta planta) {
        Planta plantaNew = null;
        Map<String, Object> response = new HashMap<>();
        
        LocalDate hoy = LocalDate.now();
        planta.setFechaIngreso(hoy);
        
        try {
            plantaNew = plantaService.save(planta);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("planta", plantaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/condicionlaboral/recindirplanta")
    public ResponseEntity<?> recindirPlanta(@RequestBody RecindirCondicionLaboral recindirCondicionLaboral) {

        Planta plantaActual = plantaService.findById(recindirCondicionLaboral.getCondicionlaboral().getIdCondicionLaboral());
        RecindirCondicionLaboral recindirCondicionLaboralNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            recindirCondicionLaboralNew = recindirCondicionLaboralService.save(recindirCondicionLaboral);

            plantaActual.setFechaFinalizacion(LocalDate.now());
            plantaActual.setEstado(false);
            
            plantaService.save(plantaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("recindirCondicionLaboral", recindirCondicionLaboralNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
