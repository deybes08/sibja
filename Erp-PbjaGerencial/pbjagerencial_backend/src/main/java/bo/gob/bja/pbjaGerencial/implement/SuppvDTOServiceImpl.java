package bo.gob.bja.pbjaGerencial.implement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.dao.ISuppvDTODao;
import bo.gob.bja.pbjaGerencial.entities.GestionSuppvDTO;
import bo.gob.bja.pbjaGerencial.services.ISuppvDTOService;

@Service
public class SuppvDTOServiceImpl implements ISuppvDTOService{

    @Autowired
    private ISuppvDTODao suppvDTODao;
    
    @Override
    @Transactional(readOnly = true)
	public List<GestionSuppvDTO> findAllYearsSuppv() {
		
    	List<Object[]> listGestionSuppv= suppvDTODao.findAllYearsSuppv();
    	
    	List<GestionSuppvDTO> gestionSuppvDTO = new ArrayList<GestionSuppvDTO>(); 
    	
    	for( Object[] gestion : listGestionSuppv ) {	

    		GestionSuppvDTO gestionSuppv = new GestionSuppvDTO();
    		gestionSuppv.setNroformulario(Long.parseLong(gestion[0].toString()));
    		gestionSuppv.setGestion(gestion[1].toString().substring(0,4));
			
    		gestionSuppvDTO.add(gestionSuppv);			
	
    	}	
    		return gestionSuppvDTO;		
	}
}
