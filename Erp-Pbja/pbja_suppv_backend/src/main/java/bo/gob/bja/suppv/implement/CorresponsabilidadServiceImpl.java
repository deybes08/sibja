package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.ICorresponsabilidadDao;
import bo.gob.bja.suppv.entities.Corresponsabilidad;
import bo.gob.bja.suppv.services.ICorresponsabilidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CorresponsabilidadServiceImpl implements ICorresponsabilidadService {

    @Autowired
    private ICorresponsabilidadDao corresponsabilidadDao;

    @Override
    @Transactional
    public Corresponsabilidad save(Corresponsabilidad corresponsabilidad) {
        return corresponsabilidadDao.save(corresponsabilidad);
    }
}
