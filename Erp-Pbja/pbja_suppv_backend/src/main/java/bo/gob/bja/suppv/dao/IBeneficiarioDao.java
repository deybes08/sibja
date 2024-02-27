package bo.gob.bja.suppv.dao;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.Beneficiario;

public interface IBeneficiarioDao extends JpaRepository<Beneficiario, Long> {

    @Query(value = "select * \n"
            + "from nucleo.persona p \n"
            + "inner join nucleo_bono.beneficiario b on p.idpersona = b.idpersona \n"
            + "where concat(replace(p.nro_documento, '-', ''),  p.complemento) = replace(:nroDocumento, '-', '') \n"
            + "and fecha_nacimiento = :fechaNacimiento", nativeQuery = true)
    List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);
     
    @Query(value = "select case when p.complemento is NULL or p.complemento =''\n" 
                    + "then p.nro_documento else concat(p.nro_documento,'-', p.complemento) \n" 
                    + "end as ci\n" 
                    + "from nucleo.persona p \n" 
                    + "inner join nucleo_bono.beneficiario b on p.idpersona = b.idpersona \n" 
                    + "where  p.idpersona = :idPersona", nativeQuery = true)
    String findByIdPersona(Long idPersona);



}
