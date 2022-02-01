package bo.gob.presidencia.appeo.dao;

import bo.gob.presidencia.appeo.entities.Puestos;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface IPuestosDao extends JpaRepository<Puestos, Long>{
    
    List<Puestos> findByEstadoRegistro(Boolean estadoRegistro);  
    
    @Query(value = "SELECT * FROM estructura_organizacional.puestos p \n" +
        "WHERE (replace(upper(p.descripcion),' ','' ) like concat('%',replace(replace(upper(?1), ' ',''), '*', '%'), '%') \n" +
        "or replace(p.codigo, ' ','') like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%')\n" +
        "or cast (p.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%') \n" +
        "or cast(p.fecha_fin as varchar) like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%') )\n" +
        "and p.estado_registro is true \n"+    
        "group by p.idpuesto order by (p.codigo, p.descripcion)",    
    countQuery = "SELECT count(*) FROM estructura_organizacional.puestos p,  concat('%',replace(?1, '*', '%'), '%')  as ola \n" +
        "WHERE (replace(p.descripcion,' ','' ) like concat('%',replace(replace(upper(?1), ' ',''), '*', '%'), '%') \n" +
        "or replace(p.codigo, ' ','') like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%')\n" +
        "or cast (p.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%') \n" +
        "or cast(p.fecha_fin as varchar) like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%') )\n" +
        "and p.estado_registro is true \n"+    
        "group by p.idpuesto,ola order by (p.codigo, p.descripcion)",nativeQuery = true)
    Page<Puestos> findPuestos(String descripcion, Pageable pageable); 
}
