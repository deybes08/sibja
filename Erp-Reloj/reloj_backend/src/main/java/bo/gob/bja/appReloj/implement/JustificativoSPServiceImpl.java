package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IJustificativoSPDao;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoSP;
import bo.gob.bja.appReloj.services.IJustificativoSPService;

@Service
public class JustificativoSPServiceImpl implements IJustificativoSPService{
    

    @Autowired
    private IJustificativoSPDao justificativoSPDao;

    @Override
    @Transactional(readOnly = true)
    public List<JustificativoSP> findAll() {
        return (List<JustificativoSP>) justificativoSPDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public JustificativoSP findById(Long id) {
        return justificativoSPDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public JustificativoSP save(JustificativoSP justificativoSP) {
        return justificativoSPDao.save(justificativoSP);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        justificativoSPDao.deleteById(id);
    }

    @Override
    public List<JustificativoSP> listJustificativoSolicitados(Long id) {
        return justificativoSPDao.listJustificativoSolicitados(id);
    }
}
