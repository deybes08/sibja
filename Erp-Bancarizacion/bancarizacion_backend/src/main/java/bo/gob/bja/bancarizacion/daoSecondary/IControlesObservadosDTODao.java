package bo.gob.bja.bancarizacion.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservadosDTO;

public interface IControlesObservadosDTODao extends JpaRepository<ControlesObservadosDTO, Long>{

    @Query(value = " select ab.codigoTransferencia, obs.Beneficio as CodigoControl, obs.Beneficiario_a as Beneficiario, a.IdActivacion, a.FechaSolicitud  as fecha, obs.Importe as Monto, obs.observacion, obs.Descripcion  \n"
    		+ "from BDRetornoSintesis.dbo.observacion obs\n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on obs.num_cuenta =  cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=obs.IdActivacion\n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico=ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = obs.IdActivacion \n"
    		+ "where ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000' \n"
    		+ "	and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad \n"
    		+ "order by a.IdActivacion ASC" ,nativeQuery = true)
    List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad);
}
