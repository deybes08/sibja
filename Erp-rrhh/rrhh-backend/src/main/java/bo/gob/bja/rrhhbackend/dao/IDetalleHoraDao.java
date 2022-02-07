package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.DetalleHora;

public interface IDetalleHoraDao extends JpaRepository<DetalleHora, Long> {
    
}
