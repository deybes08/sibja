package bo.gob.pbja.subsidio.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.pbja.subsidio.dao.ICausaDao;
import bo.gob.pbja.subsidio.entities.Causa;
import bo.gob.pbja.subsidio.services.ICausaService;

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
}
