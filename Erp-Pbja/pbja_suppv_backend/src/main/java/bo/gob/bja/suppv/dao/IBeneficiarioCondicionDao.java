package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.BeneficiarioCondicion;

public interface IBeneficiarioCondicionDao extends JpaRepository<BeneficiarioCondicion, Long> {

    @Query(value = "select \n"
            + "	bc.* \n"
            + "from \n"
            + "	nucleo_bono.beneficiario_condicion bc \n"
            + "inner join nucleo_bono.tipo_beneficiario tb on \n"
            + "	tb.id_parametrica = bc.id_tipo_beneficario \n"
            + "inner join rrhh.parametricas p on \n"
            + "	p.id_parametrica = tb.id_parametrica \n"
            + "where \n"
            + "	p.descripcion = 'GESTANTE' \n"
            + "	and bc.estado \n"
            + "	and bc.idpersona = :idPersona", nativeQuery = true)
    BeneficiarioCondicion findBeneficiarioCondicionActive(Long idPersona);
}
