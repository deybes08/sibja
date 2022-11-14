package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.ExperienciaLaboral;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IExperienciaLaboralDao extends JpaRepository<ExperienciaLaboral, Long> {

    @Query(value = "select * \n"
            +"from rrhh.experiencia_laboral join rrhh.file_personal using(id_file_personal) \n"
            +"where (replace(upper(experiencia_laboral.nombre_cargo), ' ', '')) like concat('%',replace(replace(upper(:nombre_cargo),' ',''), '*', '%'), '%') \n"
            +"and id_file_personal=:idFilePersonal \n" +
            "order by rrhh.experiencia_laboral.fecha_inicio desc",
            countQuery = "select count(*) \n"
                    +"from rrhh.experiencia_laboral join rrhh.file_personal using(id_file_personal) \n"
                    +"where (replace(upper(experiencia_laboral.nombre_cargo), ' ', '')) like concat('%',replace(replace(upper(:nombre_cargo),' ',''), '*', '%'), '%') \n"
                    +"and id_file_personal=:idFilePersonal",nativeQuery = true)
    Page<ExperienciaLaboral> findByExperienciaLaboralAndFilePersonal(String nombre_cargo, Long idFilePersonal, Pageable pageable);

    @Query(value = "select el.*, fp.idpersona from rrhh.experiencia_laboral el\n" +
            "inner join rrhh.file_personal fp on fp.id_file_personal = el.id_file_personal\n" +
            "where fp.idpersona = :idPersona and el.ruta_respaldo is not null order by el.fecha_inicio desc;", nativeQuery = true)
    List<ExperienciaLaboral> findByIdPersona(Long idPersona);
}
