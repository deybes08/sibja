package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.TipoEdadGestacional;

public interface ITipoEdadGestacionalDao extends JpaRepository<TipoEdadGestacional, Long> {

    List<TipoEdadGestacional> findByEstadoRegistroTrue();

    TipoEdadGestacional findByEstado(String estado);

    @Query(value = "select teg.* \n"
            + "from nucleo_bono.tipo_edad_gestacional teg \n"
            + "inner join nucleo_bono.edad_gestacional eg on teg.id_tipo_edad_gestacional = eg.id_tipo_edad_gestacional \n"
            + "where teg.id_tipo_edad_gestacional = :idTipoEdadGestacional", nativeQuery = true)
    List<TipoEdadGestacional> findTipoEdadGestacionalAsignados(Long idTipoEdadGestacional);
    
    @Query(value = "select teg.* \n"
            + "from nucleo_bono.tipo_edad_gestacional teg \n"
            + "where teg.estado='DESUSADO'", nativeQuery = true)
    List<TipoEdadGestacional> findTipoEdadGestacionalInactivos();
}
