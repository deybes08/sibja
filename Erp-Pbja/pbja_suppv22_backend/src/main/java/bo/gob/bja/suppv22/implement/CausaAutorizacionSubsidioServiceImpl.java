package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ICausaAutorizacionSubsidioDao;
import bo.gob.bja.suppv22.entities.CausaAutorizacionSubsidio;
import bo.gob.bja.suppv22.services.ICausaAutorizacionSubsidioService;

@Service
public class CausaAutorizacionSubsidioServiceImpl implements ICausaAutorizacionSubsidioService{
    
    @Autowired
    private ICausaAutorizacionSubsidioDao causaAutorizacionSubsidioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CausaAutorizacionSubsidio> findAll(){
        return (List<CausaAutorizacionSubsidio>) causaAutorizacionSubsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CausaAutorizacionSubsidio findById(Long id) {
        return causaAutorizacionSubsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CausaAutorizacionSubsidio save(CausaAutorizacionSubsidio causaAutorizacionSubsidio) {
        return causaAutorizacionSubsidioDao.save(causaAutorizacionSubsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        causaAutorizacionSubsidioDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CausaAutorizacionSubsidio> findAllCausaAutorizacionSubsidiosWithPagination(String descripcion,Pageable pageable) {
        return causaAutorizacionSubsidioDao.findAllCausaAutorizacionSubsidiosWithPagination(descripcion,pageable);
    }

}
