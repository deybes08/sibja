package bo.gob.pbja.bancarizacion.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.pbja.bancarizacion.entities.Beneficiario;

public interface IBeneficiarioDao  extends JpaRepository<Beneficiario, Long>{

    @Query(value = "select b.* \n"
    		+ "from bancarizacion.beneficiario b \n"
    		+ "where CONCAT(b.primerApellido, ' ', b.segundoApellido , ' ', b.primerNombre  , ' ', b.segundoNombre)  like CONCAT('%',replace(:busqueda, '*', '%'),'%') ", nativeQuery = true)
    Page<Beneficiario> findAllPersonasBeneficiario(Pageable pageable, String busqueda);
    
    @Query(value = "select b.*\n"
    		+ "from bancarizacion.beneficiario b \n"
    		+ "where verificado = true ", nativeQuery = true)
    Page<Beneficiario> findAllBeneficiarioVerificado(Pageable pageable);
    
    Beneficiario findByIdAndCodigoUnico(Long id,Long codigoUnico);
}
