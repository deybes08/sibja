package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Curso;

import java.util.List;

public interface ICursoDao extends JpaRepository<Curso, Long> {
    
    @Query(value = "select * \n" 
    +"from rrhh.curso join rrhh.file_personal using(id_file_personal) \n" 
    +"where (replace(upper(curso.tematica), ' ', '')) like concat('%',replace(replace(upper(:tematica),' ',''), '*', '%'), '%') \n" 
    +"and id_file_personal=:idFilePersonal",    
    countQuery = "select count(*) \n" 
    +"from rrhh.curso join rrhh.file_personal using(id_file_personal) \n"
    +"where (replace(upper(curso.tematica), ' ', '')) like concat('%',replace(replace(upper(:tematica),' ',''), '*', '%'), '%') \n"
    +"and id_file_personal=:idFilePersonal",nativeQuery = true)
    Page<Curso> findByCursoAndFilePersonal(String tematica, Long idFilePersonal, Pageable pageable);

    @Query(value = "select c.*, fp.idpersona from rrhh.curso c\n" +
            "inner join rrhh.file_personal fp on fp.id_file_personal = c.id_file_personal\n" +
            "where fp.idpersona = :idPersona and c.ruta_respaldo is not null order by c.fecha_realizada desc", nativeQuery = true)
    List<Curso> findByIdPersona(Long idPersona);
}
