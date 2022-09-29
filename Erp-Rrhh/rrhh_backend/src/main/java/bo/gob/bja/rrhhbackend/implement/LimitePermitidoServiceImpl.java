package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ILimitePermitidoDao;
import bo.gob.bja.rrhhbackend.entities.LimitePermitido;
import bo.gob.bja.rrhhbackend.services.ILimitePermitidoService;

@Service
public class LimitePermitidoServiceImpl implements ILimitePermitidoService{
    
    @Autowired
    private ILimitePermitidoDao limitePermitidoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<LimitePermitido> findAll(){
        return (List<LimitePermitido>) limitePermitidoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public LimitePermitido findById(Long id) {
        return limitePermitidoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public LimitePermitido save(LimitePermitido limitePermitido) {
        return limitePermitidoDao.save(limitePermitido);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        limitePermitidoDao.deleteById(id);
    }

    @Override
    @Transactional
    public void deleteLogico(Long id) {
        limitePermitidoDao.eliminacionLogica(id);
    }
}
