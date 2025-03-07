package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IJustificativoDao;
import bo.gob.bja.appReloj.entitiesSecondary.Justificativo;
import bo.gob.bja.appReloj.services.IJustificativoService;

@Service
public class JustificativoServiceImpl implements IJustificativoService{
    
    @Autowired
    private IJustificativoDao justificativoDao;

    @Override
    @Transactional(readOnly = true)
    public List<Justificativo> findAll() {
        return (List<Justificativo>) justificativoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Justificativo findById(Long id) {
        return justificativoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Justificativo save(Justificativo justificativo) {
        return justificativoDao.save(justificativo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        justificativoDao.deleteById(id);
    }

    @Override
    public List<Justificativo> listJustificativoSolicitados(Long id) {
        return justificativoDao.listJustificativoSolicitados(id);
    }
}
