package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.ICorresponsabilidadSuppvDao;
import bo.gob.bja.pbja.entitiesSecondary.CorresponsabilidadSuppv;
import bo.gob.bja.pbja.services.ICorresponsabilidadSuppvService;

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
