package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.ICausaDao;
import bo.gob.bja.suppv.entities.Causa;
import bo.gob.bja.suppv.services.ICausaService;

@Service
public class CausaServiceImpl implements ICausaService{
    
    @Autowired
    private ICausaDao causaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Causa> findAll(){
        return (List<Causa>) causaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Causa findById(Long id) {
        return causaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Causa save(Causa causa) {
        return causaDao.save(causa);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        causaDao.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Causa> findAllCausasWithPagination(String descripcion,Pageable pageable) {
        return causaDao.findAllCausasWithPagination(descripcion,pageable);
    }

    @Override
    public List<Causa> findByEstadoTrueAndTipo(String tipo) {
        return causaDao.findByEstadoTrueAndTipo(tipo);
    }
}
