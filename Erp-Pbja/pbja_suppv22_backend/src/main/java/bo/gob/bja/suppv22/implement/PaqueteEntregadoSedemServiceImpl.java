package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IPaqueteEntregadoSedemDao;
import bo.gob.bja.suppv22.entities.PaqueteEntregadoSedem;
import bo.gob.bja.suppv22.services.IPaqueteEntregadoSedemService;

@Service
public class PaqueteEntregadoSedemServiceImpl implements IPaqueteEntregadoSedemService{
    
    @Autowired
    private IPaqueteEntregadoSedemDao paqueteEntregadoSedemDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PaqueteEntregadoSedem> findAll(){
        return (List<PaqueteEntregadoSedem>) paqueteEntregadoSedemDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PaqueteEntregadoSedem findById(Long id) {
        return paqueteEntregadoSedemDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PaqueteEntregadoSedem save(PaqueteEntregadoSedem paqueteEntregadoSedem) {
        return paqueteEntregadoSedemDao.save(paqueteEntregadoSedem);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paqueteEntregadoSedemDao.deleteById(id);
    }

    @Override
    public PaqueteEntregadoSedem findByNroDistribucion(Long idNroDistribucion) {
        return paqueteEntregadoSedemDao.findByNroDistribucion(idNroDistribucion);
    }

}
