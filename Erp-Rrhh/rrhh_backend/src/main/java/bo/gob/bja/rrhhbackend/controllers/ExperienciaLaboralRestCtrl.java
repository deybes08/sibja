package bo.gob.bja.rrhhbackend.controllers;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import bo.gob.bja.rrhhbackend.entities.ExperienciaLaboral;
import bo.gob.bja.rrhhbackend.services.IExperienciaLaboralService;
import bo.gob.bja.rrhhbackend.services.IUploadFileService;

@RestController
@RequestMapping("/api")
public class ExperienciaLaboralRestCtrl {

    @Autowired
    private IExperienciaLaboralService experienciaLaboralService;

    @Autowired
    private IUploadFileService uploadService;

    @Value("uploads")
    String rutaarchivos;

    @GetMapping("/experiencia-laboral")
    public List<ExperienciaLaboral> index() {
        return experienciaLaboralService.findAll();
    }

    @GetMapping("/experiencia-laboral/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ExperienciaLaboral experienciaLaboral = null;
        Map<String, Object> response =  new HashMap<>();

        try {
            experienciaLaboral = experienciaLaboralService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if(experienciaLaboral == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<ExperienciaLaboral>(experienciaLaboral, HttpStatus.OK);
    }

    @PostMapping("/experiencia-laboral")
    public ResponseEntity<?> create(@RequestBody ExperienciaLaboral experienciaLaboral) {

        ExperienciaLaboral experienciaLaboralNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            experienciaLaboralNew = experienciaLaboralService.save(experienciaLaboral);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("experienciaLaboral", experienciaLaboralNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("experiencia-laboral/{id}")
    public ResponseEntity<?> update(@RequestBody ExperienciaLaboral experienciaLaboral, @PathVariable Long id) {

        ExperienciaLaboral experienciaLaboralActual = experienciaLaboralService.findById(id);
        ExperienciaLaboral experienciaLaboralUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (experienciaLaboralActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            experienciaLaboralActual.setInstitucion(experienciaLaboral.getInstitucion());
            experienciaLaboralActual.setFolio(experienciaLaboral.getFolio());
            experienciaLaboralActual.setDuracionContrato(experienciaLaboral.getDuracionContrato());
            experienciaLaboralActual.setFechaInicio(experienciaLaboral.getFechaInicio());
            experienciaLaboralActual.setFechaConclusion(experienciaLaboral.getFechaConclusion());
            experienciaLaboralActual.setNombreCargo(experienciaLaboral.getNombreCargo());
            experienciaLaboralActual.setDescripcion(experienciaLaboral.getDescripcion());
            
            experienciaLaboralUpdate = experienciaLaboralService.save(experienciaLaboralActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("experienciaLaboral", experienciaLaboralUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);

    }

    @DeleteMapping("/experiencia-laboral/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();

        try {
            experienciaLaboralService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/experiencia-laboral/{page}/{nombreCargo}/{idFilePersonal}")
    public Page<ExperienciaLaboral> index(@PathVariable Integer page, @PathVariable String nombreCargo, @PathVariable Long idFilePersonal) {
        return experienciaLaboralService.findByExperienciaLaboralAndFilePersonal(nombreCargo, idFilePersonal, PageRequest.of(page, 10));
    }

    @PutMapping("/experiencia-laboral/respaldo")
    public ResponseEntity<?> updateRespaldo(@RequestParam MultipartFile respaldo, @RequestParam Long idExperienciaLaboral) {

        ExperienciaLaboral experienciaLaboral = experienciaLaboralService.findById(idExperienciaLaboral);
        Map<String, Object> response = new HashMap<>();

        if (!respaldo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = UUID.randomUUID().toString();
                Path rutaArchivo = uploadService.getPath("experiencia/" + nombreArchivo + ".jpg");
                Files.copy(respaldo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreArchivoAnterior = experienciaLaboral.getRutaResplado() + ".jpg";
            uploadService.eliminarArchivos(nombreArchivoAnterior, "experiencia");
            experienciaLaboral.setRutaResplado(nombreArchivo);
            experienciaLaboralService.save(experienciaLaboral);

            response.put("experiencia-laboral", experienciaLaboral);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);
        }

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/experiencia-laboral/filepersonal/{idPersona}")
    public List<ExperienciaLaboral> findByIdPersona(@PathVariable Long idPersona) {
        return experienciaLaboralService.findByIdPersona(idPersona);
    }

    @GetMapping("/experiencia-laboral/uploads/{nombreArchivo:.+}")
    public ResponseEntity<Resource> cargarRecurso(@PathVariable String nombreArchivo) {

        Resource recurso = null;

        try {
            recurso = uploadService.cargarRecurso(nombreArchivo, "experiencia");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }
}

