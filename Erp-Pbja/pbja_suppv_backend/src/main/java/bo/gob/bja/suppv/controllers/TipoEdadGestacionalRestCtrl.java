package bo.gob.bja.suppv.controllers;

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

import bo.gob.bja.suppv.entities.TipoEdadGestacional;
import bo.gob.bja.suppv.services.ITipoEdadGesetacionalService;

@RestController
@RequestMapping("/api")
public class TipoEdadGestacionalRestCtrl {
    
    @Autowired
    private ITipoEdadGesetacionalService tipoEdadGestacionalService;
    
    @GetMapping("/tipoEdadGestacional")
    public List<TipoEdadGestacional> index(){
        return tipoEdadGestacionalService.findAll();
    }

    @GetMapping("/tipoEdadGestacional/activos")
    public List<TipoEdadGestacional> listTipoEdadGestacionalActivos(){
        return tipoEdadGestacionalService.findByEstadoRegistroTrue();
    }
    
    @GetMapping("/tipoEdadGestacional/inactivos")
    public List<TipoEdadGestacional> listTipoEdadGestacionalInactivos(){
        return tipoEdadGestacionalService.findTipoEdadGestacionalInactivos();
    }

    @GetMapping("/tipoEdadGestacional/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        TipoEdadGestacional tipoEdadGestacional = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tipoEdadGestacional = tipoEdadGestacionalService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (tipoEdadGestacional == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<TipoEdadGestacional>(tipoEdadGestacional, HttpStatus.OK);
    }

    @PostMapping("/tipoEdadGestacional")
    public ResponseEntity<?> create(@RequestBody TipoEdadGestacional tipoEdadGestacional) {

        TipoEdadGestacional tipoEdadGestacionalNew = null;
        TipoEdadGestacional tipoEdadGestacionalActual = null;
        Map<String, Object> response = new HashMap<>();
        
        tipoEdadGestacionalActual = tipoEdadGestacionalService.findByEstado("VIGENTE");

        if (tipoEdadGestacionalActual != null) {
            /* 204 El servidor cumplió con la solicitud, pero no necesita devolver un cuerpo de entidad. */ 
            response.put("status", 200);
            response.put("mensaje",
                    "No es posible realizar el registro por que ya existe un tipo edad gestacional con estado \"ACTIVO\"");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            try {

                tipoEdadGestacionalNew = tipoEdadGestacionalService.save(tipoEdadGestacional);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("tipoEdadGestacional", tipoEdadGestacionalNew);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        }
    }

    @PutMapping("/tipoEdadGestacional/{id}")
    public ResponseEntity<?> update(@RequestBody TipoEdadGestacional tipoEdadGestacional, @PathVariable Long id) {
        
        TipoEdadGestacional tipoEdadGestacionalActual = tipoEdadGestacionalService.findById(id);
        TipoEdadGestacional tipoEdadGestacionalUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoEdadGestacionalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoEdadGestacionalActual.setAbreviatura(tipoEdadGestacional.getAbreviatura());
            tipoEdadGestacionalActual.setArchivoRespaldo(tipoEdadGestacional.getArchivoRespaldo());
            tipoEdadGestacionalActual.setEstado(tipoEdadGestacional.getEstado());
            tipoEdadGestacionalActual.setNombreTipo(tipoEdadGestacional.getNombreTipo());
            tipoEdadGestacionalActual.setInicioSemamaCalculo(tipoEdadGestacional.getInicioSemamaCalculo());

            tipoEdadGestacionalUpdate = tipoEdadGestacionalService.save(tipoEdadGestacionalActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoEdadGestacional", tipoEdadGestacionalUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoEdadGestacional/eliminar/{id}")
    public ResponseEntity<?> updateEliminar(@RequestBody TipoEdadGestacional tipoEdadGestacional, @PathVariable Long id) {
        
        TipoEdadGestacional tipoEdadGestacionalActual = tipoEdadGestacionalService.findById(id);
        TipoEdadGestacional tipoEdadGestacionalUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoEdadGestacionalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoEdadGestacionalActual.setEstado("BORRADO");
            tipoEdadGestacionalActual.setEstadoRegistro(false);

            tipoEdadGestacionalUpdate = tipoEdadGestacionalService.save(tipoEdadGestacionalActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoEdadGestacional", tipoEdadGestacionalUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoEdadGestacional/baja/{id}")
    public ResponseEntity<?> updateBaja(@RequestBody TipoEdadGestacional tipoEdadGestacional, @PathVariable Long id) {
        
        TipoEdadGestacional tipoEdadGestacionalActual = tipoEdadGestacionalService.findById(id);
        TipoEdadGestacional tipoEdadGestacionalUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoEdadGestacionalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tipoEdadGestacionalActual.setEstado("DESUSADO");

            tipoEdadGestacionalUpdate = tipoEdadGestacionalService.save(tipoEdadGestacionalActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("tipoEdadGestacional", tipoEdadGestacionalUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/tipoEdadGestacional/alta/{id}")
    public ResponseEntity<?> updateAlta(@RequestBody TipoEdadGestacional tipoEdadGestacional, @PathVariable Long id) {
        
        TipoEdadGestacional tipoEdadGestacionalActual = tipoEdadGestacionalService.findById(id);
        TipoEdadGestacional tipoEdadGestacionalUpdate = null;
        TipoEdadGestacional tipoEdadGestacionalActivo = tipoEdadGestacionalService.findByEstado("VIGENTE");
        Map<String, Object> response = new HashMap<>();

        if (tipoEdadGestacionalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        

        System.out.println("TipoEdadGestacional:" + tipoEdadGestacional);

        if (tipoEdadGestacionalActivo != null) {
            /* 204 El servidor cumplió con la solicitud, pero no necesita devolver un cuerpo de entidad. */ 
            response.put("status", 200);
            response.put("mensaje",
                    "No es posible realizar la habilitación del registro por que ya existe un tipo edad gestacional con estado \"ACTIVO\"");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            try {
                tipoEdadGestacionalActual.setEstado("VIGENTE");
                System.out.println("TipoEdadGestacionalActual:" + tipoEdadGestacionalActual);
                tipoEdadGestacionalUpdate = tipoEdadGestacionalService.save(tipoEdadGestacionalActual);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("tipoEdadGestacional", tipoEdadGestacionalUpdate);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        }
    }

    @PutMapping("/tipoEdadGestacional/delete/{id}")
    public ResponseEntity<?> updateDelete(@RequestBody TipoEdadGestacional tipoEdadGestacional, @PathVariable Long id) {
        
        TipoEdadGestacional tipoEdadGestacionalActual = tipoEdadGestacionalService.findById(id);
        List<TipoEdadGestacional> tipoEdadGestacionalAsignados = tipoEdadGestacionalService.findTipoEdadGestacionalAsignados(id);
        TipoEdadGestacional tipoEdadGestacionalUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tipoEdadGestacionalActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        if(tipoEdadGestacionalAsignados.isEmpty()){
            try {
                tipoEdadGestacionalActual.setEstadoRegistro(false);
    
                tipoEdadGestacionalUpdate = tipoEdadGestacionalService.save(tipoEdadGestacionalActual);
                response.put("status", 201);
                response.put("mensaje", "Se eliminó correctamente el registro");
                response.put("tipoEdadGestacional", tipoEdadGestacionalUpdate);
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al actualizar en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } else {
            response.put("status", 200);
            response.put("mensaje", "No es posible eliminar, Tipo de Edad Gestacional esta siendo usado en Edad Gestacional");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        }
    }

    @DeleteMapping("/tipoEdadGestacional/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tipoEdadGestacionalService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
