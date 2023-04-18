package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTOMes;

public interface IActivacionPagosDTOMesDao extends JpaRepository<ActivacionPagosDTOMes, String> {

	@Query(value = "select act.mes,act.nrmes, sum([CIS_M]) as [CIS_M],sum([CPN_M]) as [CPN_M],sum([CPP_M]) as [CPP_M],sum(Monto) as Monto \n"
			+ "	,sum([CIS_C]) [CIS_C] , sum([CPN_C]) as [CPN_C] , sum([CPP_C]) as [CPP_C] ,sum(Cantidad) as cantidad\n"
			+ "	from (Select act.IdActivacion, month(act.FechaMigracion) as nrmes , datename(month,FechaMigracion) as mes from BJAEnlaceSintesis..Activacion act\n"
			+ "			where act.Gestion=year(:fechaInicio) and act.tipo='Sintesis' and act.FechaMigracion between :fechaInicio  and :fechaFin) act\n"
			+ "	inner join (\n"
			+ "	select controles.IdActivacion\n"
			+ "	, case when controles.codigo='CIS' then sum(controles.Monto) else 0 end as [CIS_M],\n"
			+ "				case when controles.codigo='CPN' then sum(controles.Monto) else 0 end as [CPN_M] ,\n"
			+ "				case when controles.codigo='CPP' then sum(controles.Monto) else 0 end as [CPP_M],\n"
			+ "				sum(controles.Monto) as Monto\n"
			+ "	,case when controles.codigo='CIS' then SUM(controles.cantidad) else 0 end as [CIS_C],\n"
			+ "				case when controles.codigo='CPN' then SUM(controles.cantidad)  else 0 end as [CPN_C] ,\n"
			+ "				case when controles.codigo='CPP' then SUM(controles.cantidad) else 0 end as [CPP_C],\n"
			+ "				sum(controles.cantidad) as Cantidad  \n"
			+ "	from \n"
			+ "	(\n"
			+ "	select ab1.IdActivacion,ab1.IdEstablecimientoSalud, coalesce(SUBSTRING(ab1.CodigoControl,1,3),'') as codigo , SUM(ab1.monto) as monto, COUNT(*) as cantidad\n"
			+ "	from BJAEnlaceSintesis.dbo.R_activacion_15022022 ab1\n"
			+ "		where ab1.Tipo='madre' \n"
			+ "    group by ab1.IdActivacion,ab1.IdEstablecimientoSalud, ab1.CodigoControl, ab1.Monto\n"
			+ "	union all\n"
			+ "	select ab1.IdActivacion,ab1.IdEstablecimientoSalud, coalesce(SUBSTRING(ab1.CodigoControl,1,3),'') as codigo , SUM(ab1.monto) as monto, COUNT(*) as cantidad\n"
			+ "	from BJAEnlaceSintesis.dbo.R_activacion_15022022 ab1\n"
			+ "	where ab1.Tipo='menor' \n"
			+ "	group by ab1.IdActivacion,ab1.IdEstablecimientoSalud, ab1.CodigoControl, ab1.Monto \n"
			+ "	) controles \n"
			+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = controles.IdEstablecimientoSalud\n"
			+ "	inner join BJACENTRAL.dbo.Municipios mun on mun.Id=es.IdMunicipio and mun.EstadoRegistro!=2\n"
			+ "	inner join BJACENTRAL.dbo.Provincias pro on pro.Id =mun.IdProvincia and pro.EstadoRegistro!=2\n"
			+ "	inner join BJACENTRAL.dbo.Departamentos dep on dep.id=pro.Iddepartamento and dep.EstadoRegistro!=2\n"
			+ "	where cast(dep.Codigo as varchar) like concat('%',:depto,'%')\n"
			+ "	group by controles.IdActivacion,controles.codigo,controles.Monto,controles.cantidad) dep on dep.IdActivacion=act.IdActivacion\n"
			+ "	group by act.mes,act.nrmes", nativeQuery = true)
	List<ActivacionPagosDTOMes> listActivacionMesSintesis(Date fechaInicio, Date fechaFin, String depto);

}
