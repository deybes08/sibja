package bo.gob.presidencia.appeo.dao;

import bo.gob.presidencia.appeo.entities.Organigrama;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface IOrganigramaDao extends JpaRepository<Organigrama, Long>{    

    Page<Organigrama> findByEstadoRegistro(boolean b, Pageable pageable);
    
    List<Organigrama> findByEstadoRegistro(boolean estadoRegistro);
    
    @Query(value = "select estructura_organizacional.f_replica_organigrama(:idorganigrama)", nativeQuery = true)
    Integer clonarOrganigrama (Integer idorganigrama);
    
    @Query(value = "SELECT * FROM estructura_organizacional.organigrama o \n" +
        "WHERE (replace(upper(o.descripcion), ' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(o.estado, ' ','') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or cast (o.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or cast(o.fecha_fin as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%') )\n" +
        "and o.estado_registro is true     \n" +
        "group by o.idorganigrama order by (o.descripcion, o.estado)",    
    countQuery = "SELECT count(*) FROM estructura_organizacional.organigrama o \n" +
        "WHERE (replace(upper(o.descripcion), ' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(o.estado, ' ','') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or cast (o.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or cast(o.fecha_fin as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%') )\n" +
        "and o.estado_registro is true     \n" +
        "group by o.idorganigrama order by (o.descripcion, o.estado)",nativeQuery = true)
    Page<Organigrama> findOrganigrama(String descripcion, Pageable pageable); 
        
    Organigrama findByEstado(String estado);
}
