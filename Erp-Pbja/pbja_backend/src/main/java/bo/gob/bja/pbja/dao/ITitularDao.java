package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.Titular;

public interface ITitularDao extends JpaRepository<Titular, Long>{
    
    @Query(
    value = "SELECT persona.*,titular.* \n" 
    + "FROM nucleo.persona inner join nucleo_bono.titular \n" 
    + "on persona.idpersona = titular.id_titular \n" 
    + "WHERE nombres like '%' || replace('', '*', '%')  || '%' \n"
    + "or primer_apellido like '%' || replace('', '*', '%') || '%' \n"
    + "or segundo_apellido like '%' || replace('', '*', '%') || '%' \n"
    + "order by (primer_apellido, segundo_apellido, nombres)", 
    countQuery = "SELECT COUNT(*) FROM nucleo.persona inner join nucleo_bono.titular \n" 
    + "on persona.idpersona = titular.id_titular \n" 
    + "WHERE nombres like '%' || replace('', '*', '%')  || '%' \n" 
    + "or primer_apellido like '%' || replace('', '*', '%') || '%' \n" 
    + "or segundo_apellido like '%' || replace('', '*', '%') || '%'", 
    nativeQuery = true)
    Page<Titular> findAllTitularesWithPagination(String descripcion, Pageable pageable);
}
