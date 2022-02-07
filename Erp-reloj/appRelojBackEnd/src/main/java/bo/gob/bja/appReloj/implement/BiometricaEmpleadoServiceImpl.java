package bo.gob.presidencia.appReloj.implement;

import bo.gob.presidencia.appReloj.dao.IBiometricaEmpleadoDao;
import bo.gob.presidencia.appReloj.entities.BiometricaEmpleado;
import bo.gob.presidencia.appReloj.services.IBiometricaEmpleadoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BiometricaEmpleadoServiceImpl implements IBiometricaEmpleadoService {
    
    @Autowired
    private IBiometricaEmpleadoDao biometricaempleadoDao;

    @Override
    @Transactional(readOnly = true)
    public List<BiometricaEmpleado> findByAll() {
        return (List < BiometricaEmpleado >) biometricaempleadoDao.findAll();
    }

    @Override
    @Transactional
    public BiometricaEmpleado findById(Long id) {
        return biometricaempleadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public BiometricaEmpleado save(BiometricaEmpleado bioemp) {
        return biometricaempleadoDao.save(bioemp);
    }
    
    
    
}
