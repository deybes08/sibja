package bo.gob.presidencia.registrarSistema.controllers;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import bo.gob.presidencia.registrarSistema.entities.Persona;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class SubirArchivoRestCtrl {
      
	private final Logger log = LoggerFactory.getLogger(SubirArchivoRestCtrl.class);
/*
    @PostMapping("/upload/imagen")
    public ResponseEntity<?> upload(@RequestParam("archivo") MultipartFile archivo, @RequestParam("id") Long id) {

        Persona personaActual = postulanteService.findById(id);        

        Map<String, Object> response = new HashMap<>();

        if (!archivo.isEmpty()) {

            String nombreArchivoAnterior = personaActual.getFotografia();
            if(nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0){
                Path rutaArchivoAnterior = Paths.get("uploads/imagenes").resolve(nombreArchivoAnterior).toAbsolutePath();  
                File archivoAnterior = rutaArchivoAnterior.toFile();
                if(archivoAnterior.exists() && archivoAnterior.canRead()){
                    archivoAnterior.delete();
                }
            }

            String nombreArchivo = String.valueOf(id)+".jpg";
            Path rutaArchivo = Paths.get("uploads/imagenes").resolve(nombreArchivo).toAbsolutePath();                
            try {
                Files.copy(archivo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            personaActual.setFotografia(nombreArchivo); 
            postulanteService.save(personaActual);

            response.put("persona", personaActual);
            response.put("mensaje", "La Imagen se subio corectamente");
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
*/
    @GetMapping("/upload/mostrarimagen/{nombreFoto:.+}")
    public ResponseEntity<Resource> verFoto(@PathVariable String nombreFoto) {
        
        Path rutaArchivo = Paths.get("uploads/imagenes").resolve(nombreFoto).toAbsolutePath();  
        Resource recurso = null;

        try {
            recurso = new UrlResource(rutaArchivo.toUri());
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        if(!recurso.exists() && !recurso.isReadable()){
            throw new RuntimeException("Error no se pudo cargar la imagen: " + nombreFoto);
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\""+ recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }

    @GetMapping("/upload/mostrardocumento/{nombreDocumento:.+}")
    public ResponseEntity<Resource> verDocumento(@PathVariable String nombreDocumento) {
        
        Path rutaArchivo = Paths.get("uploads/documentos").resolve(nombreDocumento).toAbsolutePath();  
        Resource recurso = null;

        try {
            recurso = new UrlResource(rutaArchivo.toUri());
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        if(!recurso.exists() && !recurso.isReadable()){
            throw new RuntimeException("Error no se pudo cargar la imagen: " + nombreDocumento);
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\""+ recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }
/*
    @PostMapping("/upload/curriculumPostulante")
    public ResponseEntity<?> curriculumPostulante(@RequestParam("archivo") MultipartFile archivo, @RequestParam("id") Long id) throws IOException, ParseException  {      

        Postulante personaActual = (Postulante) postulanteService.findById(id);   
        Map<String, Object> response = new HashMap<>();

        if (!archivo.isEmpty()) {

            String nombreArchivoAnterior = personaActual.getCurriculum();
            if(nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0){
                Path rutaArchivoAnterior = Paths.get("uploads/documentos").resolve(nombreArchivoAnterior).toAbsolutePath();  
                File archivoAnterior = rutaArchivoAnterior.toFile();
                if(archivoAnterior.exists() && archivoAnterior.canRead()){
                    archivoAnterior.delete();
                }
            }

            String nombreArchivo = UUID.randomUUID().toString()+".pdf";
            Path rutaArchivo = Paths.get("uploads/documentos").resolve(nombreArchivo).toAbsolutePath();                
            try {
                Files.copy(archivo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir el archivo");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            personaActual.setCurriculum(nombreArchivo); 
            postulanteService.save(personaActual);

            response.put("mensaje", "Se ha subido correctamente el archivo");
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
*/
    
}