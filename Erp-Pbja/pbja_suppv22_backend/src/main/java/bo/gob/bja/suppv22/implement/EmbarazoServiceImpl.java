package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IEmbarazoDao;
import bo.gob.bja.suppv22.entities.Embarazo;
import bo.gob.bja.suppv22.services.IEmbarazoService;

@Service
public class EmbarazoServiceImpl implements IEmbarazoService{
    
    @Autowired
    private IEmbarazoDao embarazoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Embarazo> findAll(){
        return (List<Embarazo>) embarazoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Embarazo findById(Long id) {
        return embarazoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Embarazo save(Embarazo embarazo) {
        return embarazoDao.save(embarazo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        embarazoDao.deleteById(id);
    }
}
