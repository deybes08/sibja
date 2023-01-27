package bo.gob.bja.pbjaGerencial.services;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.PresupuestoActivacion;

public interface IPresupuestoActivacionService {
	
	public PresupuestoActivacion findbyPresupuestoDepartamento(String depto);
	
	public PresupuestoActivacion findbyPresupuestoDepartamentoGestion(String depto, String gestion);
}
