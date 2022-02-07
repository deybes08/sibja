package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IComisionEstudioDao;
import bo.gob.presidencia.rrhhbackend.entities.ComisionEstudio;
import bo.gob.presidencia.rrhhbackend.services.IComisionEstudioService;

@Service
public class ComisionEstudioServiceImpl implements IComisionEstudioService{
    
    @Autowired
    private IComisionEstudioDao comisionEstudioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<ComisionEstudio> findAll(){
        return (List<ComisionEstudio>) comisionEstudioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ComisionEstudio findById(Long id) {
        return comisionEstudioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ComisionEstudio save(ComisionEstudio comisionEstudio) {
        return comisionEstudioDao.save(comisionEstudio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        comisionEstudioDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ComisionEstudio> findByFilePersonalIdFilePersonal(Long idFilePersonal, Pageable pageable) {
        return comisionEstudioDao.findByFilePersonalIdFilePersonal(idFilePersonal, pageable);
    }
}
