package bo.gob.presidencia.appeo.dao;

import bo.gob.presidencia.appeo.entities.Cargos;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface ICargosDao extends JpaRepository<Cargos, Long>{
    
    List<Cargos> findByEstadoRegistro(Boolean estadoRegistro);
    
    @Query(value = "SELECT * FROM estructura_organizacional.cargos c\n" +
        "WHERE (replace(upper(c.descripcion), ' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(c.codigo, ' ','') like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or cast (c.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or cast(c.fecha_fin as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%') )\n" +
        "and c.estado_registro is true \n" +    
        "group by c.idcargo order by (c.codigo, c.descripcion)",    
    countQuery = "SELECT count(*) FROM estructura_organizacional.cargos c\n" +
        "WHERE (replace(upper(c.descripcion), ' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(c.codigo, ' ','') like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or cast (c.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or cast(c.fecha_fin as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%') )\n" +
        "and c.estado_registro is true \n" +    
        "group by c.idcargo order by (c.codigo, c.descripcion)",nativeQuery = true)
    Page<Cargos> findCargos(String descripcion, Pageable pageable); 
}