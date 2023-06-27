package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IEdadGestacionalDao;
import bo.gob.bja.suppv.entities.EdadGestacional;
import bo.gob.bja.suppv.services.IEdadGestacionalService;

@Service
public class EdadGestacionalServiceImpl implements IEdadGestacionalService{
    
    @Autowired
    private IEdadGestacionalDao edadGestacionalDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<EdadGestacional> findAll(){
        return (List<EdadGestacional>) edadGestacionalDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public EdadGestacional findById(Long id) {
        return edadGestacionalDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public EdadGestacional save(EdadGestacional edadGestacional) {
        return edadGestacionalDao.save(edadGestacional);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        edadGestacionalDao.deleteById(id);
    }

    @Override
    public Page<EdadGestacional> findByMesGestacion(String mesGestacion, Long idTipoEdadGestacional, Pageable pageable) {
        return edadGestacionalDao.findByMesGestacion(mesGestacion, idTipoEdadGestacional, pageable);
    }

    @Override
    public List<EdadGestacional> findEdadGestacionalMayorCuartoMes() {
        return edadGestacionalDao.findEdadGestacionalMayorCuartoMes();
    }

	@Override
	public List<EdadGestacional> findEdadGestacionalMayorCuartoMesxTipo(String tipo) {
		return edadGestacionalDao.findEdadGestacionalMayorCuartoMesxTipo(tipo);
	}
}
