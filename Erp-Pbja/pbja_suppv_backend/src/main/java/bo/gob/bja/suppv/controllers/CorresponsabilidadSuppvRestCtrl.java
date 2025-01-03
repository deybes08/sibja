package bo.gob.bja.suppv.controllers;

import java.time.LocalDate;
import java.util.ArrayList;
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

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import bo.gob.bja.suppv.services.ICorresponsabilidadSuppvService;
import bo.gob.bja.suppv.services.ISubsidioService;

@RestController
@RequestMapping("/api")
public class CorresponsabilidadSuppvRestCtrl {

    @Autowired
    private ICorresponsabilidadSuppvService corresponsabilidadService;

    @Autowired
    private ISubsidioService subsidioService;

    @GetMapping("/corresponsabilidadSuppv/buscarCorresponsabilidadesMadre/{id}")
    public ResponseEntity<?> buscarCorresponsabilidadesMadre(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        List<CorresponsabilidadesSuppv> corresponsabilidades = corresponsabilidadService
                .buscarCorresponsabilidadesMadre(id);
        
        System.out.println("Cantidad" + corresponsabilidades.size());
        List<CorresponsabilidadesSuppv> corresponsabilidadesExistente = new ArrayList<>();
        Integer contador;

        for (int i = 0; i < corresponsabilidades.size(); i++) {
            if (!(subsidioService.findSubsidiosByCorresponsabilidad(corresponsabilidades.get(i).getId())).isEmpty()) {
                System.out.println("IdCorresponsabilidad: " + corresponsabilidades.get(i).getId());
                corresponsabilidadesExistente.add(corresponsabilidades.get(i));
                System.out.println("Resultados: " + corresponsabilidadesExistente);
            }
        }

        System.out.println("Resultados corresponsabilidad : " + corresponsabilidadesExistente);
        System.out.println("Corresponsabilidades antes: " + corresponsabilidades);
        corresponsabilidades.removeAll(corresponsabilidadesExistente);
        System.out.println("Corresponsabilidades despues: " + corresponsabilidades);
        System.out.println("Cantidad Resultado: " + corresponsabilidades.size());
        if (corresponsabilidades.size() >= 0) {
            contador = 0;
        } else {
            contador = 1;
        }
        if (contador == 0) {
            response.put("corresponsabilidades", corresponsabilidades);
            response.put("codigo", 1);
            response.put("mensaje", "Existen resultados");
        } else {
            response.put("codigo", 0);
            response.put("mensaje", "No existen resultados");
        }

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/corresponsabilidadSuppv/buscarCorresponsabilidadMadre/{id}/{fum}/{numEmbarzo}")
    public ResponseEntity<?> buscarCorresponsabilidadMadre(@PathVariable Long id, @PathVariable String fum,
            @PathVariable Integer numEmbarzo) {

        CorresponsabilidadesSuppv corresponsabilidad = null;
        Map<String, Object> response = new HashMap<>();

        try {
            corresponsabilidad = corresponsabilidadService.buscarCorresponsabilidadMadre(id, LocalDate.parse(fum),
                    numEmbarzo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (corresponsabilidad == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("corresponsabilidad", corresponsabilidad);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

}
