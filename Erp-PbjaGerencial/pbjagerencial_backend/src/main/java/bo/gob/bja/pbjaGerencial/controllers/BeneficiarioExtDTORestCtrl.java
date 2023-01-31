package bo.gob.bja.pbjaGerencial.controllers;

import java.time.LocalDate;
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

import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBeneficiarioExtDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.BeneficiarioExtDTO;
import bo.gob.bja.pbjaGerencial.services.IBeneficiarioExtDTOService;

@RestController
@RequestMapping("/api")
public class BeneficiarioExtDTORestCtrl {
	
    @Autowired
    private IBeneficiarioExtDTOService beneficiarioExtDTOService;
    
    @GetMapping("/beneficiarioExt/findBeneficiario/{carnet}/{fechanacimiento}")
    public ResponseEntity<?> findAllCorresponsabilidadBeneficiario(@PathVariable String carnet,@PathVariable String fechanacimiento){
        
    	List<BeneficiarioExtDTO> beneficiarioExt = null;
    	List<CorresponsabilidadesBeneficiarioExtDTO> corresponsabilidadesBenenficiarioExtDTO = null;
    	
        Map<String, Object> response = new HashMap<>();
           	
        try {
        	beneficiarioExt = beneficiarioExtDTOService.findBeneficiarioExtDTO(carnet, LocalDate.parse(fechanacimiento));
        	corresponsabilidadesBenenficiarioExtDTO = beneficiarioExtDTOService.findAllKardexBeneficiarioExtDTO(beneficiarioExt.get(0).getId());	       	
        	
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }        
        response.put("mensaje", "Se ha encontro a la Beneficiaria");
        response.put("BeneficiarioExt", beneficiarioExt);
        response.put("Corresponsabilidades", corresponsabilidadesBenenficiarioExtDTO);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}


