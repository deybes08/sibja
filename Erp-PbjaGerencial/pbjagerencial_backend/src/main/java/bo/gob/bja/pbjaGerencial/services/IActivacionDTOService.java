package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesDtos.GestionActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.MesActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.ObsActivacionDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Activacion;

public interface IActivacionDTOService {

	public List<Activacion> listTipoActivacion(String  tipo, String  gestion);
	
	public List<MesActivacionDTO> listMesActivacionGestion(String  gestion);
	
	public List<GestionActivacionDTO> listGestionActivacion();
	
    public List<ObsActivacionDTO> listObservacionActivacion(Integer  idactivacion); 
}
