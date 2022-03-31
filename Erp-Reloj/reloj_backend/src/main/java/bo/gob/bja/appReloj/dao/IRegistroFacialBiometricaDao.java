package bo.gob.bja.appReloj.dao;

import bo.gob.bja.appReloj.entities.RegistroFacialBiometrica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRegistroFacialBiometricaDao extends JpaRepository<RegistroFacialBiometrica, Long>{
    
}
