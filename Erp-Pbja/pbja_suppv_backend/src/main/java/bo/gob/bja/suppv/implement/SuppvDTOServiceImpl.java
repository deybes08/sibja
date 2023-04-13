package bo.gob.bja.suppv.implement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.ISuppvDTODao;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;
import bo.gob.bja.suppv.services.ISuppvDTOService;

@Service
public class SuppvDTOServiceImpl implements ISuppvDTOService{
	
    @Autowired
    private ISuppvDTODao gestionSuppvDTODao;

	@Override
    @Transactional(readOnly = true)
	public List<GestionSuppvDTO> getAllGestionSuppv() {
		
    List<Object[]> listGestionSuppv= gestionSuppvDTODao.getAllGestionSuppv();
    	
    	List<GestionSuppvDTO> gestionSuppvDTO = new ArrayList<GestionSuppvDTO>(); 
    	
    	for( Object[] gestion : listGestionSuppv ) {	
    		GestionSuppvDTO gestionActivacion = new GestionSuppvDTO();
    		gestionActivacion.setId(Long.parseLong(gestion[0].toString()));
    		gestionActivacion.setGestion(gestion[1].toString());				
    		gestionSuppvDTO.add(gestionActivacion);				
    	}	
    		return gestionSuppvDTO;	
	}

}
