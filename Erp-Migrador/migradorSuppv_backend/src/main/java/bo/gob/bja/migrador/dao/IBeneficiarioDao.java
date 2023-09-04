package bo.gob.bja.migrador.dao;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.migrador.entities.Beneficiario;

public interface IBeneficiarioDao extends JpaRepository<Beneficiario, Long> {

    @Query(value = "select * \n"
            + "from nucleo.persona p \n"
            + "inner join nucleo_bono.beneficiario b on p.idpersona = b.idpersona \n"
            + "where concat(p.nro_documento,  p.complemento) = :nroDocumento \n"
            + "and fecha_nacimiento = :fechaNacimiento", nativeQuery = true)
    List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);
}
