package bo.gob.bja.pbja.implement;

import bo.gob.bja.pbja.dao.IReclamoBancariaDao;
import bo.gob.bja.pbja.entities.ReclamoBancaria;
import bo.gob.bja.pbja.services.IReclamoBancariaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReclamoBancariaServiceImpl implements IReclamoBancariaService{
    
    @Autowired
    private IReclamoBancariaDao reclamobancariaDao;
    
    @Override
    @Transactional(readOnly = true)
    public Page<ReclamoBancaria> findAll(Pageable page) {
        return (Page<ReclamoBancaria>) reclamobancariaDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public ReclamoBancaria findById(Long id) {
         return reclamobancariaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ReclamoBancaria save(ReclamoBancaria reclamobancaria) {
        return reclamobancariaDao.save(reclamobancaria);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        reclamobancariaDao.deleteById(id);
    }
    
}
