package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ControlesBeneficiarioDTO;

public interface IControlesBeneficiarioDTODao  extends JpaRepository<ControlesBeneficiarioDTO, Long>{

    @Query(value = "WITH activados (codigoTransferencia, IdTitular, IdControl, CodigoControl, Monto, FechaSolicitud, IdActivacion)  AS \n"
    		+ " (\n"
    		+ " 	select cont.CodigoTransferencia, cont.IdTitular, cont.IdControl, cont.CodigoControl, cont.Monto, act.FechaSolicitud, act.IdActivacion \n"
    		+ "	from ( select max(ab.CodigoTransferencia) as codigoTransferencia,max(ab.IdTitular) as IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, MAX(ab.IdActivacion) as idactivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	where ab.activar = 'SI' and ab.observacion = '000'\n"
    		+ "	and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular\n"
    		+ "		and activar = 'si' and IdActivacion = ab.IdActivacion ) \n"
    		+ "	group by ab.IdControl,ab.CodigoControl, ab.monto ) cont\n"
    		+ "	inner join ( select  a.IdActivacion, a.FechaSolicitud from BJAEnlaceSintesis.dbo.Activacion a\n"
    		+ "	where IdActivacion>0  and not FechaSolicitud is null\n"
    		+ "	group by a.IdActivacion,a.FechaSolicitud ) act on act.IdActivacion=cont.idactivacion\n"
    		+ "),\n"
    		+ "pagodos (codigoTransferencia, IdTitular, IdControl, CodigoControl, Monto, FechaPago, IdActivacion) as \n"
    		+ "(\n"
    		+ "	select 	ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, convert(date,bdp.[Fecha de Pago]) as FechaPago, ab.IdActivacion \n"
    		+ "	from BDRetornoSintesis.dbo.BDBJAPagos bdp\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico= bdp.[Codigo Unico] and ab.CodigoTransferencia=bdp.[Codigo Transferencia] \n"
    		+ "	where  ab.activar = 'SI' and ab.observacion = '000' and\n"
    		+ "	ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular\n"
    		+ "		and activar = 'si' and IdActivacion = ab.IdActivacion )\n"
    		+ "	and isnull(ab.CodigoUnico,'') != ''\n"
    		+ "	and isnull(ab.CodigoBeneficiario,'') != ''	\n"
    		+ "	group by ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, bdp.[Fecha de Pago], ab.IdActivacion \n"
    		+ "	union \n"
    		+ "	select 	ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, convert(date,mta.FechaPago) as FechaPago, ab.IdActivacion \n"
    		+ "	from BDRetornoSintesis.dbo.MontosTotalesAbonados mta\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on mta.cuenta = cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=mta.IdActivacion\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	where  ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000' and\n"
    		+ "	ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular\n"
    		+ "		and activar = 'si' and IdActivacion = ab.IdActivacion )\n"
    		+ "	and isnull(ab.CodigoUnico,'') != ''\n"
    		+ "	and isnull(ab.CodigoBeneficiario,'') != ''	\n"
    		+ "	group by ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, mta.FechaPago, ab.IdActivacion \n"
    		+ ")\n"
    		+ "select act.codigoTransferencia, act.IdTitular, act.IdControl, act.CodigoControl, act.Monto, act.FechaSolicitud, pag.FechaPago, act.IdActivacion\n"
    		+ "from activados act\n"
    		+ "left join pagodos pag on act.codigoTransferencia = pag.codigoTransferencia\n"
    		+ "order by act.IdControl",nativeQuery = true)
    List<ControlesBeneficiarioDTO> findAllControlesActivadosPagadosAbono(Long idcorresponsabilidad);
}
