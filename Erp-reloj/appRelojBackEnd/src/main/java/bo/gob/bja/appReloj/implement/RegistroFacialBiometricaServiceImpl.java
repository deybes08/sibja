package bo.gob.presidencia.appReloj.implement;

import bo.gob.presidencia.appReloj.dao.IRegistroFacialBiometricaDao;
import bo.gob.presidencia.appReloj.entities.RegistroFacialBiometrica;
import bo.gob.presidencia.appReloj.services.IRegistroFacialBiometricaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistroFacialBiometricaServiceImpl implements IRegistroFacialBiometricaService{
    
    @Autowired
    private IRegistroFacialBiometricaDao registrofacialbiometricaDao;

    @Override
    @Transactional(readOnly = true)
    public List<RegistroFacialBiometrica> findByAll() {
        return (List<RegistroFacialBiometrica>) registrofacialbiometricaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public RegistroFacialBiometrica findById(Long id) {
        return registrofacialbiometricaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RegistroFacialBiometrica save(RegistroFacialBiometrica regfacbio) {
        return registrofacialbiometricaDao.save(regfacbio);
    }
    
    @Override
    @Transactional
    public void delete(Long id) {
        registrofacialbiometricaDao.deleteById(id);
    }
}
