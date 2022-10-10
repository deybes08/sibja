package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Infraestructura;
import org.springframework.data.jpa.repository.Query;

public interface IInfraestructuraDao extends JpaRepository<Infraestructura, Long> {

    List<Infraestructura> findByEstadoTrue();

    @Query(value = "select * from rrhh.infraestructura where id_infraestructura <> 1 ", nativeQuery = true)
    List<Infraestructura> findAllMedicos();
}
