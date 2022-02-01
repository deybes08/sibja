package bo.gob.presidencia.appReloj.services;

import bo.gob.presidencia.appReloj.entities.MarcadorBiometrico;
import bo.gob.presidencia.appReloj.entities.Piso;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IMarcadorBiometricoService {
    
    public Page<MarcadorBiometrico> findAll(Pageable pageable);
    
    public List<MarcadorBiometrico> findAllMarcadores();
    
    public MarcadorBiometrico findById(Long id);

    public Page<MarcadorBiometrico> findByNombreMarcadorContainingIgnoreCase(String nombre, Pageable pageable);
    
    public MarcadorBiometrico save(MarcadorBiometrico marcadorbiometrico);

    public void delete(Long id);
        
    public Page<MarcadorBiometrico> findByPisoIdPiso(Long idpiso, Pageable pageable);
    
}
