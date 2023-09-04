package bo.gob.bja.suppv.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.configuration.Functions;
import bo.gob.bja.suppv.entities.ActivacionSubsidio;
import bo.gob.bja.suppv.entitiesDtos.PackageToActivateDTO;
import bo.gob.bja.suppv.services.IActivacionSubsidioService;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;

@RestController
@RequestMapping("/api")
public class ActivacionSubsidioRestCtrl {

    @Autowired
    private IActivacionSubsidioService activacionSubsidioService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @GetMapping("/activacionSubsidio")
    public List<ActivacionSubsidio> index() {
        return activacionSubsidioService.findAll();
    }

    @GetMapping("/activacionSubsidio/enProceso")
    public ActivacionSubsidio enProceso() {
        return activacionSubsidioService.findByEstado("EN PROCESO");
    }

    @GetMapping("/activacionSubsidio/generateDetail/{page}/{fechaInicial}/{fechaFinal}")
    public ResponseEntity<?> generateDetail(@PathVariable Integer page, @PathVariable String fechaInicial,
            @PathVariable String fechaFinal) {

        //spliter
        String[] fi = fechaInicial.split("-");
        String anioFi = fi[0]; // anio
        String mesFi = fi[1]; // mes
        String diaFi = fi[2]; // dia
        
        String[] ff = fechaFinal.split("-");
        String anioFf = ff[0]; // anio
        String mesFf = ff[1]; // mes
        String diaFf = ff[2]; // dia
        
        fechaInicial = diaFi+"-"+mesFi+"-"+anioFi;
        
        fechaFinal =  diaFf+"-"+mesFf+"-"+anioFf;
        //

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate fechaInicialActivacion = LocalDate.parse(fechaInicial, formatter);
        LocalDate fechaFinalActivacion = LocalDate.parse(fechaFinal, formatter);

        List<PackageToActivateDTO> packagesToActive = null;
        Map<String, Object> response = new HashMap<>();

        try {
            packagesToActive = paqueteHabilitadoService.getAllPackageToActive(fechaInicialActivacion, fechaFinalActivacion);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("beneficiarioSuppv", Functions.convertToPage(packagesToActive, PageRequest.of(page, 10)));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/activacionSubsidio/page/{page}/{idGestion}/{buscar}")
    public Page<ActivacionSubsidio> findByDescripcion(@PathVariable Integer page, @PathVariable Long idGestion,
            @PathVariable String buscar) {

        if (buscar.equals("*")) {
            buscar = "%";
        }

        Page<ActivacionSubsidio> activaciones = activacionSubsidioService.findByDescripcion(buscar, idGestion,
                PageRequest.of(page, 10));

        if (activaciones.isEmpty() && page != 0) {
            activaciones = activacionSubsidioService.findByDescripcion(buscar, idGestion, PageRequest.of(0, 10));
        }
        return activaciones;
    }

    @GetMapping("/activacionSubsidio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ActivacionSubsidio activacionSubsidio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            activacionSubsidio = activacionSubsidioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (activacionSubsidio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(activacionSubsidio, HttpStatus.OK);
    }

    @PostMapping("/activacionSubsidio")
    public ResponseEntity<?> create(@RequestBody ActivacionSubsidio activacionSubsidio) {

        ActivacionSubsidio activacionInProccess = activacionSubsidioService.findByEstado("EN PROCESO");
        ActivacionSubsidio activacionSubsidioNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate dateSystem = LocalDate.now();
        String year = String.valueOf(dateSystem.getYear());

        if (year.equals(activacionSubsidio.getGestion().getGestion())) {
            if (activacionInProccess != null) {
                response.put("status", 200);
                response.put("mensaje",
                        "No es posible realizar el registro por que ya existe una Activación en proceso");
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                try {
                    activacionSubsidioNew = activacionSubsidioService.save(activacionSubsidio);
                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al realizar la consulta en la base de datos");
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                }
                response.put("status", 201);
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("activacionSubsidio", activacionSubsidioNew);
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
            }
        } else {
            response.put("status", 200);
            response.put("mensaje",
                    "No es posible realizar el registro, para realizar el registro debe seleccionar la gestión actual, gracias");
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @PutMapping("/activacionSubsidio/{id}")
    public ResponseEntity<?> update(@RequestBody ActivacionSubsidio activacionSubsidio, @PathVariable Long id) {

        ActivacionSubsidio activacionSubsidioActual = activacionSubsidioService.findById(id);
        ActivacionSubsidio activacionSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (activacionSubsidioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            activacionSubsidioActual.setDescripcionActivacion(activacionSubsidio.getDescripcionActivacion());
            activacionSubsidioActual.setDiasRegistroMedico(activacionSubsidio.getDiasRegistroMedico());
            activacionSubsidioActual.setDiasRevision(activacionSubsidio.getDiasRevision());
            activacionSubsidioActual.setFechaInicial(activacionSubsidio.getFechaInicial());
            activacionSubsidioActual.setFechaFinal(activacionSubsidio.getFechaFinal());
            activacionSubsidioActual.setMes(activacionSubsidio.getMes());

            activacionSubsidioUpdate = activacionSubsidioService.save(activacionSubsidio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("activacionSubsidio", activacionSubsidioUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/activacionSubsidio/cancel/{id}")
    public ResponseEntity<?> cancel(@RequestBody ActivacionSubsidio activacionSubsidio, @PathVariable Long id) {

        ActivacionSubsidio activacionSubsidioActual = activacionSubsidioService.findById(id);
        ActivacionSubsidio activacionSubsidioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (activacionSubsidioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            activacionSubsidioActual.setEstado("ANULADO");

            activacionSubsidioUpdate = activacionSubsidioService.save(activacionSubsidioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("activacionSubsidio", activacionSubsidioUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/activacionSubsidio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            activacionSubsidioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
