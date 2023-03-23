package bo.gob.bja.rrhhbackend.controllers;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import bo.gob.bja.rrhhbackend.services.IUploadFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import bo.gob.bja.rrhhbackend.entities.Titulo;
import bo.gob.bja.rrhhbackend.services.ITituloService;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class TituloRestCtrl {
    
    @Autowired
    private ITituloService tituloService;

    @Autowired
    private IUploadFileService uploadService;
    
    @GetMapping("/titulo")
    public List<Titulo> index(){
        return tituloService.findAll();
    }

    @GetMapping("/titulo/{page}/{titulo}/{idFilePersonal}")
    public Page<Titulo> index(@PathVariable Integer page, @PathVariable String titulo, @PathVariable Long idFilePersonal){
        return tituloService.findByTituloAndFilePersonal(titulo, idFilePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/titulo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Titulo titulo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            titulo = tituloService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (titulo==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Titulo>(titulo, HttpStatus.OK);
    }

    @PostMapping("/titulo")
    public ResponseEntity<?> create(@RequestBody Titulo titulo) {
        Titulo tituloNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            tituloNew = tituloService.save(titulo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("titulo", tituloNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/titulo/{id}")
    public ResponseEntity<?> update(@RequestBody Titulo titulo, @PathVariable Long id) {
        
        Titulo tituloActual = tituloService.findById(id);
        Titulo tituloUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (tituloActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            tituloActual.setInstitucion(titulo.getInstitucion());
            tituloActual.setModalidad(titulo.getModalidad());
            tituloActual.setFechaobtenida(titulo.getFechaobtenida());
            tituloActual.setGradoestudio(titulo.getGradoestudio());
            tituloActual.setNumerotitulo(titulo.getNumerotitulo());
            tituloActual.setTitulo(titulo.getTitulo());
            tituloActual.setPais(titulo.getPais());
            
            tituloUpdate = tituloService.save(titulo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("titulo", tituloUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/titulo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            tituloService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }

    @PostMapping("/titulo/respaldo")
    public ResponseEntity<?> uploadResplado(@RequestParam MultipartFile respaldo, @RequestParam Long idTitulo) {

        Map<String, Object> response = new HashMap<>();

        Titulo titulo = tituloService.findById(idTitulo);

        if (!respaldo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = UUID.randomUUID().toString();
                Path rutaArchivo = uploadService.getPath("titulos/" + nombreArchivo + ".jpg");
                Files.copy(respaldo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreArchivoAnterior = titulo.getPdf() + ".jpg";
            uploadService.eliminarArchivos(nombreArchivoAnterior, "titulos");
            titulo.setPdf(nombreArchivo);
            tituloService.save(titulo);

            response.put("titulo", titulo);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @GetMapping("/titulo/filepersonal/{idFilePersonal}")
    public List<Titulo> findByFilePersonal(@PathVariable Long idFilePersonal) {
        return tituloService.findByIdPersona(idFilePersonal);
    }

    @GetMapping("/titulo/uploads/{nombreArchivo:.+}")
    public ResponseEntity<Resource> cargarRecurso(@PathVariable String nombreArchivo) {

        Resource recurso = null;

        try {
            recurso = uploadService.cargarRecurso(nombreArchivo, "titulos");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }
}
