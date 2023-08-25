package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IDetalleActivacionDao;
import bo.gob.bja.suppv.entities.DetalleActivacion;
import bo.gob.bja.suppv.services.IDetalleActivacionService;

@Service
public class DetalleActivacionServiceImpl implements IDetalleActivacionService{
    
    @Autowired
    private IDetalleActivacionDao detalleActivacionDao;

    @Override
    @Transactional(readOnly = true)
    public List<DetalleActivacion> findAll() {
        return (List<DetalleActivacion>) detalleActivacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleActivacion findById(Long id) {
        return detalleActivacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleActivacion save(DetalleActivacion detalleActivacion) {
        return detalleActivacionDao.save(detalleActivacion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleActivacionDao.deleteById(id);
    }
}
