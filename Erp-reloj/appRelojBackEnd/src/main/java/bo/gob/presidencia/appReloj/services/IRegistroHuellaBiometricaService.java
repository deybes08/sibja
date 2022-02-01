package bo.gob.presidencia.appReloj.services;

import bo.gob.presidencia.appReloj.entities.RegistroHuellaBiometrica;
import java.util.List;


public interface IRegistroHuellaBiometricaService {
    
    public List<RegistroHuellaBiometrica> findByAll();
    
    public RegistroHuellaBiometrica findById(Long id);
    
    public RegistroHuellaBiometrica save(RegistroHuellaBiometrica reghuebio);
    
}
