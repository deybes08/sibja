package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.Compensacion;

public interface ICompensacionDao extends JpaRepository<Compensacion, Long> {

    @Query(value = "select * \n"
            + "from public.compensacion c \n"
            + "where c.id_justificativo = :id", nativeQuery = true)
    List<Compensacion> detalleByIdCompensacion(Long id);
}
