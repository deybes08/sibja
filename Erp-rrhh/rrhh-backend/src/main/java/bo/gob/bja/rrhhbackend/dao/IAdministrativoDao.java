package bo.gob.bja.rrhhbackend.dao;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Administrativo;

public interface IAdministrativoDao extends JpaRepository<Administrativo, Long> {
    
    @Query(value = "SELECT persona.*, empleado.*, administrativo.* \n"
        + "FROM \n"
        + "nucleo.persona JOIN rrhh.empleado USING (idpersona) \n"
        + "join rrhh.administrativo using(idpersona) \n"
        + "WHERE nombres like '%' || replace(?1, '*', '%')  || '%' \n"  
        + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n" 
        + "or segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
        + "or extension like '%' || replace(?1, '*', '%') \n"
        + "order by (primer_apellido, segundo_apellido, nombres)",
    countQuery =  "SELECT count(*) \n"
        + "FROM  \n"
        + "nucleo.persona JOIN rrhh.empleado USING (idpersona) \n"
        + "join rrhh.administrativo using(idpersona) \n"
        + "WHERE nombres like '%' || replace(?1, '*', '%')  || '%' \n"    
        + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n"  
        + "or segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
        + "or extension like '%' || replace(?1, '*', '%')",
    nativeQuery = true)
    Page<Administrativo> findEmpleadoAdministrativo(String nombre, Pageable pageable);
}
