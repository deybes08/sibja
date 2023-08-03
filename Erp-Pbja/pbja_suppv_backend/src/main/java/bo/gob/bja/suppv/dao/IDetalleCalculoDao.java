package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.DetalleCalculo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IDetalleCalculoDao extends JpaRepository<DetalleCalculo, Long> {

    @Query(
            value = "select * from subsidio.detalle_calculo dc \n"
            + "where dc.id_calculo = :id\n"
            + "order by id_detalle ",
            nativeQuery = true)
    List<DetalleCalculo> findDetalleByIdCalculo(Long id);
}
