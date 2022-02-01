package bo.gob.presidencia.rrhhbackend.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IRecindirCondicionLaboralDao;
import bo.gob.presidencia.rrhhbackend.entities.RecindirCondicionLaboral;
import bo.gob.presidencia.rrhhbackend.services.IRecindirCondicionLaboralService;

@Service
public class RecindirCondicionLaboralServiceImpl implements IRecindirCondicionLaboralService{
    
    @Autowired
    private IRecindirCondicionLaboralDao recindirCondicionLaboralDao;

    @Override
    @Transactional(readOnly = true)
    public RecindirCondicionLaboral findById(Long id) {
        return recindirCondicionLaboralDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RecindirCondicionLaboral save(RecindirCondicionLaboral recindirCondicionLaboral) {
        return recindirCondicionLaboralDao.save(recindirCondicionLaboral);
    }
}
