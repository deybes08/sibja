package bo.gob.bja.pbjaGerencial.controllers;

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

import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBeneficiarioDTO;
import bo.gob.bja.pbjaGerencial.services.IKardexBeneficiarioService;

@RestController
@RequestMapping("/api")
public class KardexBeneficiarioRestCtrl {

    @Autowired
    private IKardexBeneficiarioService kardexBeneficiarioService;
    
    @GetMapping("/kardexBeneficiario/findAllCorresponsabilidadBeneficiario/{idbeneficiario}")
    public ResponseEntity<?> findAllCorresponsabilidadBeneficiario(@PathVariable Long idbeneficiario){
        
    	List<CorresponsabilidadesBeneficiarioDTO> corresponsabilidades = null;
        Map<String, Object> response = new HashMap<>();
           	
        try {
        	corresponsabilidades = kardexBeneficiarioService.findAllKardexBeneficiario(idbeneficiario); 
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }        
        response.put("mensaje", "Se ha encontro al Beneficiario");
        response.put("Corresponsabilidad", corresponsabilidades);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}
