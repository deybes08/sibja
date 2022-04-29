package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.Gestion;

public interface IGestionDao extends JpaRepository<Gestion, Long>{
    
    Gestion findByEstado(String estado);
}
