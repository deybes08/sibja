package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ICondicionLaboralDao;
import bo.gob.presidencia.rrhhbackend.entities.CondicionLaboral;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.services.ICondicionLaboralService;

@Service
public class CondicionLaboralImpl implements ICondicionLaboralService{
    
    @Autowired
    private ICondicionLaboralDao condicionLaboralDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CondicionLaboral> findAll(){
        return (List<CondicionLaboral>) condicionLaboralDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CondicionLaboral findById(Long id) {
        return condicionLaboralDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CondicionLaboral save(CondicionLaboral condicionLaboral) {
        return condicionLaboralDao.save(condicionLaboral);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        condicionLaboralDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public CondicionLaboral findByFilePersonalAndEstadoTrue(FilePersonal filePersonal){
        return condicionLaboralDao.findByFilePersonalAndEstadoTrue(filePersonal);
    }
}
