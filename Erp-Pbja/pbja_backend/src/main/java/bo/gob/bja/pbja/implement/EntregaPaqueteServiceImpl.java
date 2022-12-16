package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IEntregaPaqueteDao;
import bo.gob.bja.pbja.entities.EntregaPaquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;
import bo.gob.bja.pbja.services.IEntregaPaqueteService;

@Service
public class EntregaPaqueteServiceImpl implements IEntregaPaqueteService{
    
    @Autowired
    private IEntregaPaqueteDao entregaPaqueteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<EntregaPaquete> findAll(){
        return (List<EntregaPaquete>) entregaPaqueteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public EntregaPaquete findById(Long id) {
        return entregaPaqueteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public EntregaPaquete save(EntregaPaquete entregaPaquete) {
        return entregaPaqueteDao.save(entregaPaquete);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        entregaPaqueteDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public EntregaPaquete findByPaqueteHabilitado(Long idPaqueteHabilitado) {
        return entregaPaqueteDao.findByPaqueteHabilitado(idPaqueteHabilitado);
    }
}
