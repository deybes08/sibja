package bo.gob.bja.rrhhbackend.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;
import bo.gob.bja.rrhhbackend.services.IUploadFileService;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class FilePersonalRestCtrl {
    
    @Autowired
    private IFilePersonalService filePersonalService;

    @Autowired
    private IUploadFileService uploadService;
    
    @GetMapping("/filepersonal/{idusuario}")
    public List<FilePersonal> buscar2(@PathVariable Long idusuario){
        return filePersonalService.findFilePersonal(idusuario);
    }

    @GetMapping("/filepersonal/bypersona/{idPersona}")
    public FilePersonal findByIdPersona(@PathVariable Long idPersona){
        return filePersonalService.findByIdPersona(idPersona);
    }

    @PutMapping("/filepersonal/respaldo-pdf")
    public ResponseEntity<?> subirPDF(@RequestParam MultipartFile respaldoPdf, @RequestParam Long idFilePersonal) {

        FilePersonal filePersonal = filePersonalService.findById(idFilePersonal);
        Map<String, Object> response =  new HashMap<>();

        if(!respaldoPdf.isEmpty()) {
            String nombreArchivo = null;
            try {
                nombreArchivo = UUID.randomUUID().toString();
                Path rutaArchivo = uploadService.getPath("experiencia/" + nombreArchivo + ".pdf");
                Files.copy(respaldoPdf.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir el archivo");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreArchivoAnterior = filePersonal.getRutaRespaldoPdf() + ".pdf";
            uploadService.eliminarArchivos(nombreArchivoAnterior, "experiencia");
            filePersonal.setRutaRespaldoPdf(nombreArchivo);
            filePersonalService.save(filePersonal);

            response.put("filepersonal", filePersonal);
            response.put("mensaje", "Has subido correctamente el documento: " + nombreArchivo);
        }
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
