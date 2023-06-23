package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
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
    
    @GetMapping("/suppvDTO/beneficiariosSuppv/{page}/{gestion}/{codigo}")
    public Page<BeneficiarioSuppvDTO> findAllCorresponsabilidadBeneficiario(@PathVariable Integer page, @PathVariable String gestion, @PathVariable String codigo){

    	List<BeneficiarioSuppvDTO> beneficiarioSuppv = suppvDTOService.getAllBeneficiarioSuppv(gestion, codigo);
		
		return Functions.convertToPage(beneficiarioSuppv, PageRequest.of(page, 10));
    }
            
    @GetMapping("/suppvDTO/beneficiariosSuppvVerificados")
    public Object beneficiariosSuppvVerificados(){
    	
        Object response =  "[\n"
        		+ "    {\"nroFormulario\":55241,\"embarazo\":5, \"fum\": \"2019-09-10\", \"departamento\": \"La Paz\", \"municipio\": \"Alto Beni\", \"tipoArea\": \"Urbana\",\n"
        		+ "    \"detalleFormulario\":\n"
        		+ "    [{\"paquete\":\"Paq1\",\"fechaControl\":\"2020-01-17\", \"establecimiento\":\"San Joaquin\", \"medico\":\"Jose Quispe\", \"tipoCalculo\":\"Mensual\"},\n"
        		+ "    {\"paquete\":\"Paq2\",\"fechaControl\":\"2020-02-18\", \"establecimiento\":\"San Joaquin\", \"medico\":\"Alejandro Sanz\", \"tipoCalculo\":\"Mensual\"},\n"
        		+ "    {\"paquete\":\"Paq3\",\"fechaControl\":\"2020-03-19\", \"establecimiento\":\"San Ramon\", \"medico\":\"Hernan Melendres\", \"tipoCalculo\":\"Semanal\"},\n"
        		+ "    {\"paquete\":\"Paq4\",\"fechaControl\":\"2020-04-10\", \"establecimiento\":\"San Ramon\", \"medico\":\"Hernan Melendres\", \"tipoCalculo\":\"Semanal\"}\n"
        		+ "    ]\n"
        		+ "    }\n"
        		+ "  ]";   
        return response;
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
    
    
        
}
