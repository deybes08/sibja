package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Medico;

public interface IMedicoDao extends JpaRepository<Medico, Long> {
    
    @Query(value = "SELECT persona.*, empleado.*, medico.* \n"
        + "FROM \n"
        + "nucleo.persona JOIN rrhh.empleado USING (idpersona) \n"
        + "join rrhh.medico using(idpersona) \n"
        + "WHERE nombres like '%' || replace(?1, '*', '%')  || '%' \n"  
        + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n" 
        + "or segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
        + "or extension like '%' || replace(?1, '*', '%') \n"
        + "order by (primer_apellido, segundo_apellido, nombres)",
    countQuery =  "SELECT count(*) \n"
        + "FROM  \n"
        + "nucleo.persona JOIN rrhh.empleado USING (idpersona) \n"
        + "join rrhh.medico using(idpersona) \n"
        + "WHERE nombres like '%' || replace(?1, '*', '%')  || '%' \n"    
        + "or primer_apellido like '%' || replace(?1, '*', '%') || '%' \n"  
        + "or segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
        + "or extension like '%' || replace(?1, '*', '%')",
    nativeQuery = true)
    Page<Medico> findEmpleadoMedico(String nombre, Pageable pageable);
}
