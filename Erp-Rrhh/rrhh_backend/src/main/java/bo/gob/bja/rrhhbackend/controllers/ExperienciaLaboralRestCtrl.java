package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.ExperienciaLaboral;
import bo.gob.bja.rrhhbackend.services.IExperienciaLaboralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ExperienciaLaboralRestCtrl {

    @Autowired
    private IExperienciaLaboralService experienciaLaboralService;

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
            experienciaLaboralActual.setRutaResplado(experienciaLaboral.getRutaResplado());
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

        ExperienciaLaboral experienciaLaboralActual = experienciaLaboralService.findById(idExperienciaLaboral);
        ExperienciaLaboral experienciaLaboralUpdate;
        String experiencialaboralruta = null;
        Map<String, Object> response = new HashMap<>();

        if (experienciaLaboralActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idExperienciaLaboral.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        if(!respaldo.isEmpty()) {
            String nombreArchivoAnterior = experienciaLaboralActual.getRutaResplado();

            if (nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
                Path rutaArchivoAnterior = Paths.get(rutaarchivos + "/experiencia").resolve(nombreArchivoAnterior).toAbsolutePath();
                File archivoAnterior = rutaArchivoAnterior.toFile();
                if (archivoAnterior.exists() && archivoAnterior.canRead()) {
                    archivoAnterior.delete();
                }
            }

            experiencialaboralruta = UUID.randomUUID().toString() + ".jpg";
            Path rutaArchivo = Paths.get(rutaarchivos + "/experiencia").resolve(experiencialaboralruta).toAbsolutePath();

            try {
                //Files.copy(extractobancario.getInputStream(), rutaArchivo);

                BufferedImage imagen = ImageIO.read(respaldo.getInputStream());
                BufferedImage imagenRedimensionada = experienciaLaboralService.redimension(imagen, 1024, 768);
                ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo.toString()));

            } catch (IOException e) {
                response.put("mensaje", "Error al subir el archivo de respaldo");
                response.put("error", e.getMessage());
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            experienciaLaboralActual.setRutaResplado(experiencialaboralruta);
        }
        try {
            experienciaLaboralUpdate = experienciaLaboralService.save(experienciaLaboralActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

            response.put("experiencia-laboral", experienciaLaboralUpdate);
            response.put("mensaje", "Has subido correctamente la imagen: " + experiencialaboralruta);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
    }

