package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.DetalleHora;

public interface IDetalleHoraDao extends JpaRepository<DetalleHora, Long> {
    
}
