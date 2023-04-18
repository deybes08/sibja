package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Gestion;
import org.springframework.data.jpa.repository.Query;

public interface IGestionDao extends JpaRepository<Gestion, Long> {

    @Query(value = "select * from nucleo.gestion\n" +
            "where estado = 'VIGENTE'" , nativeQuery = true)
    Gestion obtenerGestionVigente();
}
