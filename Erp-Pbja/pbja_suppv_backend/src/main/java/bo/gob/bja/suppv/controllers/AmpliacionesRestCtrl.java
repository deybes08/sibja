package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Ampliacion;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.services.IAmpliacionService;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class AmpliacionesRestCtrl {

    @Autowired
    private IAmpliacionService ampliacionService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Value("${ruta.archivos}")
    private String rutaarchivos;

    @PutMapping("/ampliacion/respaldo")
    public ResponseEntity<?> updateRespaldo(
            @RequestParam("respaldo") MultipartFile respaldo,
            @RequestParam("idPaqueteHabilitado") Long idPaqueteHabilitado,
            @RequestParam("fechaLimite") String fechaLimite,
            @RequestParam("motivo") String motivo
    ) {

        PaqueteHabilitado paqueteActual = paqueteHabilitadoService.findByid(idPaqueteHabilitado);

        Ampliacion ampliacionNew = null;
        Ampliacion ampliacion = new Ampliacion();
        Map<String, Object> response = new HashMap<>();

        try {
            java.sql.Date.valueOf(fechaLimite);
        } catch (Exception e) {
            response.put("mensaje", "La fecha es requerida y debe tener el formato yyyy-MM-dd, ej: 1984-05-30");
            response.put("error", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        String[] fn = fechaLimite.split("-");
        String anioFn = fn[2]; // anio
        String mesFn = fn[1]; // mes
        String diaFn = fn[0]; // dia

        fechaLimite = diaFn + "-" + mesFn + "-" + anioFn;

        LocalDate fechaLimiteFormato = LocalDate.parse(fechaLimite);

        if (paqueteActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idPaqueteHabilitado.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        if (!respaldo.isEmpty()) {

            String ruta = UUID.randomUUID().toString() + ".pdf";
            Path rutaArchivo = Paths.get(rutaarchivos).resolve(ruta).toAbsolutePath();

            try {

                Files.copy(respaldo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir el archivo");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            ampliacion.setUrlArchivo(ruta);
            ampliacion.setMotivo(motivo);
            ampliacion.setNuevaFechaLimite(fechaLimiteFormato);
            ampliacion.setAnteriorFechaLimite(paqueteActual.getFechaVigente());
            ampliacion.setIdPaqueteHabilitado(paqueteActual.getIdPaqueteHabilitado());

            paqueteActual.setFechaVigente(fechaLimiteFormato);
            paqueteHabilitadoService.save(paqueteActual);
        }

        try {
            ampliacionNew = ampliacionService.save(ampliacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("ampliacion", ampliacionNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/ampliacion/{id}")
    public List<Ampliacion> findCausaActivos(@PathVariable Long id) {
        return ampliacionService.findByIdPaquete(id);
    }
}
