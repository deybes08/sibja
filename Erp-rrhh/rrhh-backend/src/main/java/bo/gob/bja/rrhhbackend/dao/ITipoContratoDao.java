package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoContrato;

public interface ITipoContratoDao extends JpaRepository<TipoContrato, Long> {
    
}
