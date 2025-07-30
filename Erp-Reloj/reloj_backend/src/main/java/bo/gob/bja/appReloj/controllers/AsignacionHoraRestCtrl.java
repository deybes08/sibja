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

import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHora;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraCB;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraScP;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraSp;
import bo.gob.bja.appReloj.entitiesSecondary.AsignacionHoraTO;
import bo.gob.bja.appReloj.services.IAsignacionHoraCBService;
import bo.gob.bja.appReloj.services.IAsignacionHoraScPService;
import bo.gob.bja.appReloj.services.IAsignacionHoraService;
import bo.gob.bja.appReloj.services.IAsignacionHoraSpService;
import bo.gob.bja.appReloj.services.IAsignacionHoraTOService;

@RestController
@RequestMapping("/api")
public class AsignacionHoraRestCtrl {
    
    @Autowired
    private IAsignacionHoraService asignacionHoraService;

    @Autowired
    private IAsignacionHoraSpService asignacionHoraSpService;

    @Autowired
    private IAsignacionHoraScPService asignacionHoraScPService;

    @Autowired
    private IAsignacionHoraCBService asignacionHoraCBService;

    @Autowired
    private IAsignacionHoraTOService asignacionHoraTOService;
    
    @GetMapping("/asignacionHora")
    public List<AsignacionHora> index(){
        return asignacionHoraService.findAll();
    }

    @GetMapping("/asignacionHora/vigentes")
    public List<AsignacionHora> listAsignacionVigentes(){
        return asignacionHoraService.findAsignacionVigentes();
    }

    @GetMapping("/asignacionHora/vigentes/biometrico/{id}")
    public ResponseEntity<?> listAsignacionVigentesByBiometricos(@PathVariable Integer id){

        Map<String, Object> response = new HashMap<>();

        try {

            // Obtener la lista completa de empleados Nacional y La Paz
            if(id == 1) {
                List<AsignacionHora> asignacionHoras = asignacionHoraService.findAsignacionVigentes();

                if (asignacionHoras == null || asignacionHoras.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<AsignacionHora>>(asignacionHoras, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Sucre y Potosí
            if(id == 2) {
                List<AsignacionHoraSp> asignacionHorasPs = asignacionHoraSpService.findAsignacionVigentesSp();

                if (asignacionHorasPs == null || asignacionHorasPs.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<AsignacionHoraSp>>(asignacionHorasPs, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Santa Cruz y Pando
            if(id == 3) {
                List<AsignacionHoraScP> asignacionHorasScP = asignacionHoraScPService.findAsignacionVigentesScP();

                if (asignacionHorasScP == null || asignacionHorasScP.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<AsignacionHoraScP>>(asignacionHorasScP, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Cochabamba y Beni
            if(id == 4) {
                List<AsignacionHoraCB> asignacionHorasCB = asignacionHoraCBService.findAsignacionVigentesCB();

                if (asignacionHorasCB == null || asignacionHorasCB.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<AsignacionHoraCB>>(asignacionHorasCB, HttpStatus.OK);
            }

            // Obtener la lisa completa de empleados Tarija y Oruro
            if(id == 5) {
                List<AsignacionHoraTO> asignacionHorasTO = asignacionHoraTOService.findAsignacionVigentesTO();

                if (asignacionHorasTO == null || asignacionHorasTO.isEmpty()) {
                    response.put("mensaje", "No se encontraron empleados en la base de datos.");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
                }

                // Retornar la lista de empleados
                return new ResponseEntity<List<AsignacionHoraTO>>(asignacionHorasTO, HttpStatus.OK);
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

    @GetMapping("/asignacionHora/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        AsignacionHora asignacionHora = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionHora = asignacionHoraService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (asignacionHora==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<AsignacionHora>(asignacionHora, HttpStatus.OK);
    }

    @PostMapping("/asignacionHora")
    public ResponseEntity<?> create(@RequestBody AsignacionHora asignacionHora) {

        AsignacionHora asignacionHoraNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionHora.setEstado(true);
            asignacionHoraNew = asignacionHoraService.save(asignacionHora);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/asignacionHora/sucrePotosi")
    public ResponseEntity<?> createAsignacionSucrePotosi(@RequestBody AsignacionHoraSp asignacionHoraSp) {

        AsignacionHoraSp asignacionHoraSpNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionHoraSp.setEstado(true);
            asignacionHoraSpNew = asignacionHoraSpService.save(asignacionHoraSp);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraSpNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/asignacionHora/santaCruzPando")
    public ResponseEntity<?> createAsignacionSantaCruzPando(@RequestBody AsignacionHoraScP asignacionHoraScP) {

        AsignacionHoraScP asignacionHoraScPNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionHoraScP.setEstado(true);
            asignacionHoraScPNew = asignacionHoraScPService.save(asignacionHoraScP);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraScPNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/asignacionHora/cochabambaBeni")
    public ResponseEntity<?> createAsignacionCochabambaBeni(@RequestBody AsignacionHoraCB asignacionHoraCB) {

        AsignacionHoraCB asignacionHoraCBNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionHoraCB.setEstado(true);
            asignacionHoraCBNew = asignacionHoraCBService.save(asignacionHoraCB);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraCBNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/asignacionHora/tarijaOruro")
    public ResponseEntity<?> createAsignacionTarijaOruro(@RequestBody AsignacionHoraTO asignacionHoraTO) {

        AsignacionHoraTO asignacionHoraTONew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            asignacionHoraTO.setEstado(true);
            asignacionHoraTONew = asignacionHoraTOService.save(asignacionHoraTO);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraTONew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionHora/{id}")
    public ResponseEntity<?> update(@RequestBody AsignacionHora asignacionHora, @PathVariable Long id) {
        
        AsignacionHora asignacionHoraActual = asignacionHoraService.findById(id);
        AsignacionHora asignacionHoraUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionHoraActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionHoraActual.setFechaFin(asignacionHora.getFechaFin());

            asignacionHoraUpdate = asignacionHoraService.save(asignacionHora);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionHora/sucrePotosi/{id}")
    public ResponseEntity<?> updateSucrePotosi(@RequestBody AsignacionHoraSp asignacionHora, @PathVariable Long id) {
        
        AsignacionHoraSp asignacionHoraActual = asignacionHoraSpService.findById(id);
        AsignacionHoraSp asignacionHoraUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionHoraActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionHoraActual.setFechaFin(asignacionHora.getFechaFin());

            asignacionHoraUpdate = asignacionHoraSpService.save(asignacionHora);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/asignacionHora/santaCruzPando/{id}")
    public ResponseEntity<?> updateSantaCruzPando(@RequestBody AsignacionHoraScP asignacionHora, @PathVariable Long id) {
        
        AsignacionHoraScP asignacionHoraActual = asignacionHoraScPService.findById(id);
        AsignacionHoraScP asignacionHoraUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (asignacionHoraActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            asignacionHoraActual.setFechaFin(asignacionHora.getFechaFin());

            asignacionHoraUpdate = asignacionHoraScPService.save(asignacionHora);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("asignacionHora", asignacionHoraUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/asignacionHora/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            asignacionHoraService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
