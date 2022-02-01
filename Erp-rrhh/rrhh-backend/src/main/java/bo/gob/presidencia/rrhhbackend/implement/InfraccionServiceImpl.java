package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IInfraccionDao;
import bo.gob.presidencia.rrhhbackend.entities.Infraccion;
import bo.gob.presidencia.rrhhbackend.services.IInfraccionService;

@Service
public class InfraccionServiceImpl implements IInfraccionService{
    
    @Autowired
    private IInfraccionDao infraccionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Infraccion> findAll(){
        return (List<Infraccion>) infraccionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Infraccion findById(Long id) {
        return infraccionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Infraccion save(Infraccion infraccion) {
        return infraccionDao.save(infraccion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        infraccionDao.deleteById(id);
    }
}
