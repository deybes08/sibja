package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TrabajoCentroSalud;

public interface ITrabajoCentroSaludDao extends JpaRepository<TrabajoCentroSalud, Long> {
    
}
