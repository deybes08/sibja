package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IDetalleHoraDao;
import bo.gob.presidencia.rrhhbackend.entities.DetalleHora;
import bo.gob.presidencia.rrhhbackend.services.IDetalleHoraService;

@Service
public class DetalleHoraServiceImpl implements IDetalleHoraService{
    
    @Autowired
    private IDetalleHoraDao detalleHoraDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DetalleHora> findAll(){
        return (List<DetalleHora>) detalleHoraDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleHora findById(Long id) {
        return detalleHoraDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleHora save(DetalleHora detalleHora) {
        return detalleHoraDao.save(detalleHora);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleHoraDao.deleteById(id);
    }
}
