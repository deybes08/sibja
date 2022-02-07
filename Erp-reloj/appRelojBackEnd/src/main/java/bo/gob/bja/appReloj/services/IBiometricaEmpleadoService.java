package bo.gob.presidencia.appReloj.services;

import bo.gob.presidencia.appReloj.entities.BiometricaEmpleado;
import java.util.List;

public interface IBiometricaEmpleadoService {
    
    public List<BiometricaEmpleado> findByAll();
    
    public BiometricaEmpleado findById(Long id);
    
    public BiometricaEmpleado save(BiometricaEmpleado bioemp);
    
}
