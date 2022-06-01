package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTO;

public interface IActivacionPagosDTODao extends JpaRepository<ActivacionPagosDTO, Long> {

	@Query(value = "select Fecha,\n"
			+ "          sum(coalesce(pago.CIS_M,0)) as CIS_M, sum(coalesce(pago.CPN_M,0)) as CPN_M,sum(coalesce(pago.CPP_M,0)) as CPP_M,sum(coalesce(pago.Monto,0)) as Monto,\n"
			+ "		  sum(coalesce(pago.CIS_C,0)) as CIS_C, sum(coalesce(pago.CPN_C,0)) as CPN_C,sum(coalesce(pago.CPP_C,0)) as CPP_C,sum(coalesce(pago.Cantidad,0)) as Cantidad\n"
			+ "from \n" + "(  select  CAST(Datediff(s, '1970-01-01', bp.[Fecha de Pago]) AS BIGINT) as Fecha, \n"
			+ "               case when SUBSTRING(bp.[Codigo de Control],1,3)='CIS' then sum(bp.Monto) else 0 end as [CIS_M],\n"
			+ "			   case when SUBSTRING(bp.[Codigo de Control],1,3)='CPN' then sum(bp.Monto) else 0 end as [CPN_M] ,\n"
			+ "			   case when SUBSTRING(bp.[Codigo de Control],1,3)='CPP' then sum(bp.Monto) else 0 end as [CPP_M],\n"
			+ "			   sum(bp.Monto) as Monto  \n"
			+ "				,case when SUBSTRING(bp.[Codigo de Control],1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "				count(*) as Cantidad\n" + "	from BDRetornoSintesis..BDBJAPagos bp\n"
			+ "	inner join [BJAEnlaceSintesis]..[vActivaciones] a on a.CodigoTransferencia=bp.[Codigo Transferencia]\n"
			+ "	inner join BJACENTRAL..ControlMadres cm on cm.id= a.IdControl\n"
			+ "	where bp.[Fecha de Pago] between :fechaInicio  and :fechaFin \n" + "		 and a.Tipo='madre'\n"
			+ "	group by bp.[Fecha de Pago],bp.[Codigo de Control]\n" + "\n" + "	UNION ALL \n"
			+ "	select  CAST(Datediff(s, '1970-01-01', bp.[Fecha de Pago]) AS BIGINT) as Fecha, \n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CIS' then sum(bp.Monto) else 0 end as [CIS_M],\n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CPN' then sum(bp.Monto) else 0 end as [CPN_M] ,\n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CPP' then sum(bp.Monto) else 0 end as [CPP_M],\n"
			+ "				sum(bp.Monto) as Monto  \n"
			+ "				,case when SUBSTRING(bp.[Codigo de Control],1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "				case when SUBSTRING(bp.[Codigo de Control],1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "				count(*) as Cantidad\n" + "	from BDRetornoSintesis..BDBJAPagos bp\n"
			+ "	inner join [BJAEnlaceSintesis]..[vActivaciones] a on a.CodigoTransferencia=bp.[Codigo Transferencia]\n"
			+ "	inner join BJACENTRAL..ControlMenores cm on cm.id= a.IdControl\n"
			+ "	where bp.[Fecha de Pago] between :fechaInicio  and :fechaFin \n" + "		and a.Tipo='menor'\n"
			+ "	group by bp.[Fecha de Pago],bp.[Codigo de Control]\n" + " ) pago\n"
			+ " GROUP BY Fecha", nativeQuery = true)
	List<ActivacionPagosDTO> listPagosSintesis(Date fechaInicio, Date fechaFin);

	@Query(value = "select Fecha,\n"
			+ "          sum(coalesce(acti.CIS_M,0)) as CIS_M, sum(coalesce(acti.CPN_M,0)) as CPN_M,sum(coalesce(acti.CPP_M,0)) as CPP_M,sum(coalesce(acti.Monto,0)) as Monto,\n"
			+ "		  sum(coalesce(acti.CIS_C,0)) as CIS_C, sum(coalesce(acti.CPN_C,0)) as CPN_C,sum(coalesce(acti.CPP_C,0)) as CPP_C,sum(coalesce(acti.Cantidad,0)) as Cantidad\n"
			+ "  from (\n" + "	SELECT CAST(Datediff(s, '1970-01-01', act.FechaMigracion) AS BIGINT) as Fecha\n"
			+ "    ,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then sum(ab.Monto) else 0 end as [CIS_M],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then sum(ab.Monto) else 0 end as [CPN_M] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then sum(ab.Monto) else 0 end as [CPP_M],\n"
			+ "				sum(ab.Monto) as Monto\n"
			+ "	,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "				count(*) as Cantidad\n" + "	FROM  BJAEnlaceSintesis.dbo.[ActivacionBeneficios] ab \n"
			+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on at.IdTitular = ab.IdTitular and ab.IdActivacion=at.IdActivacion and at.activar = 'si'\n"
			+ "	inner join BJACENTRAL..ControlMadres cm on cm.id= ab.IdControl\n"
			+ "	inner join (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act \n"
			+ "	    where act.Gestion=year(:fechaInicio) and act.tipo='Sintesis' ) act on act.idactivacion=ab.idactivacion\n"
			+ "	where ab.Tipo='madre'\n" + "		  and ab.activar='si' and ab.observacion='000'\n"
			+ "		  and isnull(ab.[CodigoUnico],'') != ''\n"
			+ "		  and isnull(ab.CodigoBeneficiario,'') != ''		\n" + "		  and ab.CodigoTransferencia>0\n"
			+ "	      and act.FechaMigracion between :fechaInicio  and :fechaFin  \n"
			+ "	GROUP BY act.FechaMigracion,ab.CodigoControl\n" + "	union all \n"
			+ "	SELECT CAST(Datediff(s, '1970-01-01', act.FechaMigracion) AS BIGINT) as Fecha\n"
			+ "    ,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then sum(ab.Monto) else 0 end as [CIS_M],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then sum(ab.Monto) else 0 end as [CPN_M] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then sum(ab.Monto) else 0 end as [CPP_M],\n"
			+ "				sum(ab.Monto) as Monto\n"
			+ "	,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "				count(*) as Cantidad\n" + "	FROM  BJAEnlaceSintesis.dbo.[ActivacionBeneficios] ab \n"
			+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on at.IdTitular = ab.IdTitular and ab.IdActivacion=at.IdActivacion and at.activar = 'si'\n"
			+ "	inner join BJACENTRAL..ControlMenores cm on cm.id= ab.IdControl\n"
			+ "	inner join (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act \n"
			+ "	    where act.Gestion=year(:fechaInicio) and act.tipo='Sintesis' ) act on act.idactivacion=ab.idactivacion\n"
			+ "	where ab.Tipo='menor'\n" + "		  and ab.activar='si' and ab.observacion='000'\n"
			+ "		  and isnull(ab.[CodigoUnico],'') != ''\n"
			+ "		  and isnull(ab.CodigoBeneficiario,'') != ''		\n" + "		  and ab.CodigoTransferencia>0\n"
			+ "	      and act.FechaMigracion between :fechaInicio  and :fechaFin \n"
			+ "	GROUP BY act.FechaMigracion,ab.CodigoControl\n" + "	) acti \n" + "	group by Fecha", nativeQuery = true)
	List<ActivacionPagosDTO> listActivacionSintesis(Date fechaInicio, Date fechaFin);
}
