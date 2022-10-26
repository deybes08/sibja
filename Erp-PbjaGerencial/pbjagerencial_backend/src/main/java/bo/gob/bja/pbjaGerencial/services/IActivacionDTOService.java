package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Activacion;

public interface IActivacionDTOService {

	public List<Activacion> listTipoActivacion(String  tipo, String  gestion);
}
