package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITipoPuntoDistribucionDao;
import bo.gob.bja.suppv22.entities.TipoPuntoDistribucion;
import bo.gob.bja.suppv22.services.ITipoPuntoDistribucionService;

@Service
public class TipoPuntoDistribucionServiceImpl implements ITipoPuntoDistribucionService{
    
    @Autowired
    private ITipoPuntoDistribucionDao tipoPuntoDistribucionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoPuntoDistribucion> findAll(){
        return (List<TipoPuntoDistribucion>) tipoPuntoDistribucionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoPuntoDistribucion findById(Long id) {
        return tipoPuntoDistribucionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoPuntoDistribucion save(TipoPuntoDistribucion tipoPuntoDistribucion) {
        return tipoPuntoDistribucionDao.save(tipoPuntoDistribucion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoPuntoDistribucionDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoPuntoDistribucion> findTipoPuntosDistribucion(String descripcion,Pageable pageable) {
        return tipoPuntoDistribucionDao.findTipoPuntosDistribucion(descripcion,pageable);
    }
}
