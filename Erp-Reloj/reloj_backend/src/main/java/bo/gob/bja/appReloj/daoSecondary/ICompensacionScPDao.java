package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionScP;

public interface ICompensacionScPDao extends JpaRepository<CompensacionScP, Long> {
    
    @Query(value = "select * \n"
            + "from public.compensacion_scp c \n"
            + "where c.id_justificativo = :id", nativeQuery = true)
    List<CompensacionScP> detalleByIdCompensacion(Long id);
}
