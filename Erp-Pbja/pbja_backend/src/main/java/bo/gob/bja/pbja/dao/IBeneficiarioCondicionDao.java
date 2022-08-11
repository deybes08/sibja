package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.entities.BeneficiarioCondicion;

public interface IBeneficiarioCondicionDao extends JpaRepository<BeneficiarioCondicion, Long>{
    
    @Query(value = "select * \n"
    + "from nucleo_bono.beneficiario_condicion bc inner join nucleo_bono.beneficiario b \n"
    + "on bc.idpersona = b.idpersona \n"
    + "where b.idpersona = :idpersona", nativeQuery = true)
    BeneficiarioCondicion devBeneficiarioCondicionIdpersona(Long idpersona);
}
