package bo.gob.bja.bancarizacion.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.dao.IMotivoDesbancarizacionDao;
import bo.gob.bja.bancarizacion.entities.MotivoDesbancarizacion;
import bo.gob.bja.bancarizacion.services.IMotivoDesbancarizacionService;

@Service
public class MotivoDesbancarizacionServiceImpl implements IMotivoDesbancarizacionService{
    
    @Autowired
	private IMotivoDesbancarizacionDao motivoDesbancarizacionDao;

    @Override
    @Transactional(readOnly = true)
	public List<MotivoDesbancarizacion> findAll() {
        return (List<MotivoDesbancarizacion>) motivoDesbancarizacionDao.findAll();
	}

    @Override
    @Transactional
	public MotivoDesbancarizacion findById(Long id) {
        return motivoDesbancarizacionDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public MotivoDesbancarizacion save(MotivoDesbancarizacion motivoDesbancarizacion) {
        return motivoDesbancarizacionDao.save(motivoDesbancarizacion);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	motivoDesbancarizacionDao.deleteById(id);		
	}

    @Override
    public List<MotivoDesbancarizacion> findMotivo(String motivo) {
        return motivoDesbancarizacionDao.findMotivo(motivo);
    }

    @Override
    public List<MotivoDesbancarizacion> findByEstadoTrue() {
        return motivoDesbancarizacionDao.findByEstadoTrue();
    }
}
