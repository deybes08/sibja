package bo.gob.bja.suppv.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.suppv.dao.IPaqueteMigradoDao;
import bo.gob.bja.suppv.entities.PaqueteMigrado;
import bo.gob.bja.suppv.services.IPaqueteMigradoService;

@Service
public class PaqueteMigradoServiceImpl implements IPaqueteMigradoService{

    @Autowired
    private IPaqueteMigradoDao paqueteMigradoDao;

	@Override
	public PaqueteMigrado findByid(Long id) {
        return paqueteMigradoDao.findById(id).orElse(null);
	}

	@Override
	public PaqueteMigrado save(PaqueteMigrado paqueteMigrado) {
        return paqueteMigradoDao.save(paqueteMigrado);
	}

	@Override
	public PaqueteMigrado findByControlSubsidioIdControlSubsidio(Long id) {
		
		return paqueteMigradoDao.findByControlSubsidioIdControlSubsidio(id); 
	}
    
    
	
}
