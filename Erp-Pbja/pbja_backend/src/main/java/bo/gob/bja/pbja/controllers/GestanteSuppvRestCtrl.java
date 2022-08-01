package bo.gob.bja.pbja.controllers;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.CorresponsabilidadSuppv;
import bo.gob.bja.pbja.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.pbja.services.ICorresponsabilidadSuppvService;
import bo.gob.bja.pbja.services.IGestanteSuppvService;

@RestController
@RequestMapping("/api")
public class GestanteSuppvRestCtrl {
    
    @Autowired
    private IGestanteSuppvService gestanteSuppvService;

    @Autowired
    private ICorresponsabilidadSuppvService corresponsabilidadSuppvService;

    @GetMapping("/gestanteSuppv/buscar/{documento}/{nacimiento}")
    public List<GestanteSuppv> buscaGestanteSuppv(@PathVariable String documento,@PathVariable String nacimiento) {
        Date fechaNacimiento = Date.valueOf(nacimiento);
        return gestanteSuppvService.buscaGestanteSuppv(documento, fechaNacimiento);
    }

    @GetMapping("/gestanteSuppv/buscarDos/{documentoDos}/{nacimientoDos}")
    public ResponseEntity<?> buscaGestanteSuppvDos(@PathVariable String documentoDos,@PathVariable String nacimientoDos) {
        Date fechaNacimiento = Date.valueOf(nacimientoDos);

        List<GestanteSuppv> gestantes;
        Map<String, Object> response = new HashMap<>();

        try {
            gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBja(documentoDos, fechaNacimiento);
            if(gestantes.size() == 0){
                gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBjaPic(documentoDos, fechaNacimiento);
                if(gestantes.size() == 0){
                    gestantes = gestanteSuppvService.buscaDatosPersonaTitularGestantePic(documentoDos, fechaNacimiento);
                    if(gestantes.size() == 0){
                        gestantes = gestanteSuppvService.buscaDatosPersonaElegible(documentoDos, fechaNacimiento);
                    }
                }
            }
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("gestanteSuppv", gestantes);

        if (gestantes.size() > 2) {
            response.put("mensaje", "Existe más de un registro del Documento "
            .concat(documentoDos).concat(" en la Base de Datos"));
            response.put("repetido", "si");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        }

        if(gestantes.size() == 2){
            Integer contadorTitular = 0;
            Integer contadorGestante = 0;
            GestanteSuppv gestanteBJA_aux = null;
            for (GestanteSuppv gestanteBJA : gestantes) {
                switch (gestanteBJA.getTipo()) {
                    case "GESTANTE ELEGIBLE":
                        contadorGestante++;
                        gestanteBJA_aux = gestanteBJA;
                        break;
                    case "TITULAR ELEGIBLE":
                        contadorTitular++;
                        break;
                }
            }

            if(contadorGestante == 2){
                response.put("mensaje", "Existe más de un registro del Documento ".concat(documentoDos)
                .concat(" como GESTANTE en la Base de Datos"));
                response.put("repetido", "si");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            }            
            if(contadorTitular == 2){
                response.put("mensaje", "Existe más de un registro del Documento ".concat(documentoDos)
                .concat(": como TITULAR en la Base de Datos"));
                response.put("repetido", "si");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            }

            if((gestantes.size() == 2) && (contadorTitular == 1 || contadorGestante == 1)) {
                gestantes.remove(2);
                gestantes.add(gestanteBJA_aux);
                response.put("repetido", "no");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            }
        }
        
        response.put("repetido", "no");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/gestanteSuppv/buscarCorresponsabilidad/{idGestante}")
    public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(@PathVariable Long idGestante) {
        return corresponsabilidadSuppvService.buscaGestanteSuppvCorresponsabilidad(idGestante);
    }
}
