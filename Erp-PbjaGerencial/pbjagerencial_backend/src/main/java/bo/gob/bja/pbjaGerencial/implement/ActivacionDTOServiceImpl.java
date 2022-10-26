package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IActivacionDTODao;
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
}
