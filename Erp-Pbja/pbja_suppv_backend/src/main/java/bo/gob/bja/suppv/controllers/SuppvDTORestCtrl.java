package bo.gob.bja.suppv.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;
import bo.gob.bja.suppv.services.ISuppvDTOService;

@RestController
@RequestMapping("/api")
public class SuppvDTORestCtrl {
	
    @Autowired
    private ISuppvDTOService suppvDTOService;

    @GetMapping("/suppvDTO/gestionSuppv")
    public List<GestionSuppvDTO> gestionSuppv(){
        return suppvDTOService.getAllGestionSuppv();
    }
    
    @GetMapping("/suppvDTO/beneficiariosSuppv/{page}/{gestion}/{codigo}")
    public Page<BeneficiarioSuppvDTO> findAllCorresponsabilidadBeneficiario(@PathVariable Integer page, @PathVariable String gestion, @PathVariable String codigo){

    	List<BeneficiarioSuppvDTO> beneficiarioSuppv = suppvDTOService.getAllBeneficiarioSuppv(gestion, codigo);
		
		return convertToPage(beneficiarioSuppv, PageRequest.of(page, 10));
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
    
    public static<T> Page<T> convertToPage(List<T> objectList, Pageable pageable){
        int start = (int) pageable.getOffset();
        int end = Math.min(start+pageable.getPageSize(),objectList.size());
        List<T> subList = start>=end?new ArrayList<>():objectList.subList(start,end);
        return new PageImpl<>(subList,pageable,objectList.size());
    }
    
}
