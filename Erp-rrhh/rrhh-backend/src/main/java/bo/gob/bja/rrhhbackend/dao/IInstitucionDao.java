package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Institucion;

public interface IInstitucionDao extends JpaRepository<Institucion, Long> {
    
}
