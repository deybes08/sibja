package bo.gob.bja.suppv22.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.Titular;

public interface ITitularDao extends JpaRepository<Titular, Long>{
    
    @Query(
    value = "select t.* from nucleo.persona a inner join nucleo_bono.beneficiario b \n" 
    + "on a.idpersona = b.idpersona inner join nucleo_bono.titular t \n" 
    + "on b.idpersona = t.idpersona \n" 
    + "WHERE a.nombres like '%' || replace(?1, '*', '%')  || '%' \n"
    + "or a.primer_apellido like '%' || replace(?1, '*', '%') || '%' \n"
    + "or a.segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
    + "order by (a.primer_apellido, a.segundo_apellido, a.nombres)", 
    countQuery = "SELECT COUNT(*) from nucleo.persona a inner join nucleo_bono.beneficiario b \n" 
    + "on a.idpersona = b.idpersona inner join nucleo_bono.titular t \n" 
    + "on b.idpersona = t.idpersona \n" 
    + "WHERE a.nombres like '%' || replace(?1, '*', '%')  || '%' \n" 
    + "or a.primer_apellido like '%' || replace(?1, '*', '%') || '%' \n" 
    + "or a.segundo_apellido like '%' || replace(?1, '*', '%') || '%'", 
    nativeQuery = true)
    Page<Titular> findAllTitularesWithPagination(String descripcion, Pageable pageable);

    @Query(value = "select * \n"
            + "from nucleo.persona p \n"
            + "inner join nucleo_bono.beneficiario b on p.idpersona = b.idpersona \n"
            + "inner join nucleo_bono.titular t on b.idpersona  = t.idpersona  \n"
            + "where concat(p.nro_documento, p.complemento) = :nroDocumento \n"
            + "and fecha_nacimiento = :fechaNacimiento", nativeQuery = true)
    List<Titular> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);
}
