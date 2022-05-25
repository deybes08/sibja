package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IDetallePaqueteDao;
import bo.gob.bja.pbja.entities.DetallePaquete;
import bo.gob.bja.pbja.services.IDetallePaqueteService;

@Service
public class DetallePaqueteServiceImpl implements IDetallePaqueteService{
    
    @Autowired
    private IDetallePaqueteDao detallePaqueteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DetallePaquete> findAll(){
        return (List<DetallePaquete>) detallePaqueteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetallePaquete findById(Long id) {
        return detallePaqueteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetallePaquete save(DetallePaquete detallePaquete) {
        return detallePaqueteDao.save(detallePaquete);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detallePaqueteDao.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<DetallePaquete> listaProductoPaquete(String idPaquete) {
        return detallePaqueteDao.listaProductoPaquete(idPaquete);
    }
}
