package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IMotivoEdicionPaqueteDao;
import bo.gob.bja.suppv.entities.MotivoEdicionPaquete;
import bo.gob.bja.suppv.services.IMotivoEdicionPaqueteService;

@Service
public class MotivoEdicionPaqueteServiceImpl implements IMotivoEdicionPaqueteService{
    
    @Autowired
    private IMotivoEdicionPaqueteDao motivoEdicionPaqueteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<MotivoEdicionPaquete> findAll(){
        return (List<MotivoEdicionPaquete>) motivoEdicionPaqueteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public MotivoEdicionPaquete findById(Long id) {
        return motivoEdicionPaqueteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public MotivoEdicionPaquete save(MotivoEdicionPaquete motivoEdicionPaquete) {
        return motivoEdicionPaqueteDao.save(motivoEdicionPaquete);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        motivoEdicionPaqueteDao.deleteById(id);
    }
}
