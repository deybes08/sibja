package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionTO;

public interface ICompensacionTODao extends JpaRepository<CompensacionTO, Long>{
    
    @Query(value = "select * \n"
            + "from public.compensacion_to c \n"
            + "where c.id_justificativo = :id", nativeQuery = true)
    List<CompensacionTO> detalleByIdCompensacion(Long id);
}
