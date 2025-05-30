package bo.gob.bja.rrhhbackend.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import bo.gob.bja.rrhhbackend.services.*;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.util.ResourceUtils;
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

import bo.gob.bja.rrhhbackend.dto.AdministrativoDTO;
import bo.gob.bja.rrhhbackend.dto.BirtDayEmpleadoDTO;
import bo.gob.bja.rrhhbackend.dto.MedicoAsignacionDTO;
import bo.gob.bja.rrhhbackend.dto.MedicoDTO;
import bo.gob.bja.rrhhbackend.entities.Administrativo;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.entities.ParametrosReporteEmpleados;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@RestController
@RequestMapping("/api")
public class EmpleadoRestCtrl {


    @Autowired
    IFileUploaderService fileService;

    @Autowired
    private IEmpleadoService empleadoService;

    @Autowired
    private IAdministrativoService administrativoService;

    @Autowired
    private IMedicoService medicoService;

    @Autowired
    private IUploadFileService uploadService;

    @Autowired
    private IFilePersonalService filePersonalService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    DataSource localDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReportePersonalRestCtrl.class);

    @GetMapping("/empleado")
    public List<Empleado> index() {
        return empleadoService.findAll();
    }

    @GetMapping("/empleado/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Empleado empleado = null;
        Map<String, Object> response = new HashMap<>();

        try {
            empleado = empleadoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (empleado == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Empleado>(empleado, HttpStatus.OK);
    }

    @GetMapping("/empleado/medico/{id}")
    public ResponseEntity<?> getMedico(@PathVariable Long id) {

        Medico medico = null;
        Map<String, Object> response = new HashMap<>();

        try {
            medico = medicoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (medico == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Empleado>(medico, HttpStatus.OK);
    }

    @GetMapping("/empleado/page/{page}/{nombre}")
    public Page<Empleado> index(@PathVariable Integer page, @PathVariable String nombre) {
        return empleadoService.findEmpleado(nombre, PageRequest.of(page, 10));
    }

    @GetMapping("/empleado/administrativo/page/{page}/{nombre}/{estado}")
    public Page<AdministrativoDTO> EmpleadosAdministrativos(@PathVariable Integer page, @PathVariable String nombre, @PathVariable String estado) {

        Page<AdministrativoDTO> administrativo = null;

        switch (estado) {
            case "A":
                administrativo = administrativoService.listarAdministrativosActivos(nombre, PageRequest.of(page, 12));

                if (administrativo.isEmpty() && page != 0) {
                    administrativo = administrativoService.listarAdministrativosActivos(nombre, PageRequest.of(0, 12));
                }

                break;
            case "P":
                administrativo = administrativoService.listarAdministrativosPasivos(nombre, PageRequest.of(page, 12));

                if (administrativo.isEmpty() && page != 0) {
                    administrativo = administrativoService.listarAdministrativosPasivos(nombre, PageRequest.of(0, 12));
                }

                break;
            default:
                administrativo = administrativoService.listarAdministrativos(nombre, PageRequest.of(page, 12));

                if (administrativo.isEmpty() && page != 0) {
                    administrativo = administrativoService.listarAdministrativos(nombre, PageRequest.of(0, 12));
                }

                break;
        }

        return administrativo;

    }

    @GetMapping("/empleado/medico/page/{page}/{nombre}/{estado}")
    public Page<MedicoDTO> EmpleadosMedicos(@PathVariable Integer page, @PathVariable String nombre, @PathVariable String estado) {

        Page<MedicoDTO> medico = null;
        switch (estado) {
            case "A":
                medico = medicoService.listarMedicosActivos(nombre, PageRequest.of(page, 12));

                if (medico.isEmpty() && page != 0) {
                    medico = medicoService.listarMedicosActivos(nombre, PageRequest.of(0, 12));
                }

                break;
            case "P":
                medico = medicoService.listarMedicosPasivos(nombre, PageRequest.of(page, 12));

                if (medico.isEmpty() && page != 0) {
                    medico = medicoService.listarMedicosPasivos(nombre, PageRequest.of(0, 12));
                }

                break;
            default:
                medico = medicoService.listarMedicos(nombre, PageRequest.of(page, 12));

                if (medico.isEmpty() && page != 0) {
                    medico = medicoService.listarMedicos(nombre, PageRequest.of(0, 12));
                }

                break;
        }

        return medico;
    }

    @GetMapping("/empleado/documento/{nroDocumento}")
    public Integer empleadoByNroDocumento(@PathVariable String nroDocumento) {
        return empleadoService.findByNroDocumento(nroDocumento);
    }

    @GetMapping("/empleado/documento/{nroDocumento}/complemento/{complemento}")
    public Integer empleadoByNroDocumentoAndComplemento(@PathVariable String nroDocumento, @PathVariable String complemento) {
        return empleadoService.findByNroDocumentoAndComplemento(nroDocumento, complemento);
    }

    @GetMapping("/empleado/idtipodocumento/{idTipoDocumento}")
    public Integer empleadoByNroDocumentoAndComplemento(@PathVariable Integer idTipoDocumento) {
        return empleadoService.findByIdTipoDocumento(idTipoDocumento);
    }

    @PostMapping("/empleado")
    public ResponseEntity<?> create(@RequestBody Empleado empleado) {

        Empleado empleadoNew = null;
        FilePersonal filePersonal = new FilePersonal();

        Map<String, Object> response = new HashMap<>();

        try {
            empleadoNew = empleadoService.save(empleado);
            filePersonal.setEmpleado(empleadoNew);
            filePersonalService.save(filePersonal);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("empleado", empleadoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/empleado/administrativo")
    public ResponseEntity<?> createAdministrativo(@RequestBody Administrativo administrativo) {

        Administrativo administrativoNew = null;
        Empleado empleadoActual = null;

        FilePersonal filePersonal = new FilePersonal();

        Map<String, Object> response = new HashMap<>();

        administrativo.setFilePersonal(null);

        try {
            administrativo.setNombres(administrativo.getNombres().trim());
            administrativo.setPrimerApellido(administrativo.getPrimerApellido().trim());

            if (administrativo.getSegundoApellido() != null) {
                administrativo.setSegundoApellido(administrativo.getSegundoApellido().trim());
            } else {
                administrativo.setSegundoApellido("");
            }

            administrativoNew = administrativoService.save(administrativo);

            empleadoActual = empleadoService.findById(administrativoNew.getIdpersona());
            filePersonal.setEmpleado(empleadoActual);
            filePersonalService.save(filePersonal);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("administrativo", administrativoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/empleado/administrativo/{id}")
    public ResponseEntity<?> updateAdministrativo(@RequestBody Administrativo administrativo, @PathVariable Long id) {

        Administrativo administrativoActual = administrativoService.findById(id);
        Administrativo administrativoUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (administrativoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            administrativoActual.setCelular(administrativo.getCelular());
            administrativoActual.setComplemento(administrativo.getComplemento());
            administrativoActual.setCorreoElectronico(administrativo.getCorreoElectronico());
            administrativoActual.setDireccion(administrativo.getDireccion());
            administrativoActual.setFechaNacimiento(administrativo.getFechaNacimiento());
            administrativoActual.setGenero(administrativo.getGenero());
            administrativoActual.setNombres(administrativo.getNombres());
            administrativoActual.setNroDocumento(administrativo.getNroDocumento());
            administrativoActual.setPrimerApellido(administrativo.getPrimerApellido());
            administrativoActual.setSegundoApellido(administrativo.getSegundoApellido());
            administrativoActual.setTelefono(administrativo.getTelefono());
            administrativoActual.setTipoDocumento(administrativo.getTipoDocumento());
            administrativoActual.setTipoSangre(administrativo.getTipoSangre());
            administrativoActual.setTercerApellido(administrativo.getTercerApellido());

            administrativoUpdate = administrativoService.save(administrativoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("administrativo", administrativoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/empleado/medico/{id}")
    public ResponseEntity<?> updateMedico(@RequestBody Medico medico, @PathVariable Long id) {

        Medico medicoActual = medicoService.findById(id);
        Medico medicoUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (medicoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            medicoActual.setCelular(medico.getCelular());
            medicoActual.setComplemento(medico.getComplemento());
            medicoActual.setCorreoElectronico(medico.getCorreoElectronico());
            medicoActual.setDireccion(medico.getDireccion());
            medicoActual.setFechaNacimiento(medico.getFechaNacimiento());
            medicoActual.setGenero(medico.getGenero());
            medicoActual.setNombres(medico.getNombres());
            medicoActual.setNroDocumento(medico.getNroDocumento());
            medicoActual.setPrimerApellido(medico.getPrimerApellido());
            medicoActual.setSegundoApellido(medico.getSegundoApellido());
            medicoActual.setTelefono(medico.getTelefono());
            medicoActual.setTipoDocumento(medico.getTipoDocumento());
            medicoActual.setTipoSangre(medico.getTipoSangre());
            medicoActual.setMatriculaColegioMedico(medico.getMatriculaColegioMedico());
            medicoActual.setExtension(medico.getExtension());
            medicoActual.setTercerApellido(medico.getTercerApellido());

            medicoUpdate = medicoService.save(medicoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("medico", medicoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/empleado/medico")
    public ResponseEntity<?> createMedico(@RequestBody Medico medico) {

        Medico medicoNew = null;
        Empleado empleadoActual = null;

        FilePersonal filePersonal = new FilePersonal();

        Map<String, Object> response = new HashMap<>();

        medico.setFilePersonal(null);

        try {
            medico.setNombres(medico.getNombres().trim());
            medico.setPrimerApellido(medico.getPrimerApellido().trim());

            if (medico.getSegundoApellido() != null) {
                medico.setSegundoApellido(medico.getSegundoApellido().trim());
            } else {
                medico.setSegundoApellido("");
            }

            medicoNew = medicoService.save(medico);

            empleadoActual = empleadoService.findById(medicoNew.getIdpersona());
            filePersonal.setEmpleado(empleadoActual);
            filePersonalService.save(filePersonal);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("medico", medicoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/empleado/{id}")
    public ResponseEntity<?> update(@RequestBody Empleado empleado, @PathVariable Long id) {

        Empleado empleadoActual = empleadoService.findById(id);
        Empleado empleadoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (empleadoActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            empleadoActual.setCelular(empleado.getCelular());
            empleadoActual.setComplemento(empleado.getComplemento());
            empleadoActual.setCorreoElectronico(empleado.getCorreoElectronico());
            empleadoActual.setDireccion(empleado.getDireccion());
            empleadoActual.setFechaNacimiento(empleado.getFechaNacimiento());
            empleadoActual.setGenero(empleado.getGenero());
            empleadoActual.setNombres(empleado.getNombres());
            empleadoActual.setNroDocumento(empleado.getNroDocumento());
            empleadoActual.setPrimerApellido(empleado.getPrimerApellido());
            empleadoActual.setSegundoApellido(empleado.getSegundoApellido());
            empleadoActual.setTelefono(empleado.getTelefono());
            empleadoActual.setTipoDocumento(empleado.getTipoDocumento());
            empleadoActual.setTipoSangre(empleado.getTipoSangre());

            empleadoUpdate = empleadoService.save(empleadoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("empleado", empleadoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/empleado/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            empleadoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

    @PostMapping("/empleado/upload")
    public ResponseEntity<?> upload(@RequestParam("archivo") MultipartFile archivo, @RequestParam("id") Long id) {
        Map<String, Object> response = new HashMap<>();

        Empleado empleado = empleadoService.findById(id);

        if (!archivo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = uploadService.copiar(archivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreFotoAnterior = empleado.getFoto();

            uploadService.eliminar(nombreFotoAnterior);

            empleado.setFoto(nombreArchivo);

            empleadoService.save(empleado);

            response.put("empleado", empleado);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);

        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/empleado/administrativo/upload")
    public ResponseEntity<?> uploadAdministrativo(@RequestParam("archivo") MultipartFile archivo, @RequestParam("id") Long id) {
        Map<String, Object> response = new HashMap<>();

        Administrativo administrativo = administrativoService.findById(id);

        if (!archivo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = uploadService.copiar(archivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                //response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                response.put("error", e.getMessage().concat(": "));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreFotoAnterior = administrativo.getFoto();

            uploadService.eliminar(nombreFotoAnterior);

            administrativo.setFoto(nombreArchivo);

            administrativoService.save(administrativo);

            response.put("administrativo", administrativo);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);

        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/empleado/medico/upload")
    public ResponseEntity<?> uploadMedico(@RequestParam("archivo") MultipartFile archivo, @RequestParam("id") Long id) {
        Map<String, Object> response = new HashMap<>();

        Medico medico = medicoService.findById(id);

        if (!archivo.isEmpty()) {

            String nombreArchivo = null;
            try {
                nombreArchivo = uploadService.copiar(archivo);
            } catch (IOException e) {
                response.put("mensaje", "Error al subir la imagen del empleado");
                response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

            String nombreFotoAnterior = medico.getFoto();

            uploadService.eliminar(nombreFotoAnterior);

            medico.setFoto(nombreArchivo);

            medicoService.save(medico);

            response.put("medico", medico);
            response.put("mensaje", "Has subido correctamente la imagen: " + nombreArchivo);

        }

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @GetMapping("/uploads/img/{nombreFoto:.+}")
    public ResponseEntity<Resource> verFoto(@PathVariable String nombreFoto) {

        Resource recurso = null;

        try {
            recurso = uploadService.cargar(nombreFoto);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        HttpHeaders cabecera = new HttpHeaders();
        cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");

        return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }

    @GetMapping("/empleado/reporte/{tipo}/{tipoPersonal}/{estado}")
    public void reporteAdministrativo(HttpServletResponse response, @PathVariable String tipo, @PathVariable String tipoPersonal, @PathVariable String estado) throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();

        Path reporte;
        if ("ADMINISTRATIVO".equals(tipoPersonal)) {
            reporte = Paths.get(rutareporte + "/personal").resolve("reporteEmpleadosAdministrativos.jrxml").toAbsolutePath();
        } else {
            reporte = Paths.get(rutareporte + "/personal").resolve("reporteEmpleadosMedicos.jrxml").toAbsolutePath();
        }

        switch (estado) {
            case "A":
                estado = "true";
                break;
            case "P":
                estado = "false";
                break;
            default:
                estado = "%";
                break;
        }

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("estado", estado);


        try (Connection conexion = localDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            if ("ADMINISTRATIVO".equals(tipoPersonal)) {
                response.setHeader("Content-disposition", "inline; filename=reporteEmpleadosAdministrativos." + tipo);
            } else {
                response.setHeader("Content-disposition", "inline; filename=reporteEmpleadosMedicos." + tipo);
            }

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    /*reportes excel sin formato*/
    @PostMapping("/empleado/reporte/excel")
    public void reportePersonalMedicoExcel(HttpServletResponse response, @RequestBody ParametrosReporteEmpleados parametrosReporteEmpleados) throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path reporte;
        if ("ADMINISTRATIVO".equals(parametrosReporteEmpleados.getTipoPersonal())) {
            reporte = Paths.get(rutareporte + "/personal").resolve("reporteEmpleadosAdministrativosExcel.jrxml").toAbsolutePath();
        } else {
            reporte = Paths.get(rutareporte + "/personal").resolve("reporteEmpleadosMedicosExcel.jrxml").toAbsolutePath();
        }

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", parametrosReporteEmpleados.getFormato());
        datos.put("usuario", usuario.getUsuario());

        try (Connection conexion = localDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");

            if ("ADMINISTRATIVO".equals(parametrosReporteEmpleados.getTipoPersonal())) {
                response.setHeader("Content-disposition", "inline; filename=reporteEmpleadosAdministrativosExcel.xlsx");
            } else {
                response.setHeader("Content-disposition", "inline; filename=reporteEmpleadosMedicosExcel.xlsx");
            }

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/empleado/medico/infraestructura/{page}/{nombre}/{id}")
    public Page<MedicoAsignacionDTO> EmpleadosMedicosInfraestructura(@PathVariable Integer page, @PathVariable String nombre, @PathVariable Long id) {

        Page<MedicoAsignacionDTO> medico = medicoService.listarMedicosInfraestructuraAsignacion(nombre, PageRequest.of(page, 10), id);

        if (medico.isEmpty() && page != 0) {
            medico = medicoService.listarMedicosInfraestructuraAsignacion(nombre, PageRequest.of(0, 10), id);
        }

        return medico;
    }

    @GetMapping("/empleado/administrativo/infraestructura/{page}/{nombre}/{id}")
    public Page<AdministrativoDTO> EmpleadosAdministrativosInfraestructura(@PathVariable Integer page, @PathVariable String nombre, @PathVariable Long id) {

        Page<AdministrativoDTO> administrativo = administrativoService.listarAdministrativosInfraestructura(nombre, PageRequest.of(page, 10), id);

        if (administrativo.isEmpty() && page != 0) {
            administrativo = administrativoService.listarAdministrativosInfraestructura(nombre, PageRequest.of(0, 10), id);
        }

        return administrativo;
    }

    //reporte Medicos
    @GetMapping("/empleado/reporte/medico/{tipo}/{iduo}")
    public void reporteMedico(HttpServletResponse response, @PathVariable Long iduo, @PathVariable String tipo) throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteEmpleadoMedicosCoordinacion.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String id = iduo.toString();
        if (iduo == 2) {
            id = "%";
        }
        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", usuario.getUsuario());
        datos.put("iduo", id);

        try (Connection conexion = localDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }

            response.setHeader("Content-disposition", "inline; filename=reporteEmpleadoMedicosCoordinacion." + tipo);

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }
    //

    @GetMapping("/empleado/codigoMaximo/medico/{nroDocumento}")
    public Empleado codigoMaximoMedico(@PathVariable String nroDocumento) {
        return empleadoService.codigoSiguienteEmpleadoMedico(nroDocumento);
    }

    @GetMapping("/empleado/codigoMaximo/administrativo/{nroDocumento}")
    public Empleado codigoMaximoAdministrativo(@PathVariable String nroDocumento) {
        return empleadoService.codigoSiguienteEmpleadoAdministrativo(nroDocumento);
    }

    /*reportes excel sin formato coordinacion*/
    @GetMapping("/empleado/reporte/medico/coordinacion/{iduo}")
    public void reportePersonalMedicoExcel(HttpServletResponse response, @PathVariable Long iduo) throws JRException, IOException, SQLException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        Path reporte = Paths.get(rutareporte + "/personal").resolve("reporteEmpleadoMedicosCoordinacionExcel.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        String id;

        if (iduo == 2) {
            id = "%";
        } else {
            id = iduo.toString();
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("format", "xlsx");
        datos.put("usuario", usuario.getUsuario());
        datos.put("iduo", id);

        try (Connection conexion = localDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/vnd.ms-excel");

            response.setHeader("Content-disposition", "inline; filename=reporteEmpleadoMedicosCoordinacionExcel.xlsx");

            OutputStream outStream = response.getOutputStream();
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/empleado/medicoInfraestructura/{page}/{nombre}/{id}")
    public Page<MedicoDTO> EmpleadosMedicosPorInfraestructura(@PathVariable Integer page, @PathVariable String nombre, @PathVariable Long id) {

        Page<MedicoDTO> medico = null;

        switch (id.intValue()) {
            case 0:
                medico = medicoService.listarMedicos(nombre, PageRequest.of(page, 12));
                if (medico.isEmpty() && page != 0) {
                    medico = medicoService.listarMedicos(nombre, PageRequest.of(0, 12));
                }
                break;
            case -1:
                medico = medicoService.listarMedicosInfraestructuraSinCondicion(nombre, PageRequest.of(page, 12));
                if (medico.isEmpty() && page != 0) {
                    medico = medicoService.listarMedicosInfraestructuraSinCondicion(nombre, PageRequest.of(0, 12));
                }
                break;
            default:
                medico = medicoService.listarMedicosInfraestructura(nombre, PageRequest.of(page, 12), id);
                if (medico.isEmpty() && page != 0) {
                    medico = medicoService.listarMedicosInfraestructura(nombre, PageRequest.of(0, 12), id);
                }
        }

        return medico;

    }

    @GetMapping("/empleado/administrativoInfraestructura/{page}/{nombre}/{id}")
    public Page<AdministrativoDTO> EmpleadosAdministrativosPorInfraestructura(@PathVariable Integer page, @PathVariable String nombre, @PathVariable Long id) {

        Page<AdministrativoDTO> administrativo = null;

        switch (id.intValue()) {
            case 0:
                administrativo = administrativoService.listarAdministrativos(nombre, PageRequest.of(page, 12));
                if (administrativo.isEmpty() && page != 0) {
                    administrativo = administrativoService.listarAdministrativos(nombre, PageRequest.of(0, 12));
                }
                break;
            case -1:
                administrativo = administrativoService.listarAdministrativosInfraestructuraSinCondicion(nombre, PageRequest.of(page, 12));
                if (administrativo.isEmpty() && page != 0) {
                    administrativo = administrativoService.listarAdministrativosInfraestructuraSinCondicion(nombre, PageRequest.of(0, 12));
                }
                break;
            default:
                administrativo = administrativoService.listarAdministrativosInfraestructura(nombre, PageRequest.of(page, 12), id);
                if (administrativo.isEmpty() && page != 0) {
                    administrativo = administrativoService.listarAdministrativosInfraestructura(nombre, PageRequest.of(0, 12), id);
                }
        }

        return administrativo;

    }

    @GetMapping("/empleado/birtDay/{idInfraestructura}")
    public ResponseEntity<?> empleadosBirtDay(@PathVariable Long idInfraestructura) {

        List<BirtDayEmpleadoDTO> empleadosBirtDay = null;
        Map<String, Object> response = new HashMap<>();

        try {
            empleadosBirtDay = empleadoService.birtDayEmpleado(idInfraestructura);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>(empleadosBirtDay, HttpStatus.OK);
    }

    // import

    @PostMapping("/empleado/uploadFile")
    ResponseEntity<Map<String, Object>> uploadFile(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        try {
            fileService.uploadFile(file);
            response.put("mensaje", "Se cargó el archivo correctamente : " + file.getOriginalFilename());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("mensaje", "No se pudo cargar el archivo : " + file.getOriginalFilename() + "!");
            return new ResponseEntity<>(response, HttpStatus.EXPECTATION_FAILED);
        }
    }

    @Autowired
    IExcelAdminService excelAdminService;

    @PostMapping("/empleado/import/admin")
    public ResponseEntity<Map<String, Object>> importAdmin(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Administrativo> excelDataAsList = excelAdminService.readDataExcel(file.getInputStream());
            excelDataAsList.remove(excelDataAsList.size() - 1);
            int noOfRecords = excelAdminService.saveExcelData(excelDataAsList);
        } catch (IOException e) {
            response.put("mensaje", "No se pudo imporrtar datos !!");
            return new ResponseEntity<>(response, HttpStatus.EXPECTATION_FAILED);
        }

        response.put("mensaje", "Datos guardados exitosamente !!");

        return ResponseEntity.ok(response);
    }

}
