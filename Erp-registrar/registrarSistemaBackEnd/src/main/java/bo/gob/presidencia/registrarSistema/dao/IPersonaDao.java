package bo.gob.presidencia.registrarSistema.dao;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Persona;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.Query;


public interface IPersonaDao extends IPersonaBaseDao<Persona>{

    @Query(value = "SELECT * FROM sgp.persona WHERE nombres like '%' || replace(?1, '*', '%') || '%' \n"  
    + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n"
    + "or segundo_apellido like '%' || replace(?1, '*', '%') group by idpersona \n" 
    + "order by (primer_apellido,segundo_apellido,nombres)", nativeQuery = true)
    List<Persona> findByPersonas(String buscarPersona);
    
    @Query(value = " SELECT * FROM nucleo.persona WHERE nombres like '%' || replace(?1, '*', '%') || '%'    \n" +
    "     or primer_apellido like '%' || replace(?1, '*', '%') || '%'  \n" +
    "     or segundo_apellido like '%' || replace(?1, '*', '%') || '%'\n" +
    "     or cast(nro_documento as varchar ) like '%' || replace(?1, '*', '%') \n" +
    "     group by idpersona order by (primer_apellido,segundo_apellido,nombres)",
    countQuery =  " SELECT count(*) FROM nucleo.persona WHERE nombres like '%' || replace(?1, '*', '%') || '%'  \n" +
    "     or primer_apellido like '%' || replace(?1, '*', '%') || '%'  \n" +
    "     or segundo_apellido like '%' || replace(?1, '*', '%') || '%'\n" +
    "     or cast(nro_documento as varchar ) like '%' || replace(?1, '*', '%') \n" +
    "     group by idpersona order by (primer_apellido,segundo_apellido,nombres)",nativeQuery = true)
    Page<Persona> findPersona(String nombre, Pageable pageable);    
}