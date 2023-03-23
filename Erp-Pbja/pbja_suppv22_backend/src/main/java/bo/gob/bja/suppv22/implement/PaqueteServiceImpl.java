package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IPaqueteDao;
import bo.gob.bja.suppv22.entities.Paquete;
import bo.gob.bja.suppv22.services.IPaqueteService;

@Service
public class PaqueteServiceImpl implements IPaqueteService{
    @Autowired
    private IPaqueteDao paqueteDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Paquete> findAll(){
        return (List<Paquete>) paqueteDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Paquete findById(Long id) {
        return paqueteDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Paquete save(Paquete paquete) {
        return paqueteDao.save(paquete);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paqueteDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Paquete> findPaquetes(String descripcion,Pageable pageable) {
        return paqueteDao.findPaquetes(descripcion,pageable);
    }

    @Override
    public List<Paquete> findPaqueteByBeneficiario(Long idPersona) {
        return paqueteDao.findPaqueteByBeneficiario(idPersona);
    }
}
