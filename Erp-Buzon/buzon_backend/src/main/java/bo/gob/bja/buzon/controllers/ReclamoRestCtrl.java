package bo.gob.bja.buzon.controllers;

import bo.gob.bja.buzon.entities.Reclamo;
import bo.gob.bja.buzon.services.IReclamoService;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.repo.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ReclamoRestCtrl {

    @Autowired
    private IReclamoService reclamoService;
    
    @Value("${ruta.archivos}")
    private String rutaarchivos;

    @GetMapping("/reclamo/page/{page}")
    public Page<Reclamo> index(@PathVariable Integer page) {
        return reclamoService.findAll(PageRequest.of(page, 10));
    }

    @GetMapping("/reclamo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Reclamo reclamo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            reclamo = reclamoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (reclamo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(reclamo, HttpStatus.OK);
    }

    @PostMapping("/reclamo")
    public ResponseEntity<?> create(@RequestBody Reclamo reclamo) {

        Reclamo reclamoNew = null;

        Map<String, Object> response = new HashMap<>();
        try {
            Date hoy = new Date(System.currentTimeMillis());
            reclamo.setFecharegistro(hoy);
            reclamo.setMotivo(reclamo.getMotivo().toUpperCase());
            
            reclamoNew = reclamoService.save(reclamo);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("reclamo", reclamoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/reclamo/{id}")
    public ResponseEntity<?> update(@RequestBody Reclamo reclamo, @PathVariable Long id) {

        Reclamo reclamoActual = reclamoService.findById(id);
        System.out.println("reclamoActual" + reclamoActual);
        Reclamo reclamoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (reclamoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            Date hoy = new Date(System.currentTimeMillis());
            reclamoActual.setAtencion(reclamo.getAtencion().toUpperCase());
            reclamoActual.setFechaatencion(hoy);
            reclamoActual.setMotivo(reclamo.getMotivo().toUpperCase());

            reclamoUpdate = reclamoService.save(reclamoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("reclamo", reclamoUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/reclamo/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            reclamoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @GetMapping("/reclamo/busca/{id}/{page}")
    public ResponseEntity<?> findByIdUsuario(@PathVariable int id, @PathVariable Integer page) {

        Page<Reclamo> reclamo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            reclamo = reclamoService.findByUsuario(id, PageRequest.of(page, 10));
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (reclamo == null) {
            response.put("mensaje", "El ID: ".concat(Integer.toString(id)).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(reclamo, HttpStatus.OK);
    }
    
    @GetMapping({"/reclamo/mostrararchivo/{nombreArchivo:.+}"})
    public ResponseEntity<Resource> verDocumentos(@PathVariable String nombreArchivo) {
        UrlResource urlResource = null;
        Path rutaArchivo = Paths.get(rutaarchivos, new String[0]).resolve(nombreArchivo).toAbsolutePath();
        try {
            urlResource = new UrlResource(rutaArchivo.toUri());
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        if (!urlResource.exists() && !urlResource.isReadable()) {
            throw new RuntimeException("Error no se pudo cargar la imagen: " + nombreArchivo);
        }
        HttpHeaders cabecera = new HttpHeaders();
        String extension = nombreArchivo.substring(nombreArchivo.length() - 3, nombreArchivo.length());
        if (extension.equals("pdf")) {
            cabecera.add("Content-Disposition", "inline; filename=\"" + urlResource.getFilename() + "\"");
            cabecera.add("Content-Type", "application/pdf");
        } else {
            cabecera.add("Content-Disposition", "attachment; filename=\"" + urlResource.getFilename() + "\"");
        }
        return new ResponseEntity(urlResource, (MultiValueMap) cabecera, HttpStatus.OK);
    }

}
