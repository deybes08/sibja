package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.ICorresponsabilidadGestanteDao;
import bo.gob.bja.suppv.entities.CorresponsabilidadGestante;
import bo.gob.bja.suppv.services.ICorresponsabilidadGestanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CorresponsabilidadGestanteServiceImpl implements ICorresponsabilidadGestanteService {

    @Autowired
    private ICorresponsabilidadGestanteDao corresponsabilidadGestanteDao;

    @Override
    @Transactional
    public CorresponsabilidadGestante save(CorresponsabilidadGestante corresponsabilidadGestante) {
        return corresponsabilidadGestanteDao.save(corresponsabilidadGestante);
    }

}
