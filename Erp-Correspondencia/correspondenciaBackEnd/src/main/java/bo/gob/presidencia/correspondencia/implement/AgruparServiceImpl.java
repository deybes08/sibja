package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.IAgruparDao;
import bo.gob.presidencia.correspondencia.entities.Agrupar;
import bo.gob.presidencia.correspondencia.services.IAgruparService;

@Service
public class AgruparServiceImpl implements IAgruparService{
    
    @Autowired
    private IAgruparDao agruparDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Agrupar> findAll(){
        return (List<Agrupar>) agruparDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Agrupar findById(Long id) {
        return agruparDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Agrupar save(Agrupar agrupar) {
        return agruparDao.save(agrupar);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        agruparDao.deleteById(id);
    }
}
