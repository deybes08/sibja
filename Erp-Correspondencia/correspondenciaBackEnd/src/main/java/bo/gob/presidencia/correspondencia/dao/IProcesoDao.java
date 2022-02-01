package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.correspondencia.entities.Proceso;

public interface IProcesoDao extends JpaRepository<Proceso, Long>{
    
    @Query(value = "select * \n"
    +"from correspondencia.proceso \n" 
    +"where (replace(upper(proceso.proceso), ' ', '')) like concat('%',replace(replace(upper(:proceso),' ',''), '*', '%'), '%') \n"
    +"and estado_registro=true",    
    countQuery = "select count(*) \n"
    +"from correspondencia.proceso \n"
    +"where (replace(upper(proceso.proceso), ' ', '')) like concat('%',replace(replace(upper(:proceso),' ',''), '*', '%'), '%') \n"
    +"and estado_registro=true",nativeQuery = true)
    Page<Proceso> buscarProceso(String proceso, Pageable pageable);
}
