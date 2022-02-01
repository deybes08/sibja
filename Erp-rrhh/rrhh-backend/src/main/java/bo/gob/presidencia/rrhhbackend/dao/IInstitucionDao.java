package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Institucion;

public interface IInstitucionDao extends JpaRepository<Institucion, Long> {
    
}
