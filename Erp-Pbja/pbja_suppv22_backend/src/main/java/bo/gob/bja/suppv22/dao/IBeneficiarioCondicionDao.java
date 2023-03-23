package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.BeneficiarioCondicion;

public interface IBeneficiarioCondicionDao extends JpaRepository<BeneficiarioCondicion, Long>{
    
    @Query(value = "select * \n"
    + "from nucleo_bono.beneficiario_condicion bc inner join nucleo_bono.beneficiario b \n"
    + "on bc.idpersona = b.idpersona inner join nucleo_bono.tipo_beneficiario tb \n"
    + "on bc.id_tipo_beneficario = tb.id_parametrica inner join rrhh.parametricas p \n"
    + "on tb.id_parametrica = p.id_parametrica \n"
    + "where b.idpersona = :idpersona and p.descripcion = :tipo", nativeQuery = true)
    BeneficiarioCondicion devBeneficiarioCondicionIdpersona(Long idpersona, String tipo);
}
