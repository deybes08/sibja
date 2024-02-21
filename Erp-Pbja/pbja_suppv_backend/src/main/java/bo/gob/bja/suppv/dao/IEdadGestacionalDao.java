package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.EdadGestacional;

public interface IEdadGestacionalDao extends JpaRepository<EdadGestacional, Long> {

        @Query(value = "select \n"
                        + "	eg.*, p.* \n"
                        + "from \n"
                        + "	nucleo_bono.edad_gestacional eg \n"
                        + " inner join rrhh.parametricas p on p.id_parametrica = eg.id_parametrica \n"
                        + "where \n"
                        + "	p.descripcion like concat('%', :mesGestacion, '%') \n"
                        + " and \n"
                        + " eg.id_tipo_edad_gestacional = :idTipoEdadGestacional \n"
                        + " order by \n"
                        + "	p.descripcion", countQuery = "select \n"
                                        + "count(*) \n"
                                        + "from \n"
                                        + "nucleo_bono.edad_gestacional eg \n"
                                        + "inner join rrhh.parametricas p on p.id_parametrica = eg.id_parametrica \n"
                                        + "where \n"
                                        + "p.descripcion like concat('%', :mesGestacion, '%')"
                                        + " and \n"
                                        + " eg.id_tipo_edad_gestacional = :idTipoEdadGestacional", nativeQuery = true)
        Page<EdadGestacional> findByMesGestacion(String mesGestacion, Long idTipoEdadGestacional, Pageable pageable);
    
    @Query(value = "select eg.*, p.* \n"
    		+ "from  nucleo_bono.edad_gestacional eg \n"
    		+ "inner join rrhh.parametricas p on 	p.id_parametrica = eg.id_parametrica \n"
    		+ "inner join nucleo_bono.tipo_edad_gestacional teg on teg.id_tipo_edad_gestacional = eg.id_tipo_edad_gestacional \n"
    		+ "where eg.semana_inicial >= teg.inicio_semana_calculo  and p.estado = true 	and teg.nombre_tipo = :tipo \n"
    		+ "order by p.descripcion asc", nativeQuery = true)
    List<EdadGestacional> findEdadGestacionalMayorCuartoMesxTipo(String tipo);

        @Query(value = "select \n"
                        + "    eg.*, \n"
                        + "    p.* \n"
                        + "from \n"
                        + "    nucleo_bono.edad_gestacional eg \n"
                        + "inner join rrhh.parametricas p on \n"
                        + "    p.id_parametrica = eg.id_parametrica \n"
                        + "inner join nucleo_bono.tipo_edad_gestacional teg on \n"
                        + "    teg.id_tipo_edad_gestacional = eg.id_tipo_edad_gestacional \n"
                        + "where \n"
                        + "    eg.semana_inicial >= teg.inicio_semana_calculo \n"
                        + "    and p.estado = true \n"
                        + "    and teg.estado = 'VIGENTE' \n"
                        + "order by p.descripcion asc", nativeQuery = true)
        List<EdadGestacional> findEdadGestacionalMayorCuartoMes();
}
