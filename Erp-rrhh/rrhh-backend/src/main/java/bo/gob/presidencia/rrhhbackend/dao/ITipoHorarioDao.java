package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoHorario;

public interface ITipoHorarioDao extends JpaRepository<TipoHorario, Long> {
    
}
