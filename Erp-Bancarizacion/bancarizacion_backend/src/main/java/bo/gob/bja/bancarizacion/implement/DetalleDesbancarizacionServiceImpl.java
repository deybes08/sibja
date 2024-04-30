package bo.gob.bja.bancarizacion.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.dao.IDetalleDesbancarizacionDao;
import bo.gob.bja.bancarizacion.entities.DetalleDesbancarizacion;
import bo.gob.bja.bancarizacion.services.IDetalleDesbancarizacionService;

@Service
public class DetalleDesbancarizacionServiceImpl implements IDetalleDesbancarizacionService{
    
    @Autowired
	private IDetalleDesbancarizacionDao detalleDesbancarizacionDao;

    @Override
    @Transactional(readOnly = true)
	public List<DetalleDesbancarizacion> findAll() {
        return (List<DetalleDesbancarizacion>) detalleDesbancarizacionDao.findAll();
	}

    @Override
    @Transactional
	public DetalleDesbancarizacion findById(Long id) {
        return detalleDesbancarizacionDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public DetalleDesbancarizacion save(DetalleDesbancarizacion detalleDesbancarizacion) {
        return detalleDesbancarizacionDao.save(detalleDesbancarizacion);
	}

    @Override
    @Transactional
	public void delete(Long id) {
        detalleDesbancarizacionDao.deleteById(id);		
	}

}
