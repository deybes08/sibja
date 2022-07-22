package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTOMes;

public interface IActivacionPagosDTOMesDao extends JpaRepository<ActivacionPagosDTOMes, String> {

	@Query(value = "select datename(month,FechaMigracion) as mes, month(FechaMigracion) as nrmes, \n"
			+ "          sum(coalesce(acti.CIS_M,0)) as CIS_M, sum(coalesce(acti.CPN_M,0)) as CPN_M,sum(coalesce(acti.CPP_M,0)) as CPP_M,sum(coalesce(acti.Monto,0)) as Monto,\n"
			+ "		  sum(coalesce(acti.CIS_C,0)) as CIS_C, sum(coalesce(acti.CPN_C,0)) as CPN_C,sum(coalesce(acti.CPP_C,0)) as CPP_C,sum(coalesce(acti.Cantidad,0)) as Cantidad\n"
			+ "  from (\n"
			+ "	SELECT act.FechaMigracion\n"
			+ "    ,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then sum(ab.Monto) else 0 end as [CIS_M],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then sum(ab.Monto) else 0 end as [CPN_M] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then sum(ab.Monto) else 0 end as [CPP_M],\n"
			+ "				sum(ab.Monto) as Monto\n"
			+ "	,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "				count(*) as Cantidad\n"
			+ "	FROM  BJAEnlaceSintesis.dbo.[ActivacionBeneficios] ab \n"
			+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on at.IdTitular = ab.IdTitular and ab.IdActivacion=at.IdActivacion and at.activar = 'si'\n"
			+ "	inner join BJACENTRAL..ControlMadres cm on cm.id= ab.IdControl\n"
			+ "	inner join (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act \n"
			+ "	    where act.Gestion=year(:fechaInicio) and act.tipo='Sintesis' ) act on act.idactivacion=ab.idactivacion\n"
			+ "/*p*/ \n"
			+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = cm.IdEstablecimientoSalud \n"
			+ "inner join BJACENTRAL.dbo.RedesSalud rs on rs.id = es.IdRedSalud	\n"
			+ "/*p*/ \n"
			+ "	where ab.Tipo='madre'\n"
			+ "		  and ab.activar='si' and ab.observacion='000'\n"
			+ "		  and isnull(ab.[CodigoUnico],'') != ''\n"
			+ "		  and isnull(ab.CodigoBeneficiario,'') != ''		\n"
			+ "		  and ab.CodigoTransferencia>0\n"
			+ "	      and act.FechaMigracion between :fechaInicio  and :fechaFin \n"
			+ "and cast(rs.IdDepartamento as varchar) like concat('%',:depto,'%') \n"
			+ "	GROUP BY act.FechaMigracion, ab.CodigoControl	\n"
			+ "	union all \n"
			+ "	SELECT act.FechaMigracion\n"
			+ "    ,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then sum(ab.Monto) else 0 end as [CIS_M],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then sum(ab.Monto) else 0 end as [CPN_M] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then sum(ab.Monto) else 0 end as [CPP_M],\n"
			+ "				sum(ab.Monto) as Monto\n"
			+ "	,case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "				case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "				count(*) as Cantidad\n"
			+ "	FROM  BJAEnlaceSintesis.dbo.[ActivacionBeneficios] ab \n"
			+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on at.IdTitular = ab.IdTitular and ab.IdActivacion=at.IdActivacion and at.activar = 'si'\n"
			+ "	inner join BJACENTRAL..ControlMenores cm on cm.id= ab.IdControl\n"
			+ "	inner join (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act \n"
			+ "	    where act.Gestion=year(:fechaInicio) and act.tipo='Sintesis' ) act on act.idactivacion=ab.idactivacion\n"
			+ "/*p*/ \n"
			+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = cm.IdEstablecimientoSalud \n"
			+ "inner join BJACENTRAL.dbo.RedesSalud rs on rs.id = es.IdRedSalud	\n"
			+ "/*p*/ \n"
			+ "	where ab.Tipo='menor'\n"
			+ "		  and ab.activar='si' and ab.observacion='000'\n"
			+ "		  and isnull(ab.[CodigoUnico],'') != ''\n"
			+ "		  and isnull(ab.CodigoBeneficiario,'') != ''		\n"
			+ "		  and ab.CodigoTransferencia>0\n"
			+ "	      and act.FechaMigracion between :fechaInicio  and :fechaFin \n"
			+ "and cast(rs.IdDepartamento as varchar) like concat('%',:depto,'%') \n"
			+ "	GROUP BY act.FechaMigracion, ab.CodigoControl\n"
			+ "	) acti \n"
			+ "	group by datename(month,acti.FechaMigracion),month(acti.FechaMigracion)\n"
			+ "		order by month(acti.FechaMigracion)", nativeQuery = true)
	List<ActivacionPagosDTOMes> listActivacionMesSintesis(Date fechaInicio, Date fechaFin, String depto);

}
