package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import bo.gob.bja.suppv.services.ICorresponsabilidadSuppvService;
import bo.gob.bja.suppv.services.ISubsidioService;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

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
        
        List<Subsidio> subsidio = subsidioService.subsidiosAsignados(id);
        List<CorresponsabilidadesSuppv> corresponsabilidades = corresponsabilidadService.buscarCorresponsabilidadesMadre(id);
        Integer contador = 0;
        for (int i = 0; i < subsidio.size(); i++) {
            for (int j = 0; j < corresponsabilidades.size(); j++) {                
                if(Objects.equals(subsidio.get(i).getIdCorresponsabilidadMigrado(), corresponsabilidades.get(j).getId())){
                    contador++;
                }
            }
        }
        if(contador==0){
            response.put("corresponsabilidades", corresponsabilidades);
            response.put("codigo", 1);
            response.put("mensaje", "Existen resultados");
        }else{
            response.put("codigo", 0);
            response.put("mensaje", "No existen resultados");
        }
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
