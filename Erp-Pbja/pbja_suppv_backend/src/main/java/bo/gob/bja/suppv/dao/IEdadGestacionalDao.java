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
            + "order by \n"
            + "	p.descripcion", countQuery = "select \n"
                    + "count(*) \n"
                    + "from \n"
                    + "nucleo_bono.edad_gestacional eg \n"
                    + "inner join rrhh.parametricas p on p.id_parametrica = eg.id_parametrica \n"
                    + "where \n"
                    + "p.descripcion like concat('%', :mesGestacion, '%')", nativeQuery = true)
    Page<EdadGestacional> findByMesGestacion(String mesGestacion, Pageable pageable);

    @Query(value = "select \n"
            + "	eg.*, p.* \n"
            + "from \n"
            + "	nucleo_bono.edad_gestacional eg \n"
            + "inner join rrhh.parametricas p on \n"
            + "	p.id_parametrica = eg.id_parametrica \n"
            + "where \n"
            + "	eg.semana_inicial > 16 \n"
            + "	and p.estado = true", nativeQuery = true)
    List<EdadGestacional> findEdadGestacionalMayorCuartoMes();
    
    @Query(value = "select eg.*, p.* \n"
    		+ "from  nucleo_bono.edad_gestacional eg \n"
    		+ "inner join rrhh.parametricas p on 	p.id_parametrica = eg.id_parametrica \n"
    		+ "inner join nucleo_bono.tipo_edad_gestacional teg on teg.id_tipo_edad_gestacional = eg.id_tipo_edad_gestacional \n"
    		+ "where eg.semana_inicial > 16 and p.estado = true 	and teg.nombre_tipo = :tipo", nativeQuery = true)
    List<EdadGestacional> findEdadGestacionalMayorCuartoMesxTipo(String tipo);
}
