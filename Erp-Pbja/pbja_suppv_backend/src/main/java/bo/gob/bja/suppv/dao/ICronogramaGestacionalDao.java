package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.Subsidio;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface ICronogramaGestacionalDao extends JpaRepository<CronogramaGestacional, Long> {

    @Query(
            value = "select * \n"
            + "from nucleo_bono.cronograma_gestacional cg \n"
            + "where id_subsidio = :id and fecha_control notnull \n"
            + "order by nro_paquete  asc",
            nativeQuery = true)
    List<CronogramaGestacional> findRangoPaquete(Long id);

    CronogramaGestacional findBySubsidioAndNroPaquete(Subsidio subsidio, Integer nroPaquete);
}
