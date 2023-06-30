package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.daoSecondary.ICorresponsabilidadSuppvDao;
import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bo.gob.bja.suppv.services.ICorresponsabilidadSuppvService;

@Service
public class CorresponsabilidadSuppvServiceImpl implements ICorresponsabilidadSuppvService {

    @Autowired
    private ICorresponsabilidadSuppvDao corresponsabilidadDao;

    @Override
    @Transactional(readOnly = true)
    public List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id) {
        return corresponsabilidadDao.buscarCorresponsabilidadesMadre(id);
    }

	@Override
    @Transactional(readOnly = true)
	public CorresponsabilidadesSuppv buscarCorresponsabilidadMadre(Long id, LocalDate fum, Integer numEmbarzo) {
        return corresponsabilidadDao.buscarCorresponsabilidadMadre(id, fum, numEmbarzo);
	}
    
}
