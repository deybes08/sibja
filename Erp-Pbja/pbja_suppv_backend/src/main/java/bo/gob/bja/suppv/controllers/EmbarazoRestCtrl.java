package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Embarazo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.services.IEmbarazoService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
public class EmbarazoRestCtrl {

    @Autowired
    private IEmbarazoService embarazoService;

    @GetMapping("/embarazo/corresponsabilidades/{id}")
    public List<Embarazo> show(@PathVariable Long id) {
        return embarazoService.findEmbarazoByIdPersona(id);
    }
    
    @PostMapping("/embarazo")
    public ResponseEntity<?> create(@RequestBody Embarazo embarazo) {
        
        System.out.println("embarazo"+ embarazo);
        
        Embarazo embarazoNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            embarazoNew = embarazoService.save(embarazo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("causa", embarazoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

}
