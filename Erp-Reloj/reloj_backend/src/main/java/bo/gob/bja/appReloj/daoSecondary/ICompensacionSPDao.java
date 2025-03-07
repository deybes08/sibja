package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionSP;

public interface ICompensacionSPDao extends JpaRepository<CompensacionSP, Long>{
    
    @Query(value = "select * \n"
            + "from public.compensacion_sp c \n"
            + "where c.id_justificativo = :id", nativeQuery = true)
    List<CompensacionSP> detalleByIdCompensacion(Long id);
}
