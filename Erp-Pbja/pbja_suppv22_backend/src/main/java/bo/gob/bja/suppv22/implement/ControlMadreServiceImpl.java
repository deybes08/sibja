package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IControlMadreDao;
import bo.gob.bja.suppv22.entities.ControlMadre;
import bo.gob.bja.suppv22.services.IControlMadreService;

@Service
public class ControlMadreServiceImpl implements IControlMadreService{

	@Autowired
	private IControlMadreDao controlMadreDao;

    @Override
    @Transactional(readOnly = true)
	public List<ControlMadre> findAll() {
        return (List<ControlMadre>) controlMadreDao.findAll();
	}

    @Override
    @Transactional
	public ControlMadre findById(Long id) {
        return controlMadreDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public ControlMadre save(ControlMadre corresponsabilidadMadre) {
        return controlMadreDao.save(corresponsabilidadMadre);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	controlMadreDao.deleteById(id);		
	}
}
