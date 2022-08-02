package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTOMes;

public interface IActivacionPagosDTOMesDao extends JpaRepository<ActivacionPagosDTOMes, String> {

	@Query(value = "select datename(month,FechaMigracion) as mes, month(FechaMigracion) as nrmes, \n"
			+ "	sum(coalesce(acti.CIS_M,0)) as CIS_M, sum(coalesce(acti.CPN_M,0)) as CPN_M,sum(coalesce(acti.CPP_M,0)) as CPP_M,sum(coalesce(acti.Monto,0)) as Monto,\n"
			+ "	sum(coalesce(acti.CIS_C,0)) as CIS_C, sum(coalesce(acti.CPN_C,0)) as CPN_C,sum(coalesce(acti.CPP_C,0)) as CPP_C,sum(coalesce(acti.Cantidad,0)) as Cantidad\n"
			+ "from (\n"
			+ "	SELECT act.FechaMigracion,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then sum(ab.Monto) else 0 end as [CIS_M],\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then sum(ab.Monto) else 0 end as [CPN_M] ,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then sum(ab.Monto) else 0 end as [CPP_M],\n"
			+ "	sum(ab.Monto) as Monto,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "	count(*) as Cantidad\n"
			+ "	FROM (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act\n"
			+ "			where act.Gestion='2022'and tipo='sintesis') act  	\n"
			+ "	inner join BJAEnlaceSintesis.dbo.R_activacion_15022022 ab on ab.IdActivacion=act.IdActivacion\n"
			+ "	inner join BJACENTRAL.dbo.Municipios mun on mun.Codigo=ab.CodigoMun and mun.EstadoRegistro!=2\n"
			+ "	inner join BJACENTRAL.dbo.Provincias pro on pro.Id =mun.IdProvincia and pro.EstadoRegistro!=2\n"
			+ "	inner join BJACENTRAL.dbo.Departamentos dep on dep.id=pro.Iddepartamento and dep.EstadoRegistro!=2\n"
			+ "	\n"
			+ "	where ab.Tipo='madre'\n"
			+ "	and act.FechaMigracion between :fechaInicio  and :fechaFin \n"
			+ "	and cast(dep.Id as varchar) like concat('%',:depto,'%')\n"
			+ "	GROUP BY act.FechaMigracion, ab.CodigoControl	\n"
			+ "union all\n"
			+ "	SELECT act.FechaMigracion,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then sum(ab.Monto) else 0 end as [CIS_M],\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then sum(ab.Monto) else 0 end as [CPN_M] ,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then sum(ab.Monto) else 0 end as [CPP_M],\n"
			+ "	sum(ab.Monto) as Monto,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CIS' then count(1) else 0 end as [CIS_C],\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPN' then count(1) else 0 end as [CPN_C] ,\n"
			+ "	case when SUBSTRING(ab.CodigoControl,1,3)='CPP' then count(1) else 0 end as [CPP_C],\n"
			+ "	count(*) as Cantidad\n"
			+ "	FROM (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act\n"
			+ "			where act.Gestion='2022'and tipo='sintesis') act  	\n"
			+ "	inner join BJAEnlaceSintesis.dbo.R_activacion_15022022 ab on ab.IdActivacion=act.IdActivacion\n"
			+ "	inner join BJACENTRAL.dbo.Municipios mun on mun.Codigo=ab.CodigoMun and mun.EstadoRegistro!=2\n"
			+ "	inner join BJACENTRAL.dbo.Provincias pro on pro.Id =mun.IdProvincia and pro.EstadoRegistro!=2\n"
			+ "	inner join BJACENTRAL.dbo.Departamentos dep on dep.id=pro.Iddepartamento and dep.EstadoRegistro!=2\n"
			+ "/*p*/ \n"
			+ "	where ab.Tipo='menor'\n"
			+ "  	and act.FechaMigracion between :fechaInicio  and :fechaFin \n"
			+ "	and cast(dep.Id as varchar) like concat('%',:depto,'%') \n"
			+ "	GROUP BY act.FechaMigracion, ab.CodigoControl\n"
			+ ") acti \n"
			+ "group by datename(month,acti.FechaMigracion),month(acti.FechaMigracion)\n"
			+ "	order by month(acti.FechaMigracion)\n", nativeQuery = true)
	List<ActivacionPagosDTOMes> listActivacionMesSintesis(Date fechaInicio, Date fechaFin, String depto);

}
