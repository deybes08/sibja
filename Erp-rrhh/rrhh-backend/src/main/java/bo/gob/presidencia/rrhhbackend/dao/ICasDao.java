package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.rrhhbackend.entities.Cas;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;

public interface ICasDao extends JpaRepository<Cas, Long> {
  
    @Query(value = "select * \n"
    +"from rrhh.cas join rrhh.file_personal using(id_file_personal)  \n"
    +"where (replace(upper(cas.codigo), ' ', '')) like concat('%',replace(replace(upper(:codigo),' ',''), '*', '%'), '%') \n"
    +"and id_file_personal=:idFilePersonal",    
    countQuery = "select count(*) \n"
    +"from rrhh.cas join rrhh.file_personal using(id_file_personal) \n" 
    +"where (replace(upper(cas.codigo), ' ', '')) like concat('%',replace(replace(upper('asd'),' ',''), '*', '%'), '%') \n"
    +"and id_file_personal=2 ",nativeQuery = true)
    Page<Cas> findByCasAndFilePersonal(String codigo, Long idFilePersonal, Pageable pageable);

    Cas findByFilePersonalAndEstadoTrue(FilePersonal filePersonal);
}