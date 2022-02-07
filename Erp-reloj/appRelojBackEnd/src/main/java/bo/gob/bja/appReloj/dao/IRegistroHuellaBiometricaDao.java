package bo.gob.presidencia.appReloj.dao;

import bo.gob.presidencia.appReloj.entities.RegistroHuellaBiometrica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRegistroHuellaBiometricaDao extends JpaRepository<RegistroHuellaBiometrica, Long>{
    
}
