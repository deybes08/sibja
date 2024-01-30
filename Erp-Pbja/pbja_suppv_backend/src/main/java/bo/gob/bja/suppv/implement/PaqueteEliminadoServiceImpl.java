package bo.gob.bja.suppv.implement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.suppv.dao.IPaqueteEliminadoDao;
import bo.gob.bja.suppv.entities.PaqueteEliminado;
import bo.gob.bja.suppv.services.IPaqueteEliminadoService;

@Service
public class PaqueteEliminadoServiceImpl implements IPaqueteEliminadoService{
	
    @Autowired
    private IPaqueteEliminadoDao  paqueteEliminadoDao;
    
	@Override
	public List<PaqueteEliminado> getAllPaqueteEliminado(String nroDocumento, LocalDate fechaNacimiento) {
		return paqueteEliminadoDao.getAllPaqueteEliminado(nroDocumento, fechaNacimiento);
	}

	@Override
	public PaqueteEliminado save(PaqueteEliminado paqueteEliminado) {
        return paqueteEliminadoDao.save(paqueteEliminado);
	}

}
