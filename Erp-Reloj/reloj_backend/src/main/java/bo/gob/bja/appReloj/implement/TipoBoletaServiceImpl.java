package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.ITipoBoletaDao;
import bo.gob.bja.appReloj.entitiesSecondary.TipoBoleta;
import bo.gob.bja.appReloj.services.ITipoBoletaService;

@Service
public class TipoBoletaServiceImpl implements ITipoBoletaService{
    
    @Autowired
    private ITipoBoletaDao tipoBoletaDao;

    @Override
    @Transactional(readOnly = true)
    public List<TipoBoleta> findAll() {
        return (List<TipoBoleta>) tipoBoletaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoBoleta findById(Long id) {
        return tipoBoletaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoBoleta save(TipoBoleta tipoBoleta) {
        return tipoBoletaDao.save(tipoBoleta);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoBoletaDao.deleteById(id);
    }

    @Override
    public List<TipoBoleta> findByEstadoTrue() {
        return tipoBoletaDao.findByEstadoTrue();
    }
}
