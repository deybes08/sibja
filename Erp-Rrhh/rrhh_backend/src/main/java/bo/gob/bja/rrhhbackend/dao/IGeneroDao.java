package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Genero;

public interface IGeneroDao extends JpaRepository<Genero, Long>{
    
}
