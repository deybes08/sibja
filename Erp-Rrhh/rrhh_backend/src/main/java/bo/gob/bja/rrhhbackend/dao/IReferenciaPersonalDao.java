package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.ReferenciaPersonal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IReferenciaPersonalDao extends JpaRepository<ReferenciaPersonal, Long> {

    @Query(value = "select * from rrhh.referencia_personal rp\n" +
            "where rp.id_experiencia_laboral = :idExperienciaLaboral", nativeQuery = true)
    List<ReferenciaPersonal> findByIdExperienciaLaboral(Long idExperienciaLaboral);
}
