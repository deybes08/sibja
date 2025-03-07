package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IJustificativoTODao;
import bo.gob.bja.appReloj.entitiesSecondary.JustificativoTO;
import bo.gob.bja.appReloj.services.IJustificativoTOService;

@Service
public class JustificativoTOServiceImpl implements IJustificativoTOService{
    
    @Autowired
    private IJustificativoTODao justificativoTODao;

    @Override
    @Transactional(readOnly = true)
    public List<JustificativoTO> findAll() {
        return (List<JustificativoTO>) justificativoTODao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public JustificativoTO findById(Long id) {
        return justificativoTODao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public JustificativoTO save(JustificativoTO justificativoTO) {
        return justificativoTODao.save(justificativoTO);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        justificativoTODao.deleteById(id);
    }

    @Override
    public List<JustificativoTO> listJustificativoSolicitados(Long id) {
        return justificativoTODao.listJustificativoSolicitados(id);
    }
}
