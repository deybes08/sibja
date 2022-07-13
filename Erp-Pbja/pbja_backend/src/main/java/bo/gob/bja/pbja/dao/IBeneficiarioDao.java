package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.BeneficiarioBancarizacion;

public interface IBeneficiarioDao extends JpaRepository<BeneficiarioBancarizacion, Long> {

    @Query(value = "select * \n"
            + "from bancarizacion.beneficiario \n"
            + "where verificado  = :verificado and observado=false and departamento like CONCAT('%',replace(:departamento, '*', '%'),'%') and concat(nombrecompleto ,'%', documentoidentidad) like CONCAT('%',replace(:busqueda, '*', '%'),'%')  ", nativeQuery = true)
    Page<BeneficiarioBancarizacion> findAllBeneficiarios(Pageable pageable, String busqueda, Boolean verificado,
            String departamento);

    BeneficiarioBancarizacion findByIdAndCodigoUnico(Long id, Long codigoUnico);

    @Query(value = "select * \n"
            + "from bancarizacion.beneficiario \n"
            + "where observacion is not null and concat(nombrecompleto ,'%', documentoidentidad) like CONCAT('%',replace(:busqueda, '*', '%'),'%')  ", nativeQuery = true)
    Page<BeneficiarioBancarizacion> findAllBeneficiariosObservados(Pageable pageable, String busqueda);
}
