package bo.gob.bja.bancarizacion.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservadosDTO;

public interface IControlesObservadosDTODao extends JpaRepository<ControlesObservadosDTO, Long>{

    @Query(value = "select obs.codigoTransferencia,  obs.IdTitular, obs.CodigoControl, obs.Monto, obs.IdActivacion, act.FechaSolicitud, obs.observacion, obs.Descripcion\n"
    		+ "from (\n"
    		+ "	select 	max(ab.codigoTransferencia) as codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto,  max(ab.IdActivacion)  as IdActivacion,  max(obs.observacion) as observacion, max(obs.Descripcion) as Descripcion\n"
    		+ "	from BDRetornoSintesis.dbo.observacion obs\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on obs.num_cuenta  = cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=obs.IdActivacion\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	where  ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000' and\n"
    		+ "	ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular 	and activar = 'si' and IdActivacion = ab.IdActivacion )\n"
    		+ "	and isnull(ab.CodigoUnico,'') != ''\n"
    		+ "	and isnull(ab.CodigoBeneficiario,'') != ''		\n"
    		+ "	group by ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto		\n"
    		+ "	union	\n"
    		+ "	select max(ab.CodigoTransferencia) as codigoTransferencia,max(ab.IdTitular) as IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, MAX(ab.IdActivacion) as idactivacion, max(ab.observacion) as observacion, ' ' as Descripcion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	where ab.activar = 'NO' and ab.observacion != '000'\n"
    		+ "	and ab.CodigoTransferencia = 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists ( select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular and IdActivacion = ab.IdActivacion ) \n"
    		+ "	and ab.IdControl not in( select ab.IdControl from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	where ab.activar = 'SI' and ab.observacion = '000' and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular 	and activar = 'si' and IdActivacion = ab.IdActivacion ) \n"
    		+ "	) group by ab.IdControl,ab.CodigoControl, ab.monto 	\n"
    		+ ") obs\n"
    		+ "inner join ( select  a.IdActivacion, a.FechaSolicitud from BJAEnlaceSintesis.dbo.Activacion a where IdActivacion>0  and not FechaSolicitud is null and a.tipo='Abono' group by a.IdActivacion,a.FechaSolicitud ) \n"
    		+ "act on act.IdActivacion=obs.idactivacion	" ,nativeQuery = true)
    List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad);
}
