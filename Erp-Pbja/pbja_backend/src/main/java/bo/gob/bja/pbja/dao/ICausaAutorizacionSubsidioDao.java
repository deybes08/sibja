package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

import bo.gob.bja.pbja.entities.CausaAutorizacionSubsidio;

public interface ICausaAutorizacionSubsidioDao extends JpaRepository<CausaAutorizacionSubsidio, Long> {
    
    @Query(
    value = "SELECT * FROM rrhh.parametricas inner join subsidio.causa_autorizacion_subsidio \n" 
    + "on parametricas.id_parametrica = causa_autorizacion_subsidio.id_parametrica \n" 
    + "WHERE descripcion like '%' || replace(?1, '*', '%') || '%' \n"
    + "ORDER BY parametricas.id_parametrica", 
    countQuery = "SELECT count(*) FROM rrhh.parametricas inner join subsidio.causa_autorizacion_subsidio \n" 
    + "on parametricas.id_parametrica = causa_autorizacion_subsidio.id_parametrica \n" 
    + "WHERE descripcion like '%' || replace(?1, '*', '%') || '%'", 
    nativeQuery = true)
    Page<CausaAutorizacionSubsidio> findAllCausaAutorizacionSubsidiosWithPagination(String descripcion, Pageable pageable);
}
