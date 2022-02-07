package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ICasDao;
import bo.gob.bja.rrhhbackend.entities.Cas;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.services.ICasService;

@Service
public class CasServiceImpl implements ICasService {
    
    @Autowired
    private ICasDao casDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Cas> findAll(){
        return (List<Cas>) casDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cas findById(Long id) {
        return casDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Cas save(Cas cas) {
        return casDao.save(cas);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        casDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Cas> findByCasAndFilePersonal(String codigo, Long idFilePersonal, Pageable pageable) {
        return casDao.findByCasAndFilePersonal(codigo, idFilePersonal, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Cas findByFilePersonalAndEstadoTrue(FilePersonal filePersonal){
        return casDao.findByFilePersonalAndEstadoTrue(filePersonal);
    }
}
