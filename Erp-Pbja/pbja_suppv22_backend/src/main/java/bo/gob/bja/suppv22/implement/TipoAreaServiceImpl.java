package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITipoAreaDao;
import bo.gob.bja.suppv22.entities.TipoArea;
import bo.gob.bja.suppv22.services.ITipoAreaService;

@Service
public class TipoAreaServiceImpl implements ITipoAreaService{
    
    @Autowired
    private ITipoAreaDao tipoAreaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoArea> findAll(){
        return (List<TipoArea>) tipoAreaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoArea findById(Long id) {
        return tipoAreaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoArea save(TipoArea tipoArea) {
        return tipoAreaDao.save(tipoArea);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoAreaDao.deleteById(id);
    }

    @Override
    public Page<TipoArea> findTipoAreaByDescripcion(String descripcion, Pageable pageable) {
        return tipoAreaDao.findTipoAreaByDescripcion(descripcion, pageable);
    }

    @Override
    public List<TipoArea> findByEstadoTrue() {
        return tipoAreaDao.findByEstadoTrue();
    }
}
