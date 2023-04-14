package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ICorresponsabilidadGestanteDao;
import bo.gob.bja.suppv22.entities.CorresponsabilidadGestante;
import bo.gob.bja.suppv22.services.ICorresponsabilidadGestanteService;

@Service
public class CorresponsabilidadGestanteServiceImpl implements ICorresponsabilidadGestanteService{
    

    @Autowired
    private ICorresponsabilidadGestanteDao corresponsabilidadGestanteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CorresponsabilidadGestante> findAll(){
        return (List<CorresponsabilidadGestante>) corresponsabilidadGestanteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CorresponsabilidadGestante findById(Long id) {
        return corresponsabilidadGestanteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CorresponsabilidadGestante save(CorresponsabilidadGestante corresponsabilidadGestante) {
        return corresponsabilidadGestanteDao.save(corresponsabilidadGestante);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        corresponsabilidadGestanteDao.deleteById(id);
    }
}
