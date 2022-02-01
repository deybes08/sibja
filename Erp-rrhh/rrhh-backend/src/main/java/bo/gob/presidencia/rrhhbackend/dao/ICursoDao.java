package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.rrhhbackend.entities.Curso;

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
}
