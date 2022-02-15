package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoHorario;

public interface ITipoHorarioDao extends JpaRepository<TipoHorario, Long> {
    
}
