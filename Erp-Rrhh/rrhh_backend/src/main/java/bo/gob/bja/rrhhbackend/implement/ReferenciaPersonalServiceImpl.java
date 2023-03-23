package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IReferenciaPersonalDao;
import bo.gob.bja.rrhhbackend.entities.ReferenciaPersonal;
import bo.gob.bja.rrhhbackend.services.IReferenciaPersonalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReferenciaPersonalServiceImpl implements IReferenciaPersonalService {

    @Autowired
    private IReferenciaPersonalDao referenciaPersonalDao;

    @Override
    @Transactional(readOnly = true)
    public List<ReferenciaPersonal> findAll() {
        return (List<ReferenciaPersonal>) referenciaPersonalDao.findAll();
    }

    @Override
    public ReferenciaPersonal findById(Long id) {
        return referenciaPersonalDao.findById(id).orElse(null);
    }

    @Override
    public ReferenciaPersonal save(ReferenciaPersonal referenciaPersonal) {
        return referenciaPersonalDao.save(referenciaPersonal);
    }

    @Override
    public void delete(Long id) {
        referenciaPersonalDao.deleteById(id);
    }

    @Override
    public List<ReferenciaPersonal> findByIdExperienciaLaboral(Long id) {
        return referenciaPersonalDao.findByIdExperienciaLaboral(id);
    }

}
