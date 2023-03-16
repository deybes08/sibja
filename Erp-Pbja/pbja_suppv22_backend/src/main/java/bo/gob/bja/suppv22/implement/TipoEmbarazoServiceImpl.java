package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITipoEmbarazoDao;
import bo.gob.bja.suppv22.entities.TipoEmbarazo;
import bo.gob.bja.suppv22.services.ITipoEmbarazoService;

@Service
public class TipoEmbarazoServiceImpl implements ITipoEmbarazoService{
    
    @Autowired
    private ITipoEmbarazoDao tipoEmbarazoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoEmbarazo> findAll(){
        return (List<TipoEmbarazo>) tipoEmbarazoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoEmbarazo findById(Long id) {
        return tipoEmbarazoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoEmbarazo save(TipoEmbarazo tipoEmbarazo) {
        return tipoEmbarazoDao.save(tipoEmbarazo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoEmbarazoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoEmbarazo> findTipoEmbarazoByDescripcion(String descripcion,Pageable pageable) {
        return tipoEmbarazoDao.findTipoEmbarazoByDescripcion(descripcion,pageable);
    }
}
