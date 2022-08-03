package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Inscripcion;

public interface IInscripcionDao extends JpaRepository<Inscripcion, Long> {
    
}
