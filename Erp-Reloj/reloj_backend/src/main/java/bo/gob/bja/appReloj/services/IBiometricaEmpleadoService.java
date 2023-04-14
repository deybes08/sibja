package bo.gob.bja.appReloj.services;

import bo.gob.bja.appReloj.entities.BiometricaEmpleado;
import java.util.List;

public interface IBiometricaEmpleadoService {
    
    public List<BiometricaEmpleado> findByAll();
    
    public BiometricaEmpleado findById(Long id);
    
    public BiometricaEmpleado save(BiometricaEmpleado bioemp);
    
}
