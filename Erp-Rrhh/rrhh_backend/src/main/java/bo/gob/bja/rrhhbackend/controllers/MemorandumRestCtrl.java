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

import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.services.IMemorandumService;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Paths;
import java.util.Base64;
import javax.servlet.http.HttpServletResponse;
import org.springframework.util.ResourceUtils;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class MemorandumRestCtrl {

    @Autowired
    private IMemorandumService memorandumService;

    @Autowired
    private IUploadFileService uploadService;

    @GetMapping("/memorandum")
    public List<Memorandum> index() {
        return memorandumService.findAll();
    }

    @GetMapping("/memorandum/activo/{IdPersona}")
    public Memorandum memorandumActivo(@PathVariable Long IdPersona) {
        return memorandumService.findByMemorandumActivoTrueAndEmpleadoIdpersona(IdPersona);
    }

    @GetMapping("/memorandum/activoGrupo/{IdPersona}")
    public Memorandum memorandumActivoGrupo(@PathVariable Long IdPersona) {
        return memorandumService.findMemorandumGrupoActivo(IdPersona);
    }

    @GetMapping("/memorandum/page/{page}/{idTipoMemorandum}/{idFilePersonal}/{nroMemorandum}")
    public Page<Memorandum> index(@PathVariable Integer page, @PathVariable Long idTipoMemorandum,
            @PathVariable String nroMemorandum, @PathVariable Long idFilePersonal) {
        return memorandumService.findByTipoMemorandumAndFilePersonal(idTipoMemorandum, idFilePersonal, nroMemorandum,
                PageRequest.of(page, 12));
    }

    @GetMapping("/memorandum/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Memorandum memorandum = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandum = memorandumService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (memorandum == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Memorandum>(memorandum, HttpStatus.OK);
    }

    @PostMapping("/memorandum")
    public ResponseEntity<?> create(@RequestBody Memorandum memorandum) {
        Memorandum memorandumNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandumNew = memorandumService.save(memorandum);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("memorandum", memorandumNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/memorandum/llamadaAtencionFelicitacion")
    public ResponseEntity<?> createMemorandum(@RequestBody Memorandum memorandum) {
        Memorandum memorandumNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            memorandum.setCerrado(true);
            memorandum.setMemorandumActivo(false);
            memorandum.setFechaFin(memorandum.getFechaRecepcion());
            memorandum.setMotivoFinalizacion("N/C");

            memorandumNew = memorandumService.save(memorandum);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("memorandum", memorandumNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/memorandum/{id}")
    public ResponseEntity<?> update(@RequestBody Memorandum memorandum, @PathVariable Long id) {

        Memorandum memorandumActual = memorandumService.findById(id);
        Memorandum memorandunUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (memorandumActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            memorandumActual.setTipoMemorandum(memorandum.getTipoMemorandum());
            memorandumActual.setFechaRecepcion(memorandum.getFechaRecepcion());
            memorandumActual.setNroMemorandum(memorandum.getNroMemorandum());
            memorandumActual.setResumen(memorandum.getResumen());
            memorandunUpdate = memorandumService.save(memorandumActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("memorandum", memorandunUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/memorandum/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            memorandumService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

    @PutMapping("/memorandum/respaldo")
    public ResponseEntity<?> updateRespaldo(@RequestParam MultipartFile respaldo, @RequestParam Long idMemorandum) {

        Memorandum memorandum = memorandumService.findById(idMemorandum);
        Map<String, Object> response = new HashMap<>();

        if (!respaldo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = UUID.randomUUID().toString();
                Path rutaArchivo = uploadService.getPath("memorandums/" + nombreArchivo + ".jpg");
                Files.copy(respaldo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreArchivoAnterior = memorandum.getNombreArchivo() + ".jpg";
            uploadService.eliminarArchivos(nombreArchivoAnterior, "memorandums");
            memorandum.setNombreArchivo(nombreArchivo);
            memorandumService.save(memorandum);

            response.put("memorandum", memorandum);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);
        }

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/memorandum/respaldoPDF")
    public ResponseEntity<?> updateRespaldoPDF(@RequestParam("respaldo") MultipartFile respaldo, @RequestParam("idMemorandum") Long idMemorandum) {

        Memorandum memorandum = memorandumService.findById(idMemorandum);
        Map<String, Object> response = new HashMap<>();

        if (!respaldo.isEmpty()) {

            String ruta = UUID.randomUUID().toString() + ".pdf";
            Path rutaArchivo = Paths.get("recursos/uploads/memorandums").resolve(ruta).toAbsolutePath();
            try {
                //nombreArchivo = UUID.randomUUID().toString();
                //Path rutaArchivo = uploadService.getPath("memorandums/" + nombreArchivo + ".pdf");
                Files.copy(respaldo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir el respaldo "+e);
                response.put("error", e);
                System.out.println("error "+e);
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreArchivoAnterior = memorandum.getNombreArchivo() + ".pdf";
            uploadService.eliminarArchivos(nombreArchivoAnterior, "recursos/uploads/memorandums");
            memorandum.setNombreArchivo(ruta);
            memorandumService.save(memorandum);

            response.put("memorandum", memorandum);
            response.put("mensaje", "Has subido correctamente la imagen: " + ruta);
        }

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/memorandum/file/{idFilePersonal}")
    public List<Memorandum> listarMemorandumsByIdFilePersonal(@PathVariable Long idFilePersonal) {
        return memorandumService.listarMemorandumsByIdFilePersonal(idFilePersonal);
    }

    @GetMapping("/memorandum/all/{idFilePersonal}")
    public List<Memorandum> getAllMemorandumsByIdFilePersonal(@PathVariable Long idFilePersonal) {
        return memorandumService.getAllMemorandumsByIdFilePersonal(idFilePersonal);
    }

    @GetMapping("/memorandum/uploads/{nombreArchivo:.+}")
    public ResponseEntity<Resource> cargarRecurso(@PathVariable String nombreArchivo) {

        Resource recurso = null;

        try {
            recurso = uploadService.cargarRecurso(nombreArchivo, "memorandums");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }

    @GetMapping("/memorandum/page/{page}/{idFilePersonal}/{nroMemorandum}")
    public Page<Memorandum> getAllMemos(@PathVariable Integer page, @PathVariable String nroMemorandum,
                                        @PathVariable Long idFilePersonal) {
        return memorandumService.findByMemorandumsByFilePersonal(idFilePersonal, nroMemorandum,
                PageRequest.of(page, 12));
    }
    
    
    @GetMapping("/memorandum/obtenerPDF/{id}")
    public ResponseEntity<?> obtenerPDF(HttpServletResponse res, @PathVariable Long id) throws FileNotFoundException, IOException {
        Map<String, Object> response = new HashMap<>();
        try {
            Memorandum memorandum = memorandumService.findById(id);
            Path pdf = Paths.get("recursos/uploads/memorandums").resolve(memorandum.getNombreArchivo()).toAbsolutePath();
            File file = ResourceUtils.getFile(pdf.toString());
            byte[] fileContent = Files.readAllBytes(file.toPath());
            String b64 = Base64.getEncoder().encodeToString(fileContent);

            response.put("codigo", 1);
            response.put("mensaje", "PDF generado");
            response.put("pdf", b64);
        } catch (Exception e) {
            response.put("codigo", 0);
            response.put("mensaje", "Error generando PDF" +e );
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
