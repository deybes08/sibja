package bo.gob.bja.pbja.controllers;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.criteria.CriteriaBuilder.Case;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.configuration.RestException;
import bo.gob.bja.pbja.entitiesSecondary.PersonaBJA;
import bo.gob.bja.pbja.parametros.BuscarBeneficiario;
import bo.gob.bja.pbja.services.IPersonaBJAService;

@RestController
@RequestMapping("/api")
public class PersonaBJARestCtrl {
    
    @Autowired
    private IPersonaBJAService personaBJAService;

<<<<<<< HEAD
    @PostMapping("/personaBja/buscar")
    public List<PersonaBJA> buscaPersonaBja(@RequestBody BuscarBeneficiario parametro){

        if( parametro.getComplemento() != null) {
            parametro.setNroDocumento((parametro.getNroDocumento() + "-" + parametro.getComplemento())); 
        }
        return personaBJAService.buscaPersonaBja(parametro.getNroDocumento(), Date.valueOf(parametro.getFechaNacimiento()));
=======
    @GetMapping("/personaBja/buscar/{documento}/{nacimiento}")
    public ResponseEntity<?> buscaPersonaBja(@PathVariable String documento, @PathVariable String nacimiento){

        List<PersonaBJA> ltPersona = new ArrayList<PersonaBJA>();
        Map<String, Object> response = new HashMap<>();

        try {
            ltPersona = personaBJAService.buscaPersonaBja(documento, Date.valueOf(nacimiento));
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (ltPersona.size() > 2) {
            response.put("mensaje", "Existe más de un registro del Documento "
            .concat(documento).concat(" en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        if(ltPersona.size() == 2){
            Integer x = 0;
            Integer y = 0;
            for (PersonaBJA personaBJA : ltPersona) {
                switch (personaBJA.getTipo()) {
                    case "GESTANTE":
                        y++;
                        break;
                    case "TITULAR":
                        x++;
                        break;
                }
            }
            if(x == 2){
                response.put("mensaje", "Existe más de un registro del Documento ".concat(documento)
                .concat(": como TITULAR en la Base de Datos"));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
            }
            if(y == 2){
                response.put("mensaje", "Existe más de un registro del Documento ".concat(documento)
                .concat(" como GESTANTE en la Base de Datos"));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
            }
        }
        
        return new ResponseEntity<List<PersonaBJA>>(ltPersona, HttpStatus.OK);
>>>>>>> richard.mayta
    }

    @GetMapping("/personaBja/consultar/{documento}/{nacimiento}")
    public ResponseEntity<Map<String, Object>> consultarPersonaBja(@PathVariable String documento, @PathVariable String nacimiento){
        
        if(verificaConvertDate(nacimiento)){
            List<PersonaBJA> aux = personaBJAService.buscaPersonaBja(documento, Date.valueOf(nacimiento));

            Map<String, Object> mapa=new HashMap<>();
            mapa.put("codigo", 200);
            mapa.put("mensaje", "correcto");
            mapa.put("resultado", aux);
            return new ResponseEntity<Map<String, Object>>(mapa,HttpStatus.OK);
        }
        else{
            throw new RestException(500, "error"
            , "El formato de la fecha es incorrecta (YYYY-MM-DD)");
        }
	}

    public static boolean verificaConvertDate(String date) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        boolean respuesta = true;
        try{
            //convierte la cadena en el formato mensionado
            java.util.Date dateAux = formatter.parse(date);

            //convierte el tipo Date a LocalDate
            ZoneId defaultZoneId = ZoneId.systemDefault();
            Instant instant = dateAux.toInstant();
            LocalDate localDate = instant.atZone(defaultZoneId).toLocalDate();
            //verificamos si el año es correcto
            if(localDate.getYear() < 1900){
                respuesta = false;
            }
        }
        catch(Exception ex){
        }
        return respuesta;
    }
}
