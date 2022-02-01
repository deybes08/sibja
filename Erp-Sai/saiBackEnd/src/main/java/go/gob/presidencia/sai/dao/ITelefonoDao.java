package go.gob.presidencia.sai.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import go.gob.presidencia.sai.entities.Telefono;

public interface ITelefonoDao extends JpaRepository<Telefono, Long>{
    
}
