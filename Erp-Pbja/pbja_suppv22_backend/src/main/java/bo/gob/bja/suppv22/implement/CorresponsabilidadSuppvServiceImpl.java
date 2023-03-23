package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.daoSecondary.ICorresponsabilidadSuppvDao;
import bo.gob.bja.suppv22.entitiesSecondary.CorresponsabilidadSuppv;
import bo.gob.bja.suppv22.services.ICorresponsabilidadSuppvService;

@Service
public class CorresponsabilidadSuppvServiceImpl implements ICorresponsabilidadSuppvService{
    
    @Autowired
	private ICorresponsabilidadSuppvDao corresponsabilidadSuppvDao;

    @Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(Long idGestante) {
    	return corresponsabilidadSuppvDao.buscaGestanteSuppvCorresponsabilidad(idGestante);
	}
}
