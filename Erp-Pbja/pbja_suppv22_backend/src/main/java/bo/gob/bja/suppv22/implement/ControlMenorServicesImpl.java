package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IControlMenorDao;
import bo.gob.bja.suppv22.entities.ControlMenor;
import bo.gob.bja.suppv22.services.IControlMenorService;

@Service
public class ControlMenorServicesImpl implements IControlMenorService{

	@Autowired
	private IControlMenorDao controlMenorDao;

    @Override
    @Transactional(readOnly = true)
	public List<ControlMenor> findAll() {
        return (List<ControlMenor>) controlMenorDao.findAll();
	}

    @Override
    @Transactional
	public ControlMenor findById(Long id) {
        return controlMenorDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public ControlMenor save(ControlMenor controldMenor) {
        return controlMenorDao.save(controldMenor);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	controlMenorDao.deleteById(id);		
	}
}
