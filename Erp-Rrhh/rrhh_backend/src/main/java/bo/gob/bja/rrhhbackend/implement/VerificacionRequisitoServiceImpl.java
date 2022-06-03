package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IVerificacionRequisitoDao;
import bo.gob.bja.rrhhbackend.entities.VerificacionRequisito;
import bo.gob.bja.rrhhbackend.services.IVerificacionRequisitoService;

@Service
public class VerificacionRequisitoServiceImpl implements IVerificacionRequisitoService{
    
    @Autowired
    private IVerificacionRequisitoDao verificacionRequisitoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<VerificacionRequisito> findAll(){
        return (List<VerificacionRequisito>) verificacionRequisitoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public VerificacionRequisito findById(Long id) {
        return verificacionRequisitoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public VerificacionRequisito save(VerificacionRequisito verificacionRequisito) {
        return verificacionRequisitoDao.save(verificacionRequisito);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        verificacionRequisitoDao.deleteById(id);
    }
}
