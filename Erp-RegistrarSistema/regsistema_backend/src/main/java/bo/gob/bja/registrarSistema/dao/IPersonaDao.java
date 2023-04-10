package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Persona;
import java.util.Date;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.Query;

public interface IPersonaDao extends IPersonaBaseDao<Persona> {

    @Query(value = "SELECT persona.*, 0 as clazz_ \n"
            + "FROM nucleo.persona \n"
            + "WHERE nombres like '%' || replace(?1, '*', '%') || '%' \n"
            + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n"
            + "or segundo_apellido like '%' || replace(?1, '*', '%') group by idpersona \n"
            + "order by (primer_apellido,segundo_apellido,nombres)", nativeQuery = true)
    List<Persona> findByPersonas(String buscarPersona);

    @Query(value = "select p.*, 0 as clazz_ \n"
            + "from nucleo.persona p \n"
            + "inner join rrhh.empleado e on e.idpersona = p.idpersona \n"
            + "where p.nombres like concat('%', :nombre, '%') \n"
            + "or p.primer_apellido like concat ('%', :nombre, '%') \n"
            + "or p.segundo_apellido like concat ('%', :nombre, '%') \n"
            + "or cast(nro_documento as varchar) like concat('%', :nombre, '%') \n"
            + "group by p.primer_apellido, p.type_class, p.idpersona \n"
            + "order by p.primer_apellido", countQuery = "select count(p.*) \n"
                    + "from nucleo.persona p \n"
                    + "inner join rrhh.empleado e on e.idpersona = p.idpersona \n"
                    + "where p.nombres like concat('%', :nombre, '%') \n"
                    + "or p.primer_apellido like concat ('%', :nombre, '%') \n"
                    + "or p.segundo_apellido like concat ('%', :nombre, '%') \n"
                    + "or cast(nro_documento as varchar) like concat('%', :nombre, '%') \n"
                    + "group by p.primer_apellido, p.type_class, p.idpersona \n"
                    + "order by p.primer_apellido", nativeQuery = true)
    Page<Persona> findPersona(String nombre, Pageable pageable);
    
    @Query(value = "select *, 0 as clazz_\n" +
                    "from nucleo.persona p \n" +
                    "where p.nro_documento = :documento and p.fecha_nacimiento = :fechaNacimiento limit 10", nativeQuery = true)
    List<Persona> buscarPersonaAutorizada(String documento, Date fechaNacimiento);
}