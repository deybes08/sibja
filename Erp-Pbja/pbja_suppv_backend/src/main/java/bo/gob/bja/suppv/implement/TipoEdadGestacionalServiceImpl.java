package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.ITipoEdadGestacionalDao;
import bo.gob.bja.suppv.entities.TipoEdadGestacional;
import bo.gob.bja.suppv.services.ITipoEdadGesetacionalService;

@Service
public class TipoEdadGestacionalServiceImpl implements ITipoEdadGesetacionalService{
    
    @Autowired
    private ITipoEdadGestacionalDao tipoEdadGestacionalDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoEdadGestacional> findAll(){
        return (List<TipoEdadGestacional>) tipoEdadGestacionalDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoEdadGestacional findById(Long id) {
        return tipoEdadGestacionalDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoEdadGestacional save(TipoEdadGestacional tipoEdadGestacional) {
        return tipoEdadGestacionalDao.save(tipoEdadGestacional);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoEdadGestacionalDao.deleteById(id);
    }

    @Override
    public List<TipoEdadGestacional> findByEstadoRegistroTrue() {
        return tipoEdadGestacionalDao.findByEstadoRegistroTrue();
    }

    @Override
    public TipoEdadGestacional findByEstado(String estado) {
        return tipoEdadGestacionalDao.findByEstado(estado);
    }

    @Override
    public List<TipoEdadGestacional> findTipoEdadGestacionalAsignados(Long idTipoEdadGestacional) {
        return tipoEdadGestacionalDao.findTipoEdadGestacionalAsignados(idTipoEdadGestacional);
    }

	@Override
	public List<TipoEdadGestacional> findTipoEdadGestacionalInactivos() {
		return tipoEdadGestacionalDao.findTipoEdadGestacionalInactivos();
	}
}
