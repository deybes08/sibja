package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IJustificativoScPDao;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoScP;
import bo.gob.bja.appReloj.services.IJustificativoScPService;

@Service
public class IJustificativoScPServiceImpl implements IJustificativoScPService{
    
    @Autowired
    private IJustificativoScPDao justificativoScPDao;

    @Override
    @Transactional(readOnly = true)
    public List<JustificativoScP> findAll() {
        return (List<JustificativoScP>) justificativoScPDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public JustificativoScP findById(Long id) {
        return justificativoScPDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public JustificativoScP save(JustificativoScP justificativoScP) {
        return justificativoScPDao.save(justificativoScP);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        justificativoScPDao.deleteById(id);
    }

    @Override
    public List<JustificativoScP> listJustificativoSolicitados(Long id) {
        return justificativoScPDao.listJustificativoSolicitados(id);
    }
}
