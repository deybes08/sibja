package bo.gob.bja.suppv.controllers;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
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

import bo.gob.bja.suppv.entities.Beneficiario;
import bo.gob.bja.suppv.services.IBeneficiarioService;
import java.time.LocalDate;
import java.time.Period;

@RestController
@RequestMapping("/api")
public class BeneficiarioRestCtrl {

    @Autowired
    private IBeneficiarioService beneficiarioService;

    // revisar la busqueda a beneficiaros en la base de datos postgres

    @Value("${ruta.archivos}")
    private String rutaarchivos;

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
        //agregar edad y mensaje de edad
        response.put("beneficiario", beneficiario);
        response.put("edadPersona", edadCadena(beneficiario.getFechaNacimiento()));
        response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.getFechaNacimiento()));  
        //
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/beneficiario")
    public ResponseEntity<?> create(@RequestBody Beneficiario beneficiario) {

        Beneficiario beneficiarioNew = null;
        List<Beneficiario> beneficiarioActual = null;

        Map<String, Object> response = new HashMap<>();

        try {
            beneficiarioActual = beneficiarioService.findByDocumentoAndFechaNacimiento(
                    beneficiario.getNroDocumento().concat(beneficiario.getComplemento()),
                    Date.valueOf(beneficiario.getFechaNacimiento()));

            if (beneficiarioActual.isEmpty()) {
                beneficiario.setCorreoElectronico("");
                beneficiarioNew = beneficiarioService.save(beneficiario);

                response.put("status", 201);
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("beneficiario", beneficiarioNew);
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
            } else {
                response.put("status", 200);
                response.put("mensaje", "No se registro, ya existe un beneficiario con Nro. documento: "
                        .concat(beneficiario.getNroDocumento()).concat("en la base de datos"));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
            }

        } catch (DataAccessException e) {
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
    
    public String edadCadena (LocalDate fechaNacimiento){
        
        Integer anio = fechaNacimiento.getYear();
        Integer mes = fechaNacimiento.getMonthValue();
        Integer dia = fechaNacimiento.getDayOfMonth();
        
        Period edad = Period.between(LocalDate.of(anio, mes, dia), LocalDate.now());        
        String mesCadena;        
        if(edad.getMonths()==1){
            mesCadena = edad.getMonths() +" mes";
        }else{
            mesCadena = edad.getMonths() +" meses";
        }                
        return edad.getYears() +" años y "+mesCadena;
        
    }
    
    public String menosEdadMensaje (LocalDate fechaNacimiento){
        
        Integer anio = fechaNacimiento.getYear();
        Integer mes = fechaNacimiento.getMonthValue();
        Integer dia = fechaNacimiento.getDayOfMonth();
        
        Period edad = Period.between(LocalDate.of(anio, mes, dia), LocalDate.now());
        String mensaje;

        if(edad.getYears()<18){
            mensaje = "BENEFICIARIA MENOR DE EDAD";
        }
        else if(edad.getYears() > 19){
            mensaje = "BENEFICIARIA MAYOR DE EDAD";
        }
        else{
            mensaje = "";
        }
        return mensaje;
    }
}
