package bo.gob.bja.rrhhbackend.controllers;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import bo.gob.bja.rrhhbackend.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import bo.gob.bja.rrhhbackend.entities.Adenda;
import bo.gob.bja.rrhhbackend.entities.CondicionLaboral;
import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Planta;
import bo.gob.bja.rrhhbackend.entities.RecindirCondicionLaboral;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class CondicionLaboralCtrl {

    @Autowired
    private ICondicionLaboralService condicionLaboralService;

    @Autowired
    private IFilePersonalService filePersonalService;

    @Autowired
    private IContratoService contratoService;

    @Autowired
    private IPlantaService plantaService;

    @Autowired
    private IAdendaService adendaService;

    @Autowired
    private IRecindirCondicionLaboralService recindirCondicionLaboralService;

    @Autowired
    private IUploadFileService uploadService;

    @GetMapping("/condicionlaboral/contrato/{idCondicionLaboral}")
    public List<Contrato> listContrato(@PathVariable Long idCondicionLaboral) {
        return contratoService.findByIdCondicionLaboralAndEstadoTrue(idCondicionLaboral);
    }

    @GetMapping("/condicionlaboral/contrato/{page}/{tipoContrato}/{filePersonal}")
    public Page<Contrato> getContratoByFuenteFinanciamientoAndFilePersonal(@PathVariable Integer page,
            @PathVariable TipoContrato tipoContrato, @PathVariable FilePersonal filePersonal) {
        return contratoService.findByTipoContratoAndFilePersonal(tipoContrato, filePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/condicionlaboral/planta/{page}/{filePersonal}")
    public Page<Planta> getPlantaByFilePersonal(@PathVariable Integer page, @PathVariable FilePersonal filePersonal) {
        return plantaService.findByFilePersonalOrderByEstadoDesc(filePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/condicionlaboral")
    public List<CondicionLaboral> index() {
        return condicionLaboralService.findAll();
    }

    @GetMapping("/condicionlaboral/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        CondicionLaboral condicionLaboral = null;
        Map<String, Object> response = new HashMap<>();

        try {
            condicionLaboral = condicionLaboralService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (condicionLaboral == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<CondicionLaboral>(condicionLaboral, HttpStatus.OK);
    }

    @GetMapping("/condicionlaboral/filepersonal/{empleado}")
    public ResponseEntity<?> show(@PathVariable Empleado empleado) {

        FilePersonal filePersonal = null;
        Map<String, Object> response = new HashMap<>();

        try {
            filePersonal = filePersonalService.findByEmpleado(empleado);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (filePersonal == null) {
            response.put("mensaje",
                    "El ID: ".concat(empleado.getIdpersona().toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<FilePersonal>(filePersonal, HttpStatus.OK);
    }

    @GetMapping("/condicionlaboral/activo/{filepersonal}")
    public CondicionLaboral datoCondicionLaboral(@PathVariable FilePersonal filepersonal) {
        return condicionLaboralService.findByFilePersonalAndEstadoTrue(filepersonal);
    }

    @PostMapping("/condicionlaboral/recindir")
    public ResponseEntity<?> recindir(@RequestBody RecindirCondicionLaboral recindirCondicionLaboral) {

        CondicionLaboral condicionLaboralActual = condicionLaboralService
                .findById(recindirCondicionLaboral.getCondicionlaboral().getIdCondicionLaboral());

        RecindirCondicionLaboral recindirCondicionLaboralNew = null;
        Contrato contrato = contratoService
                .findById(recindirCondicionLaboral.getCondicionlaboral().getIdCondicionLaboral());

        Map<String, Object> response = new HashMap<>();

        List<Adenda> listAdendaActivos = adendaService.findByContratoAndEstadoTrue(contrato);

        List<Adenda> listAdendaAdendas = adendaService.findByContrato(contrato);

        if (listAdendaActivos.isEmpty()) {
            try {
                recindirCondicionLaboralNew = recindirCondicionLaboralService.save(recindirCondicionLaboral);

                condicionLaboralActual.setEstado(false);
                condicionLaboralService.save(condicionLaboralActual);

                if (listAdendaAdendas.isEmpty())  contrato.setAdenda(false);
                else   contrato.setAdenda(true);
                
                contratoService.actulaizarFechaVigencia(recindirCondicionLaboral.getFechaRescindir(),
                        contrato.getIdCondicionLaboral());
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("recindirCondicionLaboral", recindirCondicionLaboralNew);
        } else {
            response.put("status", 406);
            response.put("mensaje", "No se realizo el registro, por que tiene una adenda activa");
        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/condicionlaboral/contrato")
    public ResponseEntity<?> create(@RequestBody Contrato contrato) {
        Contrato contratonew = null;
        Map<String, Object> response = new HashMap<>();
        try {
            contrato.setFechaVigencia(contrato.getFechaFin());
            contratonew = contratoService.save(contrato);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("contrato", contratonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/condicionlaboral/contrato/{id}")
    public ResponseEntity<?> update(@RequestBody Contrato contrato, @PathVariable Long id) {

        Contrato contratoActual = contratoService.findById(id);
        Contrato contratoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (contratoActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            contratoActual.setNroContrato(contrato.getNroContrato());
            contratoActual.setFechaFin(contrato.getFechaFin());
            contratoActual.setOrganigramaDetalle(contrato.getOrganigramaDetalle());
            contratoActual.setOficina(contrato.getOficina());
            contratoActual.setFechaIngreso(contrato.getFechaIngreso());

            contratoUpdate = contratoService.save(contratoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("contrato", contratoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/condicionlaboral/planta")
    public ResponseEntity<?> createPlanta(@RequestBody Planta planta) {
        Planta plantaNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate hoy = LocalDate.now();
        planta.setFechaIngreso(hoy);

        try {
            plantaNew = plantaService.save(planta);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("planta", plantaNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/condicionlaboral/recindirplanta")
    public ResponseEntity<?> recindirPlanta(@RequestBody RecindirCondicionLaboral recindirCondicionLaboral) {

        Planta plantaActual = plantaService
                .findById(recindirCondicionLaboral.getCondicionlaboral().getIdCondicionLaboral());
        RecindirCondicionLaboral recindirCondicionLaboralNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            recindirCondicionLaboralNew = recindirCondicionLaboralService.save(recindirCondicionLaboral);

            plantaActual.setFechaFinalizacion(LocalDate.now());
            plantaActual.setEstado(false);

            plantaService.save(plantaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("recindirCondicionLaboral", recindirCondicionLaboralNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/condicionlaboral/respaldo")
    public ResponseEntity<?> updateRespaldo(@RequestParam MultipartFile respaldo,
            @RequestParam Long idCondicionLaboral) {
        CondicionLaboral condicionLaboral = condicionLaboralService.findById(idCondicionLaboral);
        Map<String, Object> response = new HashMap<>();

        if (!respaldo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = UUID.randomUUID().toString();
                Path rutaArchivo = uploadService.getPath("condicionlaboral/" + nombreArchivo + ".jpg");
                Files.copy(respaldo.getInputStream(), rutaArchivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreArchivoAnterior = condicionLaboral.getRutaResplado() + ".jpg";
            uploadService.eliminarArchivos(nombreArchivoAnterior, "condicionlaboral");
            condicionLaboral.setRutaResplado(nombreArchivo);
            condicionLaboralService.save(condicionLaboral);

            response.put("condicionlaboral", condicionLaboral);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);
        }

        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    // Metodo para poder listar contratos con ruta respaldo distinto de null para el
    // gestor de archivos
    @GetMapping("/condicionlaboral/contratosrutarespaldo/{filePersonal}")
    public List<Contrato> getContratosWithRutaRespaldo(@PathVariable FilePersonal filePersonal) {
        return contratoService.findByRutaRespladoIsNullAndFilePersonal(filePersonal);
    }

    @GetMapping("/condicionlaboral/plantarutarespaldo/{filePersonal}")
    public List<Planta> getPlantaWithRutaRespaldo(@PathVariable FilePersonal filePersonal) {
        return plantaService.findByRutaRespladoIsNotNullAndFilePersonal(filePersonal);
    }

    @GetMapping("/condicionlaboral/uploads/{nombreArchivo:.+}")
    public ResponseEntity<Resource> cargarRecurso(@PathVariable String nombreArchivo) {

        Resource recurso = null;

        try {
            recurso = uploadService.cargarRecurso(nombreArchivo, "condicionlaboral");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }
}
