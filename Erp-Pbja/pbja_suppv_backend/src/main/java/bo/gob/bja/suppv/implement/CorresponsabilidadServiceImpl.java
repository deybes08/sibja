package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.daoSecondary.ICorresponsabilidadSuppvDao;
import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import bo.gob.bja.suppv.services.ICorresponsabilidadService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CorresponsabilidadServiceImpl implements ICorresponsabilidadService {

    @Autowired
    private ICorresponsabilidadSuppvDao corresponsabilidadDao;

    @Override
    @Transactional(readOnly = true)
    public List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id) {
        return corresponsabilidadDao.buscarCorresponsabilidadesMadre(id);
    }
    
}
