package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.JustificativoTO;

public interface IJustificativoTODao extends JpaRepository<JustificativoTO, Long>{
    
    @Query(value = "select * \n"
            + "from public.justificativo_to j \n"
            + "inner join public.personnel_employee_to pe on pe.Id = j.id \n"
            + "inner join public.tipo_boleta tb on tb.id_tipo_boleta = j.id_tipo_boleta \n"
            + "where j.id = :id \n"
            + "order by j.id_justificativo desc", nativeQuery = true)
    List<JustificativoTO> listJustificativoSolicitados(Long id);
}
