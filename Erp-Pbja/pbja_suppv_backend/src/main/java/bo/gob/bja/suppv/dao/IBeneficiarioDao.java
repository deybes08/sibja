package bo.gob.bja.suppv.dao;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.Beneficiario;

public interface IBeneficiarioDao extends JpaRepository<Beneficiario, Long> {

        @Query(value = "select *\r\n" + //
                        "from nucleo.persona np \r\n" + //
                        "inner join nucleo_bono.beneficiario b on np.idpersona = b.idpersona \r\n" + //
                        "where concat(replace(np.nro_documento, '-', ''),  np.complemento) = replace(:nroDocumento, '-', '') \r\n"
                        + //
                        "and fecha_nacimiento = :fechaNacimiento\r\n" + //
                        "           ", nativeQuery = true)
        List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);

        @Query(value = "select case when p.complemento is NULL or p.complemento =''\n"
                        + "then p.nro_documento else concat(p.nro_documento,'-', p.complemento) \n"
                        + "end as ci\n"
                        + "from nucleo.persona p \n"
                        + "inner join nucleo_bono.beneficiario b on p.idpersona = b.idpersona \n"
                        + "where  p.idpersona = :idPersona", nativeQuery = true)
        String findByIdPersona(Long idPersona);

        @Query(value = "select * \n"
                        + "from \n"
                        + "	nucleo.persona p \n"
                        + "inner join nucleo_bono.beneficiario b on \n"
                        + "	b.idpersona = p.idpersona \n"
                        + "where \n"
                        + "	concat(p.nro_documento, \n"
                        + "	p.complemento) = :nroDocumento", nativeQuery = true)
        Beneficiario findPersonaBeneficiaria(String nroDocumento);

        @Query(value = "select \n"
                        + "	* \n"
                        + "from \n"
                        + "	nucleo.persona p \n"
                        + "inner join nucleo_bono.beneficiario b on \n"
                        + "	b.idpersona = p.idpersona \n"
                        + "where \n"
                        + "	p.nro_documento = :nroDocumento \n"
                        + "	and p.complemento = :complemento \n"
                        + "	and p.fecha_nacimiento = :fechaNacimiento", nativeQuery = true)
        Beneficiario findBeneficiarioRegistrado(String nroDocumento, String complemento, LocalDate fechaNacimiento);
}
