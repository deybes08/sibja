package bo.gob.bja.appReloj.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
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

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployee;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeCB;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeScP;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeSp;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeTO;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeCBService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeScPService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSecondaryService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSpService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeTOService;

@RestController
@RequestMapping("/api")
public class PersonnelEmployeeRestCtrl {
    
    //Nacional y La Paz
    @Autowired
    private IPersonnelEmployeeSecondaryService personnelEmployeeService;

    //Sucre y Potosí
    @Autowired
    private IPersonnelEmployeeSpService personnelEmployeeSpService;

    //Santa Cruz y Pando
    @Autowired
    private IPersonnelEmployeeScPService personnelEmployeeScPService;

    //Cochabamba y Beni
    @Autowired
    private IPersonnelEmployeeCBService personnelEmployeeCBService;

    //Tarija y Oruro
    @Autowired
    private IPersonnelEmployeeTOService personnelEmployeeTOService;
    
    @GetMapping("/personnelEmployee")
    public List<PersonnelEmployee> index(){
        return personnelEmployeeService.findAll();
    }

    @GetMapping("/personnelEmployee/{idBiometrico}")
    public List<PersonnelEmployee> lsitPersonnelEmployeeByBiometrico(@PathVariable Integer idBiometrico){


        return personnelEmployeeService.findAll();
    }

    @GetMapping("/personnelEmployee/biometrico/todos/{id}")
    public ResponseEntity<?> lsitPersonnelByBiometrico(@PathVariable Integer id){
        
        Map<String, Object> response = new HashMap<>();

        try {
            // Obtener la lista completa de empleados Nacional y La Paz
            if(id == 1) {
                List<PersonnelEmployee> personasBiometrico = personnelEmployeeService.findAll();

                if (personasBiometrico == null || personasBiometrico.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployee>>(personasBiometrico, HttpStatus.OK);
            } 

            // Obtener la lisa completa de empleados Sucre y Potosí
            if(id == 2) {
                List<PersonnelEmployeeSp> personasBiometricoPs = personnelEmployeeSpService.findAll();

                if (personasBiometricoPs == null || personasBiometricoPs.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeSp>>(personasBiometricoPs, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Santa Cruz y Pando
            if(id == 3) {
                List<PersonnelEmployeeScP> personasBiometricoScP = personnelEmployeeScPService.findAll();

                if (personasBiometricoScP == null || personasBiometricoScP.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeScP>>(personasBiometricoScP, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Cochabamba y Beni
            if(id == 4) {
                List<PersonnelEmployeeCB> personasBiometricoCB = personnelEmployeeCBService.findAll();

                if (personasBiometricoCB == null || personasBiometricoCB.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeCB>>(personasBiometricoCB, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Tarija y Oruro
            if(id == 5) {
                List<PersonnelEmployeeTO> personasBiometricoTO = personnelEmployeeTOService.findAll();

                if (personasBiometricoTO == null || personasBiometricoTO.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeTO>>(personasBiometricoTO, HttpStatus.OK);
            }

            // Si el ID no es 1 ni 2, devolver un error
            response.put("mensaje", "ID no válido.");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.BAD_REQUEST);
            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/personnelEmployee/biometrico/{id}")
    public ResponseEntity<?> personnelByBiometrico(@PathVariable Integer id){
        
        Map<String, Object> response = new HashMap<>();

        try {
            // Obtener la lista completa de empleados Nacional y La Paz
            if(id == 1) {
                List<PersonnelEmployee> personasBiometrico = personnelEmployeeService.personasDisponiblesAsignacion();

                if (personasBiometrico == null || personasBiometrico.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployee>>(personasBiometrico, HttpStatus.OK);
            } 

            // Obtener la lisa completa de empleados Sucre y Potosí
            if(id == 2) {
                List<PersonnelEmployeeSp> personasBiometricoPs = personnelEmployeeSpService.personasDisponiblesAsignacionSp();

                if (personasBiometricoPs == null || personasBiometricoPs.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeSp>>(personasBiometricoPs, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Santa Cruz y Pando
            if(id == 3) {
                List<PersonnelEmployeeScP> personasBiometricoScP = personnelEmployeeScPService.personasDisponiblesAsignacionScPs();

                if (personasBiometricoScP == null || personasBiometricoScP.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeScP>>(personasBiometricoScP, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Cochabamba y Beni
            if(id == 4) {
                List<PersonnelEmployeeCB> personasBiometricoCB = personnelEmployeeCBService.personasDisponiblesAsignacionCB();

                if (personasBiometricoCB == null || personasBiometricoCB.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeCB>>(personasBiometricoCB, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Tarija y Oruro
            if(id == 5) {
                List<PersonnelEmployeeTO> personasBiometricoTO = personnelEmployeeTOService.personasDisponiblesAsignacionTO();

                if (personasBiometricoTO == null || personasBiometricoTO.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<PersonnelEmployeeTO>>(personasBiometricoTO, HttpStatus.OK);
            }

            // Si el ID no es 1 ni 2, devolver un error
            response.put("mensaje", "ID no válido.");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.BAD_REQUEST);
            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/personnelEmployee/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        PersonnelEmployee personnelEmployee = null;
        Map<String, Object> response = new HashMap<>();

        try {
            personnelEmployee = personnelEmployeeService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (personnelEmployee==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<PersonnelEmployee>(personnelEmployee, HttpStatus.OK);
    }

    @PostMapping("/v")
    public ResponseEntity<?> create(@RequestBody PersonnelEmployee personnelEmployee) {

        PersonnelEmployee poPersonnelEmployeeNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            poPersonnelEmployeeNew = personnelEmployeeService.save(personnelEmployee);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("personnelEmployee", poPersonnelEmployeeNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/personnelEmployee/{id}")
    public ResponseEntity<?> update(@RequestBody PersonnelEmployee personnelEmployee, @PathVariable Long id) {
        
        PersonnelEmployee personnelEmployeeActual = personnelEmployeeService.findById(id);
        PersonnelEmployee personnelEmployeeUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (personnelEmployeeActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            personnelEmployeeActual.setFirstName(personnelEmployee.getFirstName());

            personnelEmployee = personnelEmployeeService.save(personnelEmployeeActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("personnelEmployee", personnelEmployeeUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/personnelEmployee/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            personnelEmployeeService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
