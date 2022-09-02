package bo.gob.bja.bancarizacion.controllers;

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

import bo.gob.bja.bancarizacion.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;
import bo.gob.bja.bancarizacion.services.ISeguimientoBeneficiarioService;

@RestController
@RequestMapping("/api")
public class SeguimientoBeneficiarioRestCtrl {

    @Autowired
    private ISeguimientoBeneficiarioService seguimientoBeneficiarioService;
    
    @GetMapping("/seguimientoBeneficiario/findAllCorresponsabilidadBeneficiario/{idbeneficiario}")
    public ResponseEntity<?> findAllCorresponsabilidadBeneficiario(@PathVariable Long idbeneficiario){
        
    	List<CorresponsabilidadesBeneficiarioDTO> corresponsabilidades = new ArrayList<>();
        Map<String, Object> response = new HashMap<>();

        try {
        	for(CorresponsabilidadesBeneficiarioDTO corresponsabilidad : seguimientoBeneficiarioService.findAllCorresponsabilidadBeneficiario(idbeneficiario)) {
        		
        		CorresponsabilidadesBeneficiarioDTO corres = new CorresponsabilidadesBeneficiarioDTO();
        		
        		corres.setId(corresponsabilidad.getId());
        		corres.setFechaInscripcion(corresponsabilidad.getFechaInscripcion());
        	    corres.setCodigoBeneficiario(corresponsabilidad.getCodigoBeneficiario());
        	    corres.setFechaUltimaMenstruacion(corresponsabilidad.getFechaUltimaMenstruacion());
        	    corres.setFechaUltimoParto(corresponsabilidad.getFechaUltimoParto());
        	    corres.setNumeroEmbarazo(corresponsabilidad.getNumeroEmbarazo());
        	    corres.setTipo(corresponsabilidad.getTipo());      	    
        		
        	    corres.setControlesActivados(seguimientoBeneficiarioService.findAllControlesActivadosAbono(corresponsabilidad.getId()));
        	    corres.setControlesPagados(seguimientoBeneficiarioService.findAllControlesPagadosAbono(corresponsabilidad.getId()));
        	    corres.setControlesObservados(seguimientoBeneficiarioService.findAllControlesObservadosAbono(corresponsabilidad.getId()));
        		
        		corresponsabilidades.add(corres);
        	}
        	
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (corresponsabilidades == null) {
            response.put("mensaje", "El Parametro: ".concat(idbeneficiario.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 
        
        response.put("mensaje", "Se ha encontro al Beneficiario");
        response.put("Corresponsabilidad", corresponsabilidades);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
