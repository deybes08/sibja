package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.rrhhbackend.entities.Titulo;

public interface ITituloDao extends JpaRepository<Titulo, Long>{
    
    @Query(value = "select * \n"
    +"from rrhh.titulo join rrhh.file_personal using(id_file_personal) \n"
    +"where (replace(upper(titulo.titulo), ' ', '')) like concat('%',replace(replace(upper(:titulo),' ',''), '*', '%'), '%') \n"
    +"and id_file_personal=:idFilePersonal",    
    countQuery = "select count(*) \n"
    +"from rrhh.titulo join rrhh.file_personal using(id_file_personal) \n"
    +"where (replace(upper(titulo.titulo), ' ', '')) like concat('%',replace(replace(upper(:titulo),' ',''), '*', '%'), '%') \n"
    +"and id_file_personal=:idFilePersonal",nativeQuery = true)
    Page<Titulo> findByTituloAndFilePersonal(String titulo, Long idFilePersonal, Pageable pageable); 
}
