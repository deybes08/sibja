package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.ICorresponsabilidadMadreDao;
import bo.gob.bja.pbja.entities.CorresponsabilidadMadre;
import bo.gob.bja.pbja.services.ICorresponsabilidadMadreService;

@Service
public class CorresponsabilidadMadreServiceImpl implements ICorresponsabilidadMadreService{

	@Autowired
	private ICorresponsabilidadMadreDao corresponsabilidadMadreDao;

    @Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadMadre> findAll() {
        return (List<CorresponsabilidadMadre>) corresponsabilidadMadreDao.findAll();
	}

    @Override
    @Transactional
	public CorresponsabilidadMadre findById(Long id) {
        return corresponsabilidadMadreDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public CorresponsabilidadMadre save(CorresponsabilidadMadre corresponsabilidadMadre) {
        return corresponsabilidadMadreDao.save(corresponsabilidadMadre);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	corresponsabilidadMadreDao.deleteById(id);		
	}
}
