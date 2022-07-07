package bo.gob.bja.pbja.controllers;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbja.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.pbja.services.IGestanteSuppvService;

@RestController
@RequestMapping("/api")
public class GestanteSuppvRestCtrl {
    
    @Autowired
    private IGestanteSuppvService gestanteSuppvService;

    @GetMapping("/gestanteSuppv/buscar/{documento}/{nacimiento}")
    public List<GestanteSuppv> buscaGestanteSuppv(@PathVariable String documento,@PathVariable String nacimiento) {
        Date fechaNacimiento = Date.valueOf(nacimiento);
        return gestanteSuppvService.buscaGestanteSuppv(documento, fechaNacimiento);
    }

    @GetMapping("/gestanteSuppv/buscarDos/{documentoDos}/{nacimientoDos}")
    public List<GestanteSuppv> buscaGestanteSuppvDos(@PathVariable String documentoDos,@PathVariable String nacimientoDos) {
        Date fechaNacimiento = Date.valueOf(nacimientoDos);
        return gestanteSuppvService.buscaGestanteSuppvDos(documentoDos, fechaNacimiento);
    }
}
