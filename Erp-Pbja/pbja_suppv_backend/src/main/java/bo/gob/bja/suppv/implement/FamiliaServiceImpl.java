package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IFamiliaDao;
import bo.gob.bja.suppv.entities.Familia;
import bo.gob.bja.suppv.services.IFamiliaService;

@Service
public class FamiliaServiceImpl implements IFamiliaService{
    
    @Autowired
    private IFamiliaDao familiaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Familia> findAll(){
        return (List<Familia>) familiaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Familia findById(Long id) {
        return familiaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Familia save(Familia familia) {
        return familiaDao.save(familia);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        familiaDao.deleteById(id);
    }
}
