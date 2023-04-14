package bo.gob.bja.appReloj.dao;

import bo.gob.bja.appReloj.entities.BiometricaEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IBiometricaEmpleadoDao extends JpaRepository<BiometricaEmpleado, Long>{
    
}
