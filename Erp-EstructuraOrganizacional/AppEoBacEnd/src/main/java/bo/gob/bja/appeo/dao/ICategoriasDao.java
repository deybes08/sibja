package bo.gob.presidencia.appeo.dao;

import bo.gob.presidencia.appeo.entities.Categorias;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICategoriasDao extends JpaRepository<Categorias, Long>{
    
    List<Categorias> findByEstadoRegistro(Boolean estadoRegistro);
    
    @Query(value = "select * from estructura_organizacional.categorias c \n" +
        "where c.estado_registro is true \n" +
        "and (replace(upper(c.descripcion),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or replace(upper(c.estado),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%'))\n" +
        "group by c.idcategoria order by c.idcategoria",    
    countQuery = "select count(*) from estructura_organizacional.categorias c \n" +
        "where c.estado_registro is true \n" +
        "and (replace(upper(c.descripcion),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%')\n" +
        "or replace(upper(c.estado),' ','') like concat('%',replace(replace(upper(?1),' ',''),'*', '%'),'%'))\n" +
        "group by c.idcategoria order by c.idcategoria",nativeQuery = true)
    Page<Categorias> findCategorias(String descripcion, Pageable pageable); 

    List<Categorias> findByEstado(String estado);
    
}
