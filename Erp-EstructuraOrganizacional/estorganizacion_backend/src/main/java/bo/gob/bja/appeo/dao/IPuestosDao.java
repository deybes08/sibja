package bo.gob.bja.appeo.dao;

import bo.gob.bja.appeo.entities.Puestos;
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
        "order by (idpuesto) desc",    
    countQuery = "SELECT count(*) FROM estructura_organizacional.puestos p,  concat('%',replace(?1, '*', '%'), '%')  as ola \n" +
        "WHERE (replace(p.descripcion,' ','' ) like concat('%',replace(replace(upper(?1), ' ',''), '*', '%'), '%') \n" +
        "or replace(p.codigo, ' ','') like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%')\n" +
        "or cast (p.fecha_inicio as varchar)like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%') \n" +
        "or cast(p.fecha_fin as varchar) like concat('%',replace(replace(?1,' ', ''), '*', '%'), '%') )\n" +
        "and p.estado_registro is true",nativeQuery = true)
    Page<Puestos> findPuestos(String descripcion, Pageable pageable); 

    @Query(value = "select * \n"
    + "from estructura_organizacional.puestos as p \n"
    + "where estado_registro = true \n"
    + "and not exists (select puestos.* \n"
    + "                    from estructura_organizacional.puestos inner join estructura_organizacional.detalle_escala_salarial \n"
    + "                    on puestos.idpuesto = detalle_escala_salarial.idpuesto \n"
    + "                    where id_escala_salarial = :idEscalaSalarial and puestos.idpuesto = p.idpuesto)", nativeQuery = true)
    List<Puestos> findPuestosByEscalaSalarial(Long idEscalaSalarial);
}
