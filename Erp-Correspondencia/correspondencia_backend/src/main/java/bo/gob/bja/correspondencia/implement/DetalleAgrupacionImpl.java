package bo.gob.bja.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.correspondencia.dao.IDetalleAgrupacionDao;
import bo.gob.bja.correspondencia.entities.DetalleAgrupacion;
import bo.gob.bja.correspondencia.services.IDetalleAgrupacionService;

@Service
public class DetalleAgrupacionImpl implements IDetalleAgrupacionService{
    
    @Autowired
    private IDetalleAgrupacionDao detalleAgrupacionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DetalleAgrupacion> findAll(){
        return (List<DetalleAgrupacion>) detalleAgrupacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleAgrupacion findById(Long id) {
        return detalleAgrupacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleAgrupacion save(DetalleAgrupacion detalleAgrupacion) {
        return detalleAgrupacionDao.save(detalleAgrupacion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleAgrupacionDao.deleteById(id);
    }
}
