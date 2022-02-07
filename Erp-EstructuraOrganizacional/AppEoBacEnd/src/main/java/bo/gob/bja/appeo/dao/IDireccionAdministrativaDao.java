package bo.gob.presidencia.appeo.dao;

import bo.gob.presidencia.appeo.entities.DireccionAdministrativa;
import bo.gob.presidencia.appeo.entities.Entidad;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface IDireccionAdministrativaDao extends JpaRepository<DireccionAdministrativa, Long>{
    
    List<DireccionAdministrativa> findByEstadoRegistro(Boolean estadoRegistro);
    
    List<DireccionAdministrativa> findByEntidadAndEstadoRegistroTrue(Entidad entidad);   
    
    @Query(value = "SELECT * FROM estructura_organizacional.direccion_administrativa da  \n" +
        "WHERE (replace(upper(da.descripcion), ' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%') \n" +
        "or replace(da.codigo, ' ','') like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or replace(upper(da.sigla),' ','')like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or cast (da.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ',''), '*', '%'), '%') \n" +
        "or cast(da.fecha_fin as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%'))\n" +
        "and da.estado_registro is true \n" +
        "and da.identidad = ?2 \n" +
        "group by da.idda order by (da.codigo, da.descripcion)",    
    countQuery = "SELECT count(*) FROM estructura_organizacional.direccion_administrativa da\n" +
        "WHERE (replace(da.descripcion, ' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%') \n" +
        "or replace(da.codigo, ' ','') like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or replace(upper(da.sigla),' ','')like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or cast (da.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ',''), '*', '%'), '%') \n" +
        "or cast(da.fecha_fin as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%'))\n" +
        "and da.estado_registro is true \n" +
        "and da.identidad = ?2 \n" +
        "group by da.idda order by (da.codigo, da.descripcion)",nativeQuery = true)
    Page<DireccionAdministrativa> findDireccionAdministrativa(String descripcion, Long identidad, Pageable pageable); 
    
}
