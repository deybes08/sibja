package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.entities.EntidadBancaria;
import bo.gob.bja.buzon.services.IEntidadBancariaService;
import bo.gob.bja.buzon.dao.IEntidadBancariaDao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntidadBancariaServiceImpl implements IEntidadBancariaService{
    
    @Autowired
    private IEntidadBancariaDao entidadbancariaDao;
    
    @Override
    @Transactional(readOnly = true)
    public Page<EntidadBancaria> findAll(Pageable page) {
        return (Page<EntidadBancaria>) entidadbancariaDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public EntidadBancaria findById(Long id) {
         return entidadbancariaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public EntidadBancaria save(EntidadBancaria entidadbancaria) {
         return entidadbancariaDao.save(entidadbancaria);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        entidadbancariaDao.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<EntidadBancaria> findAllByOrderByDescripcionEntidadBancariaAsc() {
         return entidadbancariaDao.findAllByOrderByDescripcionEntidadBancariaAsc();
    }
    
}
