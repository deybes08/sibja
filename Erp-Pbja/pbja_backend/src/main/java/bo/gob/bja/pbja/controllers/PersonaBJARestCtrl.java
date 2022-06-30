package bo.gob.bja.pbja.controllers;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.configuration.RestException;
import bo.gob.bja.pbja.entitiesSecondary.PersonaBJA;
import bo.gob.bja.pbja.services.IPersonaBJAService;

@RestController
@RequestMapping("/api")
public class PersonaBJARestCtrl {
    
    @Autowired
    private IPersonaBJAService personaBJAService;

    @GetMapping("/personaBja/buscarP/{documento}/{nacimiento}")
    public ResponseEntity<Map<String, Object>> buscaPersonaBja_tres(@PathVariable String documento, @PathVariable String nacimiento){
        
        if(verificaCovertDate(nacimiento)){
            List<PersonaBJA> aux = personaBJAService.buscaPersonaBja(documento, nacimiento);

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
    public static boolean verificaCovertDate(String date) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        boolean resp = false;
        try{
            if(formatter.parse(date).getDate() < 1900){
                resp = true;
            }
        }
        catch(Exception ex){
        }
        return resp;
    }
    public static Date covertDate(String date) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        Date fech = null;
        try{
            if(formatter.parse(date).getDate() < 1900){
                fech = formatter.parse(date);
            }
        }
        catch(Exception ex){
        }

        return fech;
    }

    // @GetMapping("/personaBja/buscarPer/{documento}/{nacimiento}")
    // public ResponseEntity<?> buscaPersonaBja_dos(@PathVariable String documento, @PathVariable String nacimiento){
        
    //     List<PersonaBJA> lista = null;
    //     Date pVerificaNacimiento = null;
    //     Map<String, Object> response = new HashMap<>();

    //     try {
    //         pVerificaNacimiento = covertDate(nacimiento);

    //         DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    //         String pCorectoNacimiento = df.format(pVerificaNacimiento);

    //         lista = personaBJAService.buscaPersonaBja(documento, pCorectoNacimiento);
    //     } catch (Exception e) {
    //         response.put("mensaje", "Error al realizar la consulta en la base de datos");
    //         response.put("error", e.getMessage().concat(": ").concat("fecha erronea"));
    //         return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    //     }
    //     if (lista.size() == 0) {
    //         response.put("mensaje", "El ID: no existe en la Base de Datos");
    //         return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
    //     } 

    //     return new ResponseEntity<List<PersonaBJA>>(lista, HttpStatus.OK);
    // }

    // @GetMapping("/personaBja/buscar/{documento}/{nacimiento}")
    // public List<PersonaBJA> buscaPersonaBja(@PathVariable String documento, @PathVariable String nacimiento){
    //     Date pVerificaNacimiento = null;
    //     try{
    //         pVerificaNacimiento = covertDate(nacimiento);
    //     }
    //     catch(Exception ex){
    //         return null;
    //     }

    //     DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    //     String pCorectoNacimiento = df.format(pVerificaNacimiento);

    //     return personaBJAService.buscaPersonaBja(documento, pCorectoNacimiento);
    // }

    
}
