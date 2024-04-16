package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Correlativo;

public interface ICorrelativoDao extends JpaRepository<Correlativo, Long> {

    @Query(value = "select max(contador) from nucleo.correlativo\n" +
            "where nombre = :nombre", nativeQuery = true)
    Integer obtenerContadorPorTipoNombre(String nombre);
}
