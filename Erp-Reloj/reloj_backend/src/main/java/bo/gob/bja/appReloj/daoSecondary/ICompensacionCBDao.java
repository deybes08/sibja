package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionCB;

public interface ICompensacionCBDao extends JpaRepository<CompensacionCB, Long>{
    
    @Query(value = "select * \n"
            + "from public.compensacion_cb c \n"
            + "where c.id_justificativo = :id", nativeQuery = true)
    List<CompensacionCB> detalleByIdCompensacion(Long id);
}
