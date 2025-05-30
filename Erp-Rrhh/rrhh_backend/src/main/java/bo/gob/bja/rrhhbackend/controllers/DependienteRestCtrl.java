package bo.gob.bja.rrhhbackend.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bo.gob.bja.rrhhbackend.imp.DependienteExcelImport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import bo.gob.bja.rrhhbackend.entities.Dependiente;
import bo.gob.bja.rrhhbackend.services.IDependienteService;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class DependienteRestCtrl {
    
    @Autowired
    private IDependienteService dependienteService;
    
    @GetMapping("/dependiente")
    public List<Dependiente> index(){
        return dependienteService.findAll();
    }

    @GetMapping("/dependiente/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Dependiente dependiente = null;
        Map<String, Object> response = new HashMap<>();

        try {
            dependiente = dependienteService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (dependiente==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Dependiente>(dependiente, HttpStatus.OK);
    }

    @PostMapping("/dependiente")
    public ResponseEntity<?> create(@RequestBody Dependiente dependiente) {
        Dependiente dependientenew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            dependientenew = dependienteService.save(dependiente);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("dependiente", dependientenew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/dependiente/{id}")
    public ResponseEntity<?> update(@RequestBody Dependiente dependiente, @PathVariable Long id) {
        
        Dependiente dependienteActual = dependienteService.findById(id);
        Dependiente dependienteUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (dependienteActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            dependienteActual.setApellidos(dependiente.getApellidos());
            dependienteActual.setFechaNacimiento(dependiente.getFechaNacimiento());
            dependienteActual.setNombres(dependiente.getNombres());
            dependienteActual.setParentesco(dependiente.getParentesco());
            dependienteUpdate = dependienteService.save(dependienteActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("dependiente", dependienteUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/dependiente/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            dependienteService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    // IMPORT EXCEL

    @PostMapping("/dependiente/upload")
    public ResponseEntity<Map<String, Object>> importPersonas(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();

        if (DependienteExcelImport.hasExcelFormat(file)) {
            try {
                dependienteService.importarPersonas(file);

                response.put("mensaje", "Se cargó el archivo exitosamente: " + file.getOriginalFilename());
                return ResponseEntity.ok(response);
            } catch (Exception e) {
                response.put("mensaje", "No se pudo cargar el archivo: " + file.getOriginalFilename() + "!");
                return new ResponseEntity<>(response, HttpStatus.EXPECTATION_FAILED);
            }
        }
        response.put("mensaje", "Por favor, cargue un archivo de Excel.!");
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

    }
}
