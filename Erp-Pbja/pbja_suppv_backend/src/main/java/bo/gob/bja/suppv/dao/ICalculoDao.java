package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Calculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICalculoDao extends JpaRepository<Calculo, Long> {

    @Query(value = "SELECT c.*, 0 as clazz_ \n"
            + "FROM subsidio.calculo c \n"
            + "WHERE usuario_creacion = :usuario and cast(c.fum as text) like '%' || replace(:fum, '*', '%') || '%' \n"
            + "group by id_calculo \n"
            + "order by id_calculo desc",
            countQuery = "SELECT count(*) \n"
            + "FROM subsidio.calculo c \n"
            + "WHERE usuario_creacion = :usuario and cast(c.fum as text) like concat('%', replace(:fum, '*', '%'), '%') \n"
            + "group by id_calculo \n"
            + "order by id_calculo desc", nativeQuery = true)
    Page<Calculo> findCalculos(String fum, Pageable pageable, String usuario);
}
