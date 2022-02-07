package bo.gob.presidencia.appReloj.services;

import bo.gob.presidencia.appReloj.entities.RegistroFacialBiometrica;
import java.util.List;

public interface IRegistroFacialBiometricaService {
    
    public List<RegistroFacialBiometrica> findByAll();
    
    public RegistroFacialBiometrica findById(Long id);
    
    public RegistroFacialBiometrica save(RegistroFacialBiometrica regfacbio);

	public void delete(Long id);
    
}
