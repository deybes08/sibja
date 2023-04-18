package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITipoPaqueteDao;
import bo.gob.bja.suppv22.entities.TipoPaquete;
import bo.gob.bja.suppv22.services.ITipoPaqueteService;

@Service
public class TipoPaqueteServiceImpl implements ITipoPaqueteService{
    
    @Autowired
    private ITipoPaqueteDao tipoPaqueteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoPaquete> findAll(){
        return (List<TipoPaquete>) tipoPaqueteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoPaquete findById(Long id) {
        return tipoPaqueteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoPaquete save(TipoPaquete tipoPaquete) {
        return tipoPaqueteDao.save(tipoPaquete);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoPaqueteDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoPaquete> findTipoPaquetes(String descripcion,Pageable pageable) {
        return tipoPaqueteDao.findTipoPaquetes(descripcion,pageable);
    }
}
