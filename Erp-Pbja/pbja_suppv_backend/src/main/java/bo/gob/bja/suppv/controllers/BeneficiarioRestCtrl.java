package bo.gob.bja.suppv.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import bo.gob.bja.suppv.entities.Beneficiario;
import bo.gob.bja.suppv.entities.Persona;
import bo.gob.bja.suppv.entities.TipoDocumento;
import bo.gob.bja.suppv.entitiesDtos.PersonaSedemDto;
import bo.gob.bja.suppv.entitiesDtos.ResponseSedemPersonaDTO;
import bo.gob.bja.suppv.entitiesSecondary.UpdateSintesis;
import bo.gob.bja.suppv.services.IBeneficiarioService;
import bo.gob.bja.suppv.services.IGestanteSuppvService;
import bo.gob.bja.suppv.services.IPersonaService;
import bo.gob.bja.suppv.services.ITipoDocumentoService;
import bo.gob.bja.suppv.services.IUpdateSintesisService;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@RestController
@RequestMapping("/api")
public class BeneficiarioRestCtrl {

    @Autowired
    @Qualifier("primaryDataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    @Autowired
    private IBeneficiarioService beneficiarioService;

    @Autowired
    private IPersonaService personaService;

    @Autowired
    private IUpdateSintesisService sintesisService;

    @Autowired
    private IGestanteSuppvService gestanteService;

    @Autowired
    private ITipoDocumentoService tipoDocumentoService;

    @Value("${url.restTemplatePersona}")
    private String urlSedem;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(ReporteTicketSubsidioRestCtrl.class);

    // revisar la busqueda a beneficiaros en la base de datos postgres
    @Value("${ruta.archivos}")
    private String rutaarchivos;

    private final static RestTemplate restTemplatePersona = new RestTemplate();
    private final static String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJCT05PIEpVQU5BIEFaVVJEVVkiLCJqdGkiOiJjMTBlMWU3ZC1lZjEwLTRiMmQtYTkyNS01MjU4NmE3YTk5ZDAiLCJ1aWQiOiI3OTYiLCJpcCI6IjE5Mi4xNjguMTAuMTU3IiwiSW5zdGl0dWNpb24iOiJHRVJFTkNJQSBERSBTVUJTSURJTyBZIEFSVElDVUxBQ0lPTiBQUk9EVUNUSVZBIiwic3VjdXJzYWwiOiJESVNUUklCVUlET1JBIExBIFBBWiAtIFNPUE9DQUNISSIsIklkSW5zdGl0dWNpb24iOiIxIiwiSWRTdWN1cnNhbCI6IjEiLCJMb2d1aW4iOiJCQVpVUkRVWS5VTklWIiwiUGVyZmlsIjoiUkVHSVNUUkFET1JfVU5JViIsIklkUGVyZmlsIjoiMTIiLCJFeHBlZGlkbyI6IkxBIFBBWiIsIk5yb0NJIjoiMTIzNDU2IiwiZXhwIjoxNzUwNTQ4MTI5LCJpc3MiOiJDYXBhY2l0YWNpb24iLCJhdWQiOiJBcHAgQ2FwYWNpdGFjaW9uIn0.6eRqKE3Kg5JkqyNX4ER7-kWlM5Ru9L8_ZjpKcOdUwFE";
    
    @GetMapping("/beneficiario")
    public List<Beneficiario> index() {
        return beneficiarioService.findAll();
    }

    @GetMapping("/beneficiario/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Beneficiario beneficiario;
        Map<String, Object> response = new HashMap<>();

        try {
            beneficiario = beneficiarioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (beneficiario == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        // agregar edad y mensaje de edad
        response.put("beneficiario", beneficiario);
        response.put("edadPersona", edadCadena(beneficiario.getFechaNacimiento()));
        response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.getFechaNacimiento()));
        //
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/beneficiario/buscar/{nroDocumento}")
    public ResponseEntity<?> getBeneficiaria(@PathVariable String nroDocumento) {

        Beneficiario beneficiario;
        Map<String, Object> response = new HashMap<>();

        nroDocumento = nroDocumento.replace("-", "");

        try {
            beneficiario = beneficiarioService.findPersonaBeneficiaria(nroDocumento);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (beneficiario == null) {
            response.put("mensaje", "El ID: ".concat(nroDocumento).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        // agregar edad y mensaje de edad
        response.put("beneficiario", beneficiario);
        response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.getFechaNacimiento()));
        //
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/beneficiario")
    public ResponseEntity<?> create(@RequestBody Beneficiario beneficiario) {

        Beneficiario beneficiarioNew = null;
        Beneficiario beneficiarioRegistrado = beneficiarioService.findBeneficiarioRegistrado(
                beneficiario.getNroDocumento(), beneficiario.getComplemento(), beneficiario.getFechaNacimiento());

        Map<String, Object> response = new HashMap<>();

        try {

            if( beneficiarioRegistrado != null ) {
                if( beneficiarioRegistrado.equals(beneficiario)) {
                    response.put("status", 400);
                    response.put("mensaje", "La beneficiaria ya se encuentra registrada en la base de datos del SUBSIDIO");
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.BAD_REQUEST);
                } 
            } 

            beneficiario.setCorreoElectronico("");
            beneficiario.setType_class("BENEFICIARIO");
            beneficiarioNew = beneficiarioService.save(beneficiario);

            response.put("status", 201);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
            response.put("beneficiario", beneficiarioNew);
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/beneficiario/{id}")
    public ResponseEntity<?> update(@RequestBody Beneficiario beneficiario, @PathVariable Long id) {

        Beneficiario beneficiarioActual = beneficiarioService.findById(id);
        Beneficiario beneficiarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (beneficiarioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        try {
            beneficiarioActual.setDefuncion(beneficiario.getDefuncion());
            beneficiarioActual.setTipoMigrado(beneficiario.getTipoMigrado());
            beneficiarioActual.setPais(beneficiario.getPais());
            beneficiarioActual.setTipoMigrado(beneficiario.getTipoMigrado());
            beneficiarioActual.setIdBeneficiarioMigrado(beneficiario.getIdBeneficiarioMigrado());
            beneficiarioActual.setCodigoUnicoMigrado(beneficiario.getCodigoUnicoMigrado());
            beneficiarioActual.setTercerApellido(beneficiario.getTercerApellido());
            beneficiarioActual.setPioc(beneficiario.getPioc());

            beneficiarioUpdate = beneficiarioService.save(beneficiarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("beneficiario", beneficiarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/beneficiario/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            beneficiarioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/beneficiario/{nroDocumento}/{fechaNacimiento}")
    public List<Beneficiario> index(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento) {
        return beneficiarioService.findByDocumentoAndFechaNacimiento(nroDocumento, Date.valueOf(fechaNacimiento));
    }

    public String edadCadena(LocalDate fechaNacimiento) {

        Integer anio = fechaNacimiento.getYear();
        Integer mes = fechaNacimiento.getMonthValue();
        Integer dia = fechaNacimiento.getDayOfMonth();

        Period edad = Period.between(LocalDate.of(anio, mes, dia), LocalDate.now());
        String mesCadena;
        if (edad.getMonths() == 1) {
            mesCadena = edad.getMonths() + " mes";
        } else {
            mesCadena = edad.getMonths() + " meses";
        }
        return edad.getYears() + " años y " + mesCadena;

    }

    public String menosEdadMensaje(LocalDate fechaNacimiento) {

        Integer anio = fechaNacimiento.getYear();
        Integer mes = fechaNacimiento.getMonthValue();
        Integer dia = fechaNacimiento.getDayOfMonth();

        Period edad = Period.between(LocalDate.of(anio, mes, dia), LocalDate.now());
        String mensaje;

        if (edad.getYears() < 18) {
            mensaje = "BENEFICIARIA MENOR DE EDAD";
        } else if (edad.getYears() > 35) {
            mensaje = "BENEFICIARIA MAYOR DE EDAD";
        } else {
            mensaje = "";
        }
        return mensaje;
    }

    @GetMapping("beneficiario/beneficiarioPDF/{id}")
    public void reporteBeneficiario(@PathVariable Long id, HttpServletResponse response)
            throws JRException, IOException, SQLException {

        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirMarcaAgua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirPie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        Path dirPhoto = Paths.get(rutalogo).resolve("perfilBeneficiaria1.png").toAbsolutePath();

        Path reporte = Paths.get(rutareporte + "/beneficiaria").resolve("dataBeneficiaria.jrxml").toAbsolutePath();
        File file = ResourceUtils.getFile(reporte.toString());

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();

        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirMarcaAgua.toString());
        datos.put("dirlogopie", dirPie.toString());
        datos.put("urlPhotoBeneficiaria", dirPhoto.toString());
        datos.put("tipo", "pdf");
        datos.put("idPersona", id);

        try (Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            response.setContentType("application/x-pdf");

            response.setHeader("Content-disposition", "inline; filename=beneficiaria.pdf");

            OutputStream outStream = response.getOutputStream();

            JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }

    @GetMapping("/beneficiario/obtenerBeneficiariosDisponibles/{nroDocumento}")
    public List<Persona> findBeneficiarioDisponible(@PathVariable String nroDocumento) {
        return personaService.findBeneficiarioDisponible(nroDocumento);
    }

    @PutMapping("/beneficiario/update/{id}")
    public ResponseEntity<?> updateBeneficiaria(@RequestBody Beneficiario beneficiario, @PathVariable Long id)
            throws JsonProcessingException {
        String ci = beneficiarioService.findByIdPersona(beneficiario.getIdpersona());
        String numeroDocumento = "";
        Long expedicion = 0L;
        Beneficiario beneficiarioActual = beneficiarioService.findById(id);
        Beneficiario beneficiarioUpdate = null;
        Map<String, Object> response = new HashMap<>();
        beneficiario.setNombres(beneficiario.getNombres().trim());
        if (beneficiario.getPrimerApellido() != null) {
            beneficiario.setPrimerApellido(beneficiario.getPrimerApellido().trim());
        }
        if (beneficiario.getSegundoApellido() != null) {
            beneficiario.setSegundoApellido(beneficiario.getSegundoApellido().trim());
        }
        if (beneficiario.getTercerApellido() != null) {
            beneficiario.setTercerApellido(beneficiario.getTercerApellido().trim());
        }

        if (beneficiarioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));

            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        beneficiarioActual.setTipoDocumento(beneficiario.getTipoDocumento());
        beneficiarioActual.setExtension(beneficiario.getExtension());
        beneficiarioActual.setNombres(beneficiario.getNombres());
        beneficiarioActual.setGenero(beneficiario.getGenero());
        beneficiarioActual.setFechaNacimiento(beneficiario.getFechaNacimiento());
        beneficiarioActual.setPrimerApellido(beneficiario.getPrimerApellido());
        beneficiarioActual.setSegundoApellido(beneficiario.getSegundoApellido());
        beneficiarioActual.setTercerApellido(beneficiario.getTercerApellido());
        beneficiarioActual.setTelefono(beneficiario.getTelefono());
        beneficiarioActual.setCelular(beneficiario.getCelular());
        beneficiarioActual.setPais(beneficiario.getPais());
        beneficiarioActual.setDireccion(beneficiario.getDireccion());
        beneficiarioActual.setPioc(beneficiario.getPioc());
        beneficiarioActual.setNroDocumento(beneficiario.getNroDocumento());
        beneficiarioActual.setComplemento(beneficiario.getComplemento());

        PersonaSedemDto personaSedem = new PersonaSedemDto();
        personaSedem.setACasada(beneficiario.getTercerApellido());
        personaSedem.setAMaterno(beneficiario.getSegundoApellido());
        personaSedem.setAPaterno(beneficiario.getPrimerApellido());

        if (beneficiario.getComplemento() == null || beneficiario.getComplemento() == "") {
            personaSedem.setCedula(beneficiario.getNroDocumento());
            numeroDocumento = beneficiario.getNroDocumento();
        } else {
            personaSedem.setCedula(beneficiario.getNroDocumento() + "-" + beneficiario.getComplemento());
            numeroDocumento = beneficiario.getNroDocumento() + "-" + beneficiario.getComplemento();
        }
        personaSedem.setFechaNacimiento(beneficiario.getFechaNacimiento().toString());

       
       
           if (beneficiario.getTipoDocumento().getIdTipoDocumento() == 5) {
            personaSedem.setIdcExpedido(10);
        } else { 
             if(beneficiario.getTipoDocumento().getIdTipoDocumento() == 1 || beneficiario.getTipoDocumento().getIdTipoDocumento() == 4 ){
            switch (beneficiario.getExtension()) {
                case "LP":
                    personaSedem.setIdcExpedido(2);
                    break;
                case "CH":
                    personaSedem.setIdcExpedido(1);
                    break;
                case "CB":
                    personaSedem.setIdcExpedido(3);
                    break;
                case "PT":
                    personaSedem.setIdcExpedido(5);
                    break;
                case "TJ":
                    personaSedem.setIdcExpedido(6);
                    break;
                case "SC":
                    personaSedem.setIdcExpedido(7);
                    break;
                case "BE":
                    personaSedem.setIdcExpedido(8);
                    break;
                case "PD":
                    personaSedem.setIdcExpedido(9);
                    break;
                case "OR":
                    personaSedem.setIdcExpedido(4);
                    break;
            }
        }
        }

        personaSedem.setNombre(beneficiario.getNombres());
        personaSedem.setCelular(beneficiario.getCelular());
        ResponseEntity<ResponseSedemPersonaDTO> respuestaServicioRest;

        try {
            beneficiarioUpdate = beneficiarioService.save(beneficiarioActual);

            String primerNombre = "";
            String segundoNombre = " ";
            String tercerNombre = " ";

            int cantidadEspacios = 0;
            for (int i = 0; i < beneficiario.getNombres().length(); i++) {
                if (beneficiario.getNombres().charAt(i) == ' ') {
                    cantidadEspacios++;
                }
            }

            if (cantidadEspacios == 0) {
                primerNombre = beneficiario.getNombres();
                segundoNombre = " ";
                tercerNombre = " ";
            } else {
                if (cantidadEspacios == 2) {
                    String[] parts = beneficiario.getNombres().split(" ");
                    primerNombre = parts[0];
                    segundoNombre = parts[1];
                    tercerNombre = parts[2];
                } else if (cantidadEspacios == 1) {
                    String[] parts = beneficiario.getNombres().split(" ");
                    primerNombre = parts[0];
                    segundoNombre = parts[1];
                    tercerNombre = " ";
                }
            }

            if (beneficiario.getTipoDocumento().getIdTipoDocumento() == 5) {
                expedicion = 1L;
            } else {
                if (beneficiario.getTipoDocumento().getIdTipoDocumento() == 5) {
                    expedicion = 2L;
                } else {

                    switch (beneficiario.getExtension()) {
                        case "LP":
                            expedicion = 1670488456865000000L;
                            break;
                        case "CH":
                            expedicion = 1670488456229000000L;
                            break;
                        case "CB":
                            expedicion = 1670488458262000000L;
                            break;
                        case "PT":
                            expedicion = 1670488459936000000L;
                            break;
                        case "TJ":
                            expedicion = 1670488460804000000L;
                            break;
                        case "SC":
                            expedicion = 1670488461084000000L;
                            break;
                        case "BE":
                            expedicion = 1670488462270000000L;
                            break;
                        case "PD":
                            expedicion = 1670488462734000000L;
                            break;
                        case "OR":
                            expedicion = 1670488459166000000L;
                            break;
                    }
                }
            }

            gestanteService.updateDataBeneficiaria(primerNombre, segundoNombre, tercerNombre,
                    beneficiario.getPrimerApellido(), beneficiario.getSegundoApellido(),
                    beneficiario.getTercerApellido(), beneficiario.getFechaNacimiento(), numeroDocumento, expedicion,
                    ci);

            ObjectMapper objectMapper = new ObjectMapper();
            String jsonPersona = "{ \"persona\":" + objectMapper.writeValueAsString(personaSedem) + "}";
            System.out.println("Json: " + jsonPersona);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(token);
            String request = urlSedem + ci;
            HttpEntity<?> requestEntity = new HttpEntity<>(jsonPersona, headers);
            respuestaServicioRest = restTemplatePersona.exchange(request, HttpMethod.PUT, requestEntity,
                    ResponseSedemPersonaDTO.class);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("beneficiario", respuestaServicioRest);
        if (beneficiario.getPrimerApellido() != null && beneficiario.getSegundoApellido() != null) {
            response.put("nombre", beneficiario.getNombres().concat(" ").concat(beneficiario.getPrimerApellido())
                    .concat(" ").concat(beneficiario.getSegundoApellido()));
        } else {
            if (beneficiario.getPrimerApellido() != null) {
                response.put("nombre", beneficiario.getNombres().concat(" ").concat(beneficiario.getPrimerApellido()));
            } else {
                response.put("nombre", beneficiario.getNombres().concat(" ").concat(beneficiario.getSegundoApellido()));
            }
        }
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/beneficiario/updateBja/{id}")
    public ResponseEntity<?> updateBeneficiariaBja(@RequestBody bo.gob.bja.suppv.entitiesSecondary.Persona persona,
            @PathVariable String id)
            throws JsonProcessingException {
        Map<String, Object> response = new HashMap<>();

        if (persona.getTipoDocumentoIdentidad().equals("2")) {
            persona.setTipoDocumentoIdentidad("0");
            persona.setExpedido(1L);
        } else if (persona.getTipoDocumentoIdentidad().equals("1")) {
            persona.setExpedido(2L);
        }

        try {
            List<UpdateSintesis> listBeneficiarias = sintesisService.beneficiarioActualizados(persona.getId());

            if (!listBeneficiarias.isEmpty()) {
                response.put("status", 400);
                response.put("mensaje",
                        "Los datos del titular ya fueron modificados y estan pendientes de generar el archivo.txt");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.BAD_REQUEST);
            } else {

                gestanteService.updateDataBeneficiariaBJA(persona.getPrimerNombre(), persona.getSegundoNombre(),
                        persona.getTercerNombre(),
                        persona.getPrimerApellido(), persona.getSegundoApellido(), persona.getTercerApellido(),
                        persona.getFechaNacimiento(), persona.getDocumentoIdentidad(),
                        Long.parseLong(persona.getTipoDocumentoIdentidad()),
                        persona.getExpedido(), persona.getSexo(), persona.getCelular().toString(), persona.getIdEstadoCivil());

                UpdateSintesis sintesis = new UpdateSintesis();

                sintesis.setGenerado(0);
                sintesis.setIdBeneficiaria(persona.getId());

                sintesis = sintesisService.save(sintesis);

                // Logica para actualizar en sibja
                Beneficiario beneficiario;
                Beneficiario beneficiarioNew;
                String nroDocumento = persona.getDocumentoIdentidad().replace("-", "");
                beneficiario = beneficiarioService.findPersonaBeneficiaria(nroDocumento);

                if ( beneficiario != null ) {
                    String nombres = persona.getPrimerNombre() + " " + persona.getSegundoNombre() + " " + persona.getTercerNombre();

                    beneficiario.setNombres(nombres.trim());
                    beneficiario.setPrimerApellido(persona.getPrimerApellido().trim());
                    beneficiario.setSegundoApellido(persona.getSegundoApellido().trim());
                    beneficiario.setTercerApellido(persona.getTercerApellido().trim());
                    beneficiario.setFechaNacimiento(persona.getFechaNacimiento());
                    beneficiario.setCelular(persona.getCelular());

                    if(persona.getTipoDocumentoIdentidad() == "0"){
                        TipoDocumento tipoDocumento = tipoDocumentoService.findById(1L);
                        beneficiario.setTipoDocumento(tipoDocumento);

                        switch (persona.getExpedido().toString()) {

                            case "1670488456229000000":
                                beneficiario.setExtension("CH");
                                break;

                            case "1670488456865000000":
                                beneficiario.setExtension("LP");
                                break;

                            case "1670488458262000000":
                                beneficiario.setExtension("CB");
                                break;

                            case "1670488459936000000":
                                beneficiario.setExtension("PT");
                                break;

                            case "1670488460804000000":
                                beneficiario.setExtension("TJ");
                                break;

                            case "1670488461084000000":
                                beneficiario.setExtension("SC");
                                break;

                            case "1670488462270000000":
                                beneficiario.setExtension("BE");
                                break;

                            case "1670488462734000000":
                                beneficiario.setExtension("PD");
                                break;
                            
                            case "1670488459166000000":
                                beneficiario.setExtension("OR");
                                break;
                        }
                    }

                    if(persona.getTipoDocumentoIdentidad() == "1") {
                        TipoDocumento tipoDocumento = tipoDocumentoService.findById(3L);
                        beneficiario.setTipoDocumento(tipoDocumento);
                        beneficiario.setExtension("");
                    }

                    if(persona.getTipoDocumentoIdentidad() == "2") {
                        TipoDocumento tipoDocumento = tipoDocumentoService.findById(5L);
                        beneficiario.setTipoDocumento(tipoDocumento);
                        beneficiario.setExtension("");
                    }

                    beneficiarioNew = beneficiarioService.save(beneficiario);
                }
            }

        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("status", 200);
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
