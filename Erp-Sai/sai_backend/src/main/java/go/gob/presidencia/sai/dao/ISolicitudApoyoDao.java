package go.gob.presidencia.sai.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import go.gob.presidencia.sai.entities.SolicitudApoyo;

public interface ISolicitudApoyoDao extends JpaRepository<SolicitudApoyo, Long>{
    
}
