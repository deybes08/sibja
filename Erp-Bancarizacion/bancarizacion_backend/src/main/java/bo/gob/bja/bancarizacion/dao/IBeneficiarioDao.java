package bo.gob.bja.bancarizacion.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entities.Beneficiario;

public interface IBeneficiarioDao  extends JpaRepository<Beneficiario, Long>{

    @Query(value = "select * \n"
    		+ "from bancarizacion.beneficiario \n"
    		+ "where verificado  = :verificado and observado=false and trim(departamento) like CONCAT('%',replace(:departamento, '*', '%'),'%') and concat(nombrecompleto ,'%', documentoidentidad) like CONCAT('%',replace(:busqueda, '*', '%'),'%') and trim(departamento) in (select d.descripcion from seguridad.usuariodepartamento  ud join nucleo.departamento d using(id_departamento) where ud.idusuario = :idusuario) ", nativeQuery = true)
    Page<Beneficiario> findAllBeneficiarios(Pageable pageable, String busqueda, Boolean verificado, String departamento, Long idusuario);
    
    Beneficiario findByIdAndCodigoUnico(Long id,Long codigoUnico);
    
    @Query(value = "select * \n"
    		+ "from bancarizacion.beneficiario \n"
    		+ "where observacion is not null and concat(nombrecompleto ,'%', documentoidentidad) like CONCAT('%',replace(:busqueda, '*', '%'),'%')  ", nativeQuery = true)
    Page<Beneficiario> findAllBeneficiariosObservados(Pageable pageable, String busqueda); 
    
    @Query(value = "select * \n"
    + "from bancarizacion.beneficiario b \n" 
    + "where b.documentoidentidad = :nroDocumento", nativeQuery = true)
    Beneficiario findBeneficiaria(String nroDocumento); 
}
