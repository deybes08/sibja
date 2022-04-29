package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Persona;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.Query;


public interface IPersonaDao extends IPersonaBaseDao<Persona>{

    @Query(value = "SELECT persona.*, 0 as clazz_ \n"
    + "FROM nucleo.persona \n" 
    + "WHERE nombres like '%' || replace(?1, '*', '%') || '%' \n"  
    + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n"
    + "or segundo_apellido like '%' || replace(?1, '*', '%') group by idpersona \n" 
    + "order by (primer_apellido,segundo_apellido,nombres)", nativeQuery = true)
    List<Persona> findByPersonas(String buscarPersona);
    
    @Query(value = "SELECT *, 0 as clazz_ \n" 
    + "FROM nucleo.persona \n"
    + "WHERE nombres like CONCAT('%', replace(?1, '*', '%'), '%') \n" 
    + "or primer_apellido like concat('%', replace(?1, '*', '%'), '%') \n"
    + "or segundo_apellido like concat('%', replace(?1, '*', '%'), '%') \n"
    + "or cast(nro_documento as varchar ) like concat('%', replace(?1, '*', '%')) \n"
    + "group by idpersona order by (primer_apellido,segundo_apellido,nombres)",
    countQuery =  "SELECT count(*) \n"
    + "FROM nucleo.persona \n"
    + "WHERE nombres like concat('%', replace(?1, '*', '%'), '%') \n"  
    + "or primer_apellido like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "or segundo_apellido like concat('%', replace(?1, '*', '%'), '%') \n"
    + "or cast(nro_documento as varchar ) like concat('%', replace(?1, '*', '%')) \n" 
    + "group by idpersona order by (primer_apellido,segundo_apellido,nombres)",nativeQuery = true)
    Page<Persona> findPersona(String nombre, Pageable pageable);    
}