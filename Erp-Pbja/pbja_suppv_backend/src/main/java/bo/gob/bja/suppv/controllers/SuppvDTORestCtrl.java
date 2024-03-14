package bo.gob.bja.suppv.controllers;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.configuration.Functions;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.DetalleFormularioSuppvDTO;

import bo.gob.bja.suppv.entitiesDtos.FormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ISuppvDTOService;

@RestController
@RequestMapping("/api")
public class SuppvDTORestCtrl {
	
    @Autowired
    private ISuppvDTOService suppvDTOService;
    
    @Autowired
    private ISubsidioService subsidioService;

    @GetMapping("/suppvDTO/gestionSuppv")
    public List<GestionSuppvDTO> gestionSuppv(){
        return suppvDTOService.getAllGestionSuppv();
    }
    
    @GetMapping("/suppvDTO/beneficiariosSuppv/{page}/{gestion}/{codigo}/{busqueda}/{verificado}")
    public ResponseEntity<?> findAllBeneficiariosSuppv(@PathVariable Integer page, @PathVariable String gestion, @PathVariable String codigo, @PathVariable String busqueda, @PathVariable String verificado){

    	List<BeneficiarioSuppvDTO> beneficiariosSuppv = null;		
        Map<String, Object> response = new HashMap<>();

        try {
        	beneficiariosSuppv = suppvDTOService.getAllBeneficiarioSuppv(gestion, codigo, busqueda, verificado);
            
            if (beneficiariosSuppv==null) {
                response.put("mensaje", "El Codigo de establecimiento: ".concat(codigo).concat(" no tiene registros en la gestion".concat(gestion)));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
            }             
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("beneficiarioSuppv", Functions.convertToPage(beneficiariosSuppv, PageRequest.of(page, 10)));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);	
    }
    
    @GetMapping("/suppvDTO/beneficiariosSuppvGlobal/{page}/{gestion}/{busqueda}/{verificado}")
    public ResponseEntity<?> findAllBeneficiariosSuppv(@PathVariable Integer page, @PathVariable String gestion, @PathVariable String busqueda, @PathVariable String verificado){

    	List<BeneficiarioSuppvDTO> beneficiariosSuppv = null;		
        Map<String, Object> response = new HashMap<>();

        try {
        	beneficiariosSuppv = suppvDTOService.getAllBeneficiarioSuppvGlobal(gestion, busqueda, verificado);
            
            if (beneficiariosSuppv==null) {
                response.put("mensaje", "El Codigo de establecimiento: ".concat(" no tiene registros en la gestion".concat(gestion)));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
            }             
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("beneficiarioSuppv", Functions.convertToPage(beneficiariosSuppv, PageRequest.of(page, 10)));
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);	
    }
    
    @GetMapping("/suppvDTO/formulariosSuppv/{gestion}/{idMadre}")
    public ResponseEntity<?> findAllFormulariosSuppv(@PathVariable String gestion, @PathVariable Long idMadre){

    	List<FormularioSuppvDTO> formulariosSuppv = null;
        Map<String, Object> response = new HashMap<>();

        try {
        	formulariosSuppv = suppvDTOService.getAllFormularioSuppv(gestion, idMadre);
            
            if (formulariosSuppv==null) {
                response.put("mensaje", "El Id de la madre: ".concat(idMadre.toString()).concat(" no tiene registros en la gestion".concat(gestion)));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
            } 
            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("formulariosSuppv", formulariosSuppv);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }
    
    @GetMapping("/suppvDTO/detalleFormulariosSuppv/{gestion}/{idMadre}")
    public ResponseEntity<?> findAllDetalleFormulariosSuppv(@PathVariable String gestion, @PathVariable Long idMadre){

    	List<DetalleFormularioSuppvDTO> detalleFormulariosSuppv = null;
        Map<String, Object> response = new HashMap<>();

        try {
        	detalleFormulariosSuppv = suppvDTOService.getAllDetalleFormularioSuppv(gestion, idMadre);
            
            if (detalleFormulariosSuppv==null) {
                response.put("mensaje", "El Id de la madre: ".concat(idMadre.toString()).concat(" no tiene registros en la gestion".concat(gestion)));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
            } 
            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha obtenido los datos correctamente");
        response.put("detalleFormulariosSuppv", detalleFormulariosSuppv);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }  
    
	@PutMapping("/suppvDTO/updateFormularioSuppv/{idformulario}/{estado}")
	public ResponseEntity<?> update(@RequestBody Subsidio subsidio,@PathVariable Long idformulario, @PathVariable String estado) {	
		Map<String, Object> response = new HashMap<>();

		if (subsidio == null) {
			response.put("mensaje", "Error: los datos del subsidio no puede ser Nulos");
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}
		
		try {				
			suppvDTOService.updateFormularioSUPPV(idformulario, estado);
			subsidioService.updateNroFormularioSUPPV(subsidio.getNumeroFormularioSuppv() , subsidio.getIdSubsidio());
			
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
	
	 @GetMapping("/suppvDTO/beneficiarySuppvActivation/{page}/{starDate}/{endDate}/{code}/{search}/{verified}")
	    public ResponseEntity<?> findAllBeneficiarySuppvActivation(@PathVariable Integer page, @PathVariable String starDate, @PathVariable String endDate, @PathVariable String code, 
	    		@PathVariable String search, @PathVariable String verified){

	    	List<BeneficiarioSuppvDTO> beneficiariosSuppv = null;		
	        Map<String, Object> response = new HashMap<>();

	        try {
	        	beneficiariosSuppv = suppvDTOService.getAllBeneficiarySuppvActivation(LocalDate.parse(starDate), LocalDate.parse(endDate), code, search, verified);
	            
	            if (beneficiariosSuppv==null) {
	                response.put("mensaje", "El Codigo de establecimiento: ".concat(code.toString()).concat(" no tiene registros en el rango de fechas".concat(starDate).concat(" - ").concat(endDate)));
	                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
	            }             
	        } catch (DataAccessException e) {
	            response.put("mensaje", "Error al realizar la consulta en la base de datos");
	            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
	            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	        response.put("mensaje", "Se ha obtenido los datos correctamente");
	        response.put("beneficiarioSuppv", Functions.convertToPage(beneficiariosSuppv, PageRequest.of(page, 10)));
	        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);	
	    }
	    
	    @GetMapping("/suppvDTO/formSuppvActivation/{starDate}/{endDate}/{idMother}")
	    public ResponseEntity<?> findAllFormSuppvActivation(@PathVariable String starDate, @PathVariable String endDate, @PathVariable Long idMother){

	    	List<FormularioSuppvDTO> formulariosSuppv = null;
	        Map<String, Object> response = new HashMap<>();

	        try {
	        	formulariosSuppv = suppvDTOService.getAllFormSuppvActivation(LocalDate.parse(starDate), LocalDate.parse(endDate), idMother);
	            
	            if (formulariosSuppv==null) {
	                response.put("mensaje", "El Id de la madre: ".concat(idMother.toString()).concat(" no tiene registros en el rango de fechas".concat(starDate).concat(" - ").concat(endDate)));
	                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
	            } 
	            
	        } catch (DataAccessException e) {
	            response.put("mensaje", "Error al realizar la consulta en la base de datos");
	            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
	            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	        }

	        response.put("mensaje", "Se ha obtenido los datos correctamente");
	        response.put("formulariosSuppv", formulariosSuppv);
	        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	    }
	    
	    @GetMapping("/suppvDTO/detailFormSuppvActivation/{starDate}/{endDate}/{idMother}")
	    public ResponseEntity<?> findAllDetailFormSuppvActivation(@PathVariable String starDate, @PathVariable String endDate, @PathVariable Long idMother){

	    	List<DetalleFormularioSuppvDTO> detalleFormulariosSuppv = null;
	        Map<String, Object> response = new HashMap<>();

	        try {
	        	detalleFormulariosSuppv = suppvDTOService.getAllDetailFormSuppvActivation(LocalDate.parse(starDate), LocalDate.parse(endDate), idMother);
	            
	            if (detalleFormulariosSuppv==null) {
	                response.put("mensaje", "El Id de la madre: ".concat(idMother.toString()).concat(" no tiene registros en el rango de fechas".concat(starDate).concat(" - ").concat(endDate)));
	                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
	            } 
	            
	        } catch (DataAccessException e) {
	            response.put("mensaje", "Error al realizar la consulta en la base de datos");
	            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
	            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	        }

	        response.put("mensaje", "Se ha obtenido los datos correctamente");
	        response.put("detalleFormulariosSuppv", detalleFormulariosSuppv);
	        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	    }  	

	

	}
