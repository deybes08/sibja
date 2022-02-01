package bo.gob.presidencia.appeo.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;

public interface IFuenteFinanciamientoDao extends JpaRepository<FuenteFinanciamiento, Long> {
    
    @Query(value = "select * from estructura_organizacional.fuente_financiamiento ff \n" +
        "where ff.estado_registro is true \n" +
        "and (replace(upper(ff.codigo),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or replace(upper(ff.fuente_financiamiento),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or replace(upper(ff.fuente_financiamiento),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%'))\n" +
        "group by ff.id_fuente_financiamiento order by ff.id_fuente_financiamiento",    
    countQuery = "select count(*) from estructura_organizacional.fuente_financiamiento ff \n" +
        "where ff.estado_registro is true \n" +
        "and (replace(upper(ff.codigo),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or replace(upper(ff.fuente_financiamiento),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or replace(upper(ff.fuente_financiamiento),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%'))\n" +
        "group by ff.id_fuente_financiamiento order by ff.id_fuente_financiamiento",nativeQuery = true)
    Page<FuenteFinanciamiento> findFuenteFinanciamiento(String descripcion, Pageable pageable); 
    
    List<FuenteFinanciamiento> findByEstadoRegistroTrue();

    List<FuenteFinanciamiento> findByEstado(String estado);
}
