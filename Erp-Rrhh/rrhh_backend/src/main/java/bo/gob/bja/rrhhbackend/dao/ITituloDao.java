package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Titulo;

import java.util.List;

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

    @Query(value = "select t.*, fp.idpersona from rrhh.titulo t\n" +
            "inner join rrhh.file_personal fp on fp.id_file_personal = t.id_file_personal\n" +
            "where fp.idpersona = :idPersona and pdf is not null order by t.fechaobtenida desc", nativeQuery = true)
    List<Titulo> findByIdPersona(Long idPersona);
}
