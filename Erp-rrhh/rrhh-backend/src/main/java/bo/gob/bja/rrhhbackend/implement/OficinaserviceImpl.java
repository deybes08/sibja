package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IOficinaDao;
import bo.gob.presidencia.rrhhbackend.entities.Oficina;
import bo.gob.presidencia.rrhhbackend.entities.Piso;
import bo.gob.presidencia.rrhhbackend.services.IOficinaService;

@Service
public class OficinaserviceImpl implements IOficinaService{
    
    @Autowired
    private IOficinaDao oficinaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Oficina> findAll(){
        return (List<Oficina>) oficinaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Oficina findById(Long id) {
        return oficinaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Oficina save(Oficina oficina) {
        return oficinaDao.save(oficina);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        oficinaDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Oficina> findByPisoAndEstadoTrue(Piso piso, Pageable pageable) {
        return oficinaDao.findByPisoAndEstadoTrue(piso, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Oficina> findByPisoAndEstadoTrue(Piso piso){
        return (List<Oficina>) oficinaDao.findByPisoAndEstadoTrue(piso);
    }
}
