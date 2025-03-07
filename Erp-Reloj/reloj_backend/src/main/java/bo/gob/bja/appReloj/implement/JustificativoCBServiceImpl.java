package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IJustificativoCBDao;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoCB;
import bo.gob.bja.appReloj.services.IJustificativoCBService;

@Service
public class JustificativoCBServiceImpl implements IJustificativoCBService{
    
    @Autowired
    private IJustificativoCBDao justificativoCBDao;

    @Override
    @Transactional(readOnly = true)
    public List<JustificativoCB> findAll() {
        return (List<JustificativoCB>) justificativoCBDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public JustificativoCB findById(Long id) {
        return justificativoCBDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public JustificativoCB save(JustificativoCB justificativoCB) {
        return justificativoCBDao.save(justificativoCB);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        justificativoCBDao.deleteById(id);
    }

    @Override
    public List<JustificativoCB> listJustificativoSolicitados(Long id) {
        return justificativoCBDao.listJustificativoSolicitados(id);
    }
}
