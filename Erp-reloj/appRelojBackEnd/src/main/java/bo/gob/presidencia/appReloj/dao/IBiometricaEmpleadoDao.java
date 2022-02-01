package bo.gob.presidencia.appReloj.dao;

import bo.gob.presidencia.appReloj.entities.BiometricaEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IBiometricaEmpleadoDao extends JpaRepository<BiometricaEmpleado, Long>{
    
}
