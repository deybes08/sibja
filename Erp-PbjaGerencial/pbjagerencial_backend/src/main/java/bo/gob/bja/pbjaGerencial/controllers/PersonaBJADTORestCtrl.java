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

import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBJADTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.PersonaBJADTO;
import bo.gob.bja.pbjaGerencial.services.IPersonaBJADTOService;

@RestController
@RequestMapping("/api")
public class PersonaBJADTORestCtrl {
	
    @Autowired
    private IPersonaBJADTOService personaBJADTOService;
    
    @GetMapping("/personaBJA/findAllBeneficiario/{carnet}/{fechanacimiento}")
    public ResponseEntity<?> findAllCorresponsabilidadBeneficiario(@PathVariable String carnet,@PathVariable String fechanacimiento){
        
    	List<PersonaBJADTO> personaBJADTO = null;
    	List<CorresponsabilidadesBJADTO> corresponsabilidadesBJADTO = null;
    	
        Map<String, Object> response = new HashMap<>();
           	
        try {
        	personaBJADTO = personaBJADTOService.findAllPersonasBjaDTO(carnet, LocalDate.parse(fechanacimiento));
        	corresponsabilidadesBJADTO = personaBJADTOService.findAllKardexBeneficiarioDTO(personaBJADTO.get(0).getId());
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }        
        response.put("mensaje", "Se ha encontro a la Beneficiaria");
        response.put("PersonaBJA", personaBJADTO);
        response.put("Controles", corresponsabilidadesBJADTO);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}


