package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IMotivoEdicionPersonaDao;
import bo.gob.bja.suppv.entities.MotivoEdicionPersona;
import bo.gob.bja.suppv.services.IMotivoEdicionPersonaService;

@Service
public class MotivoEdicionPersonaServiceImpl implements IMotivoEdicionPersonaService{
    
    @Autowired
    private IMotivoEdicionPersonaDao motivoEdicionPersonaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<MotivoEdicionPersona> findAll(){
        return (List<MotivoEdicionPersona>) motivoEdicionPersonaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public MotivoEdicionPersona findById(Long id) {
        return motivoEdicionPersonaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public MotivoEdicionPersona save(MotivoEdicionPersona motivoEdicionPersona) {
        return motivoEdicionPersonaDao.save(motivoEdicionPersona);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        motivoEdicionPersonaDao.deleteById(id);
    }
}
