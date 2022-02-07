package bo.gob.presidencia.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.registrarSistema.entities.Gestion;

public interface IGestionDao extends JpaRepository<Gestion, Long>{
    
    Gestion findByEstado(String estado);
}
