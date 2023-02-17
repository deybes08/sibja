package bo.gob.bja.pbjaGerencial.implement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IActivacionDTODao;
import bo.gob.bja.pbjaGerencial.entitiesDtos.GestionActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.MesActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.ObsActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Activacion;
import bo.gob.bja.pbjaGerencial.services.IActivacionDTOService;
@Service
public class ActivacionDTOServiceImpl implements IActivacionDTOService{
	
	@Autowired
    private IActivacionDTODao activacionDTODao;
	
    @Override
    @Transactional(readOnly = true)
	public List<Activacion> listTipoActivacion(String tipo, String  gestion) {
		return (List<Activacion>) activacionDTODao.listTipoActivacion(tipo, gestion);
	}

    @Override
    @Transactional(readOnly = true)
	public List<MesActivacionDTO> listMesActivacionGestion(String gestion) {
    	
    	List<Object[]> listMesActivacionGestion= activacionDTODao.listMesActivacionGestion(gestion);
    	
    	List<MesActivacionDTO> mesActivacionDTO = new ArrayList<MesActivacionDTO>(); 
    	
    	for( Object[] mes : listMesActivacionGestion ) {	

    		MesActivacionDTO mesActivacion = new MesActivacionDTO();
			mesActivacion.setId(Integer.parseInt(mes[0].toString()));
			mesActivacion.setMes(mes[1].toString());
			
			mesActivacionDTO.add(mesActivacion);			
	
    	}	
    		return mesActivacionDTO;		
	}

	@Override
    @Transactional(readOnly = true)
	public List<GestionActivacionDTO> listGestionActivacion() {
		
    	List<Object[]> listGestionActivacion= activacionDTODao.listGestionActivacion();
    	
    	List<GestionActivacionDTO> gestionActivacionDTO = new ArrayList<GestionActivacionDTO>(); 
    	
    	for( Object[] gestion : listGestionActivacion ) {	

    		GestionActivacionDTO gestionActivacion = new GestionActivacionDTO();
    		gestionActivacion.setIdActivacion(Integer.parseInt(gestion[0].toString()));
    		gestionActivacion.setGestion(gestion[1].toString());
			
    		gestionActivacionDTO.add(gestionActivacion);			
	
    	}	
    		return gestionActivacionDTO;		
	}

	@Override
    @Transactional(readOnly = true)
	public List<ObsActivacionDTO> listObservacionActivacion(Integer idactivacion) {
		
    	List<Object[]> listObservacionActivacion= activacionDTODao.listObservacionActivacion(idactivacion);
    	
    	List<ObsActivacionDTO> obsActivacionDTO = new ArrayList<ObsActivacionDTO>(); 
    	
    	for( Object[] obs : listObservacionActivacion ) {	

    		ObsActivacionDTO obsActivacion = new ObsActivacionDTO();
    		obsActivacion.setObservacion(obs[0].toString());
    		obsActivacion.setDescripcion(obs[1].toString());
    		obsActivacion.setTipo(obs[2].toString());
			
    		obsActivacionDTO.add(obsActivacion);			
	
    	}	
    		return obsActivacionDTO;		
	}
	
}
