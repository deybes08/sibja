package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.Correlativo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICorrelativoDao extends JpaRepository<Correlativo, Long> {

    @Query(value = "select max(contador) from nucleo.correlativo\n" +
            "where nombre = :nombre", nativeQuery = true)
    Integer obtenerContadorPorTipoNombre(String nombre);
}
