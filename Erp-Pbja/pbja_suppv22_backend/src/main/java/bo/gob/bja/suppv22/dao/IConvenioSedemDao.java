package bo.gob.bja.suppv22.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.ConvenioSedem;

public interface IConvenioSedemDao extends JpaRepository<ConvenioSedem, Long> {
    
    @Query(value = "SELECT convenio_sedem.*, 0 as clazz_ \n" 
    + "FROM subsidio.convenio_sedem \n" 
    + "WHERE descripcion_convenio like '%' || replace(?1, '*', '%') || '%' \n" 
    + "group by id_conveni_sedem \n" 
    + "order by (descripcion_convenio)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.convenio_sedem \n" 
    + "WHERE descripcion_convenio like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "group by id_conveni_sedem \n" 
    + "order by (descripcion_convenio)",nativeQuery = true)
    Page<ConvenioSedem> findConveniosSedem(String descripcion,Pageable pageable); 
}
