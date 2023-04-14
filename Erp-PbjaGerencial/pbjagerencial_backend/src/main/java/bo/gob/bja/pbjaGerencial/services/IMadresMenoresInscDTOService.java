package bo.gob.bja.pbjaGerencial.services;

import java.util.Date;
import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.MadresMenoresInscDTO;

public interface IMadresMenoresInscDTOService {

	public List<MadresMenoresInscDTO> listMadresMenoresInscritos(Date fechaInicio, Date fechaFin, String depto);

}
