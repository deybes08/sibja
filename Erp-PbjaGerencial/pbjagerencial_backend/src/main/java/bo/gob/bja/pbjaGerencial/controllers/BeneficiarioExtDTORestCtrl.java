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
        String mensaje  = " ";
           	
        try {
        	if(beneficiarioExtDTOService.findBeneficiarioExtDTO(carnet, LocalDate.parse(fechanacimiento)).size() == 1) {
        		mensaje = "Se ha encontro a la Beneficiaria";
            	beneficiarioExt = beneficiarioExtDTOService.findBeneficiarioExtDTO(carnet, LocalDate.parse(fechanacimiento));
            	
            	if(beneficiarioExtDTOService.findAllKardexBeneficiarioExtDTO(beneficiarioExt.get(0).getId()).size() > 0) {
            		corresponsabilidadesBenenficiarioExtDTO = beneficiarioExtDTOService.findAllKardexBeneficiarioExtDTO(beneficiarioExt.get(0).getId());	
            	}else {
            		mensaje = "La beneficiara Existe pero no cuenta con Beneficios por cobrar";
            	}
            	      
        	}else if (beneficiarioExtDTOService.findBeneficiarioExtDTO(carnet, LocalDate.parse(fechanacimiento)).size() == 0) {
        		mensaje = "El Carnet : "+ carnet + " ingresado no esta registrado en el PBJA";
        	}else {
        		mensaje = "La Beneficiaria tiene una Observacion, Apersonarse a la Oficina del Bono Juana Azurduy mas cercana !! par subsanar la observacion ";
        	}
 	
        	
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }        
        response.put("mensaje", mensaje);
        response.put("BeneficiarioExt", beneficiarioExt);
        response.put("Corresponsabilidades", corresponsabilidadesBenenficiarioExtDTO);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }


    @GetMapping("/beneficiarioExt/findBeneficiarioCi/{carnet}")
    public ResponseEntity<?> findAllCorresponsabilidadBeneficiarioCi(@PathVariable String carnet){

        List<BeneficiarioExtDTO> beneficiarioExt = null;
        List<CorresponsabilidadesBeneficiarioExtDTO> corresponsabilidadesBenenficiarioExtDTO = null;

        Map<String, Object> response = new HashMap<>();
        String mensaje  = " ";

        try {
            if(beneficiarioExtDTOService.findBeneficiarioExtCiDTO(carnet).size() == 1) {
                mensaje = "Se ha encontro a la Beneficiaria";
                beneficiarioExt = beneficiarioExtDTOService.findBeneficiarioExtCiDTO(carnet);

                if(!beneficiarioExtDTOService.findAllKardexBeneficiarioExtDTO(beneficiarioExt.get(0).getId()).isEmpty()) {
                    corresponsabilidadesBenenficiarioExtDTO = beneficiarioExtDTOService.findAllKardexBeneficiarioExtDTO(beneficiarioExt.get(0).getId());
                }else {
                    mensaje = "La beneficiara Existe pero no cuenta con Beneficios por cobrar";
                }

            }else if (beneficiarioExtDTOService.findBeneficiarioExtCiDTO(carnet).isEmpty()) {
                mensaje = "El Carnet : "+ carnet + " ingresado no esta registrado en el PBJA";
            }else {
                mensaje = "La Beneficiaria tiene una Observacion, Apersonarse a la Oficina del Bono Juana Azurduy mas cercana !! par subsanar la observacion ";
            }


        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la busqueda en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", mensaje);
        response.put("BeneficiarioExt", beneficiarioExt);
        response.put("Corresponsabilidades", corresponsabilidadesBenenficiarioExtDTO);

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
}


