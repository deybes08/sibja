package bo.gob.presidencia.appReloj.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.appReloj.entities.MarcadorBiometrico;

public interface IMarcadorBiometricoDao extends JpaRepository<MarcadorBiometrico, Object>{
    Page<MarcadorBiometrico> findByNombreMarcadorContainingIgnoreCase(String nombre, Pageable pageable); 
    
    Page<MarcadorBiometrico> findByPisoIdPiso(Long idpiso, Pageable pageable);
}
