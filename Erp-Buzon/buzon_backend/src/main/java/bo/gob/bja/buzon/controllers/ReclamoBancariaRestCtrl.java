package bo.gob.bja.buzon.controllers;

import bo.gob.bja.buzon.entities.Beneficiario;
import bo.gob.bja.buzon.entities.ReclamoBancaria;
import bo.gob.bja.buzon.services.IBeneficiarioService;
import bo.gob.bja.buzon.services.IReclamoBancariaService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

@RestController
@RequestMapping("/api")
public class ReclamoBancariaRestCtrl {

    @Autowired
    private IReclamoBancariaService reclamobancariaService;

    @Autowired
    private IBeneficiarioService benficiarioService;

    @Value("${ruta.archivos}")
    private String rutaarchivos;

    @GetMapping("/reclamobancaria/page/{page}/{idDepartamento}")
    public Page<ReclamoBancaria> index(@PathVariable Integer page, @PathVariable Long idDepartamento) {
        return reclamobancariaService.listarReclamoBancaria(PageRequest.of(page, 10), idDepartamento);
    }

    @GetMapping("/reclamobancaria/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ReclamoBancaria reclamo = null;
        Map<String, Object> response = new HashMap<>();

        try {
            reclamo = reclamobancariaService.findById(id);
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

    @PostMapping("/reclamobancaria")
    public ResponseEntity<?> create(@RequestBody ReclamoBancaria reclamo) {

        ReclamoBancaria reclamoNew = null;

        Beneficiario registrado = null;
        registrado = benficiarioService.findByDocumentoIdentidad(reclamo.getBeneficiario().getDocumentoIdentidad());

        Map<String, Object> response = new HashMap<>();
        try {
            Beneficiario benneficiarioGuardado;

            if (registrado != null) {                
                benneficiarioGuardado = registrado;
            } else {
                Beneficiario nuevoBeneficiario = new Beneficiario();
                nuevoBeneficiario.setNombreCompleto(reclamo.getBeneficiario().getNombreCompleto());
                nuevoBeneficiario.setDocumentoIdentidad(reclamo.getBeneficiario().getDocumentoIdentidad());
                nuevoBeneficiario.setCelular(reclamo.getBeneficiario().getCelular());
                nuevoBeneficiario.setCorreoElectronico(reclamo.getBeneficiario().getCorreoElectronico());
                nuevoBeneficiario.setPrimerApellido(reclamo.getBeneficiario().getPrimerApellido());
                nuevoBeneficiario.setSegundoApellido(reclamo.getBeneficiario().getSegundoApellido());
                nuevoBeneficiario.setTercerApellido(reclamo.getBeneficiario().getTercerApellido());
                nuevoBeneficiario.setPrimerNombre(reclamo.getBeneficiario().getPrimerNombre());
                nuevoBeneficiario.setSegundoNombre(reclamo.getBeneficiario().getSegundoNombre());
                nuevoBeneficiario.setFechaNacimiento(reclamo.getBeneficiario().getFechaNacimiento());
                nuevoBeneficiario.setId(reclamo.getBeneficiario().getId());
                nuevoBeneficiario.setIdBeneficiario(reclamo.getBeneficiario().getIdBeneficiario());

                benneficiarioGuardado = benficiarioService.save(nuevoBeneficiario);
            }

            Date hoy = new Date(System.currentTimeMillis());
            reclamo.setFecharegistro(hoy);
            reclamo.setMotivo(reclamo.getMotivo().toUpperCase());
            reclamo.setBeneficiario(benneficiarioGuardado);
            reclamoNew = reclamobancariaService.save(reclamo);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("reclamo", reclamoNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/reclamobancaria/{id}")
    public ResponseEntity<?> update(@RequestBody ReclamoBancaria reclamo, @PathVariable Long id) {

        ReclamoBancaria reclamoActual = reclamobancariaService.findById(id);
        ReclamoBancaria reclamoUpdate = null;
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

            reclamoUpdate = reclamobancariaService.save(reclamoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("reclamo", reclamoUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/reclamobancaria/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            reclamobancariaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @PutMapping("/reclamobancaria/respaldo")
    public ResponseEntity<?> updateRespaldo(@RequestParam("respaldo") MultipartFile respaldo, @RequestParam("idReclamo") Long idReclamo) {

        ReclamoBancaria reclamoBancariaActual = reclamobancariaService.findById(idReclamo);
        ReclamoBancaria reclamoBancariaUpdate;
        Map<String, Object> response = new HashMap<>();

        if (reclamoBancariaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idReclamo.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        if (!respaldo.isEmpty()) {
            String nombreArchivoAnterior = reclamoBancariaActual.getRutarespaldo();

            if (nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
                Path rutaArchivoAnterior = Paths.get(rutaarchivos).resolve(nombreArchivoAnterior).toAbsolutePath();
                File archivoAnterior = rutaArchivoAnterior.toFile();
                if (archivoAnterior.exists() && archivoAnterior.canRead()) {
                    archivoAnterior.delete();
                }
            }

            String extractobancarioruta = UUID.randomUUID().toString() + ".jpg";
            Path rutaArchivo = Paths.get(rutaarchivos).resolve(extractobancarioruta).toAbsolutePath();

            try {
                //Files.copy(extractobancario.getInputStream(), rutaArchivo);

                BufferedImage imagen = ImageIO.read(respaldo.getInputStream());
                BufferedImage imagenRedimensionada = reclamobancariaService.redimension(imagen, 1024, 768);
                ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo.toString()));

            } catch (IOException e) {
                response.put("mensaje", "Error al subir las imagenes");
                //response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                response.put("error", e.getMessage());
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            reclamoBancariaActual.setRutarespaldo(extractobancarioruta);
        }

        try {
            reclamoBancariaUpdate = reclamobancariaService.save(reclamoBancariaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("reclamo", reclamoBancariaUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/reclamobancaria/buscar/reclamo/{carnet}/{fechanacimiento}")
    public List<ReclamoBancaria> buscarReclamo(@PathVariable String carnet, @PathVariable Date fechanacimiento) {
        return reclamobancariaService.buscarReclamoBancaria(carnet, fechanacimiento);
    }
}
