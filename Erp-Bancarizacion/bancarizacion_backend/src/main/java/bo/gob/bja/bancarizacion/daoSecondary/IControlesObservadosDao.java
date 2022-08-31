package bo.gob.bja.bancarizacion.daoSecondary;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservados;

public interface IControlesObservadosDao extends JpaRepository<ControlesObservados, Long>{

    @Query(value = " select ab.codigoTransferencia, obs.Beneficio as CodigoControl, obs.Beneficiario_a as Beneficiario, a.IdActivacion, a.FechaSolicitud  as fecha, obs.Importe as Monto, obs.observacion, obs.Descripcion  \n"
    		+ "from BDRetornoSintesis.dbo.observacion obs\n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on obs.num_cuenta =  cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=obs.IdActivacion\n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico=ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = obs.IdActivacion \n"
    		+ "where ati.DocumentoIdentidad= :busqueda \n"
    		+ "order by a.IdActivacion ASC" ,
    		countQuery = " select count(ab.codigoTransferencia)\n"
    	    		+ "from BDRetornoSintesis.dbo.observacion obs\n"
    	    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on obs.num_cuenta =  cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=obs.IdActivacion\n"
    	    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico=ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    	    		+ "inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = obs.IdActivacion \n"
    	    		+ "where ati.DocumentoIdentidad= :busqueda ",
    		nativeQuery = true)
    Page<ControlesObservados> findAllControlesObservadosAbono(Pageable pageable, String busqueda);
}
