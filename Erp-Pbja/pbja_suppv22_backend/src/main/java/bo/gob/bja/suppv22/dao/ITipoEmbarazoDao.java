package bo.gob.bja.suppv22.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.TipoEmbarazo;

public interface ITipoEmbarazoDao extends JpaRepository<TipoEmbarazo, Long>{
    
    @Query(value = "select * \n"
            + "from nucleo_bono.tipo_embarazo te \n"
            + "inner join rrhh.parametricas p on te.id_parametrica = p.id_parametrica \n"
            + "where p.descripcion like concat('%', :descripcion, '%')"
    , countQuery = "select count(*) \n"
            + "from nucleo_bono.tipo_embarazo te \n"
            + "inner join rrhh.parametricas p on te.id_parametrica = p.id_parametrica \n"
            + "where p.descripcion like concat('%', :descripcion, '%')", nativeQuery = true)
    Page<TipoEmbarazo> findTipoEmbarazoByDescripcion(String descripcion, Pageable pageable);
}
