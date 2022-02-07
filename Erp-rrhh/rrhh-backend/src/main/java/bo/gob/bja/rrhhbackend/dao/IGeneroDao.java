package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Genero;

public interface IGeneroDao extends JpaRepository<Genero, Long>{
    
}
