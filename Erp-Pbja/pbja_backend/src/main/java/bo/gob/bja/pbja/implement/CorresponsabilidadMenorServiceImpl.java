package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.ICorresponsabilidadMenorDao;
import bo.gob.bja.pbja.entities.CorresponsabilidadMenor;
import bo.gob.bja.pbja.services.ICorresponsabilidadMenorService;

@Service
public class CorresponsabilidadMenorServiceImpl  implements ICorresponsabilidadMenorService{

	@Autowired
	private ICorresponsabilidadMenorDao corresponsabilidadMenorDao;

    @Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadMenor> findAll() {
        return (List<CorresponsabilidadMenor>) corresponsabilidadMenorDao.findAll();
	}

    @Override
    @Transactional
	public CorresponsabilidadMenor findById(Long id) {
        return corresponsabilidadMenorDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public CorresponsabilidadMenor save(CorresponsabilidadMenor corresponsabilidadMadre) {
        return corresponsabilidadMenorDao.save(corresponsabilidadMadre);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	corresponsabilidadMenorDao.deleteById(id);		
	}
}
