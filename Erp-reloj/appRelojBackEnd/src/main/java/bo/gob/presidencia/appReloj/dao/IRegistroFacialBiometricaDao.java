package bo.gob.presidencia.appReloj.dao;

import bo.gob.presidencia.appReloj.entities.RegistroFacialBiometrica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRegistroFacialBiometricaDao extends JpaRepository<RegistroFacialBiometrica, Long>{
    
}
