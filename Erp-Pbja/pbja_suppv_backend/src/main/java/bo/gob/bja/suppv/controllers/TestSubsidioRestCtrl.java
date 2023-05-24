package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.TestSubsidio;
import bo.gob.bja.suppv.services.ITestSubsidioService;
import bo.gob.bja.suppv.utils.Utils;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestSubsidioRestCtrl {

    @Autowired
    private ITestSubsidioService testSubsidioService;

    @PostMapping("/testSubsidio")
    public synchronized ResponseEntity<?> create() {

        TestSubsidio testSubsidioNew = new TestSubsidio();
        Map<String, Object> response = new HashMap<>();

        try {
            testSubsidioNew.setNumeroFormularioSuppv(obtenerNumeroFormularioSubsidio());
            testSubsidioNew = testSubsidioService.save(testSubsidioNew);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("testSubsidio", testSubsidioNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    public String obtenerNumeroFormularioSubsidio() {
        Integer nro = 0;
        try {
            TestSubsidio testSubsidio = testSubsidioService.getNroUltimoFormulario();
            nro = Integer.valueOf(testSubsidio.getNumeroFormularioSuppv());
        } catch (Exception e) {

        }
        return Utils.generarNroFormulario(nro).toString();
    }
}
