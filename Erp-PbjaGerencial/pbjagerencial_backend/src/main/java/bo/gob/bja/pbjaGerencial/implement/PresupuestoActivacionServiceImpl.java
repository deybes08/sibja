package bo.gob.bja.pbjaGerencial.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IPresupuestoActivacionDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.PresupuestoActivacion;
import bo.gob.bja.pbjaGerencial.services.IPresupuestoActivacionService;

@Service
public class PresupuestoActivacionServiceImpl implements IPresupuestoActivacionService{

	@Autowired
	private IPresupuestoActivacionDao presupuestoActivacionDao;
	
    @Override
    @Transactional(readOnly = true)
	public PresupuestoActivacion findbyPresupuestoDepartamento(String depto) {
		return presupuestoActivacionDao.findbyPresupuestoDepartamento(depto);
	}

	@Override
    @Transactional(readOnly = true)
	public PresupuestoActivacion findbyPresupuestoDepartamentoGestion(String depto, String gestion) {
		return presupuestoActivacionDao.findbyPresupuestoDepartamentoGestion(depto, gestion);
	}

}
