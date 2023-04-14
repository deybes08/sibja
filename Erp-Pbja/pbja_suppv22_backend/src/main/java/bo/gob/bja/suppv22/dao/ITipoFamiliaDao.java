package bo.gob.bja.suppv22.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.TipoFamilia;

public interface ITipoFamiliaDao extends JpaRepository<TipoFamilia, Long> {

    @Query(value = "select * \n"
            + "from nucleo_bono.tipo_familia \n"
            + "where (replace(upper(descripcion_tipo_familia), ' ', '')) like concat('%',replace(replace(upper(:descripcionTipoFamilia),' ',''), '*', '%'), '%') \n"
            + "order by id_tipo_familia desc", countQuery = "select count(*) \n"
                    + "from nucleo_bono.tipo_familia \n"
                    + "where (replace(upper(descripcion_tipo_familia), ' ', '')) like concat('%',replace(replace(upper(:descripcionTipoFamilia),' ',''), '*', '%'), '%')", nativeQuery = true)
    Page<TipoFamilia> findByDescripcion(String descripcionTipoFamilia, Pageable pageable);
}
