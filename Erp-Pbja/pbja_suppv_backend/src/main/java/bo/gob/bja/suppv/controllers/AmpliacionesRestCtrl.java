
package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Ampliacion;
import bo.gob.bja.suppv.services.IAmpliacionService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class AmpliacionesRestCtrl {
    
    @Autowired
    private IAmpliacionService ampliacionService;

    @Value("${ruta.archivos}")
    private String rutaarchivos;
    
    @PutMapping("/reclamopuntosedem/respaldo")
    public ResponseEntity<?> updateRespaldo(@RequestParam("respaldo") MultipartFile respaldo, @RequestParam("idActividad") Long idActividad, @RequestBody Ampliacion ampliacion) {

        Ampliacion ampliacionActual = ampliacionService.findById(idActividad);
        Ampliacion ampliacionUpdate = new Ampliacion();
        Map<String, Object> response = new HashMap<>();

        if (ampliacionActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idActividad.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        if (!respaldo.isEmpty()) {
            ampliacionUpdate.setMotivo(ampliacion.getMotivo());
            ampliacionUpdate.setNuevaFechaLimite(ampliacion.getNuevaFechaLimite());
                        
            String nombreArchivoAnterior = ampliacionActual.getUrlArchivo();

            if (nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
                Path rutaArchivoAnterior = Paths.get(rutaarchivos).resolve(nombreArchivoAnterior).toAbsolutePath();
                File archivoAnterior = rutaArchivoAnterior.toFile();
                if (archivoAnterior.exists() && archivoAnterior.canRead()) {
                    archivoAnterior.delete();
                }
            }

            String ruta = UUID.randomUUID().toString() + ".jpg";
            Path rutaArchivo = Paths.get(rutaarchivos).resolve(ruta).toAbsolutePath();

            try {
                //Files.copy(extractobancario.getInputStream(), rutaArchivo);

                BufferedImage imagen = ImageIO.read(respaldo.getInputStream());
                BufferedImage imagenRedimensionada = ampliacionService.redimension(imagen, 1024, 768);
                ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo.toString()));

            } catch (IOException e) {
                response.put("mensaje", "Error al subir las imagenes");
                response.put("error", e.getMessage());
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            ampliacionActual.setUrlArchivo(ruta);
        }

        try {
            ampliacionUpdate = ampliacionService.save(ampliacionActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("reclamo", ampliacionUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
