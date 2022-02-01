package bo.gob.presidencia.appReloj.implement;

import bo.gob.presidencia.appReloj.dao.IRegistroHuellaBiometricaDao;
import bo.gob.presidencia.appReloj.entities.RegistroHuellaBiometrica;
import bo.gob.presidencia.appReloj.services.IRegistroHuellaBiometricaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistroHuellaBiometricaServiceImpl implements IRegistroHuellaBiometricaService{
    
    @Autowired
    private IRegistroHuellaBiometricaDao registrohuellabiometricaDao;

    @Override
    @Transactional(readOnly = true)
    public List<RegistroHuellaBiometrica> findByAll() {
        return (List<RegistroHuellaBiometrica>) registrohuellabiometricaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public RegistroHuellaBiometrica findById(Long id) {
        return registrohuellabiometricaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RegistroHuellaBiometrica save(RegistroHuellaBiometrica reghuebio) {
        return registrohuellabiometricaDao.save(reghuebio);
    }
    
    
}
