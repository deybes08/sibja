package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITipoFamiliaDao;
import bo.gob.bja.suppv22.entities.TipoFamilia;
import bo.gob.bja.suppv22.services.ITipoFamiliaService;

@Service
public class TipoFamiliaServiceImpl implements ITipoFamiliaService{
    
    @Autowired
    private ITipoFamiliaDao tipoFamiliaDao;
    	
    @Override
    @Transactional(readOnly = true)
    public List<TipoFamilia> findAll(){
        return (List<TipoFamilia>) tipoFamiliaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoFamilia findById(Long id) {
        return tipoFamiliaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoFamilia save(TipoFamilia tipoFamilia) {
        return tipoFamiliaDao.save(tipoFamilia);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoFamiliaDao.deleteById(id);
    }

    @Override
    public Page<TipoFamilia> findByDescripcion(String descripcionTipoFamilia, Pageable pageable) {
        return tipoFamiliaDao.findByDescripcion(descripcionTipoFamilia, pageable);
    }
}
