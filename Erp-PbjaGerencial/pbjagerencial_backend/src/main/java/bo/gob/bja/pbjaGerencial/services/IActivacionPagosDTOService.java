package bo.gob.bja.pbjaGerencial.services;

import java.util.Date;
import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTOMes;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosMontosDTO;

public interface IActivacionPagosDTOService {
	
	public List<ActivacionPagosDTO> listPagosSintesis(Date fechaInicio, Date fechaFin, String depto);
    
	public List<ActivacionPagosDTO> listActivacionSintesis(Date fechaInicio, Date fechaFin);
	
	public List<ActivacionPagosDTOMes> listActivacionMesSintesis(Date fechaInicio, Date fechaFin, String depto);
	
	public List<ActivacionPagosMontosDTO> listActivacionPagosMontos(Date fechaInicio, Date fechaFin, String depto);
	
}
