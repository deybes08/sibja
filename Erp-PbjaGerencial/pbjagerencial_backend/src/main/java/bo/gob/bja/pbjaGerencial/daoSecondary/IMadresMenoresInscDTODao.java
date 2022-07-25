package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.MadresMenoresInscDTO;

public interface IMadresMenoresInscDTODao extends JpaRepository<MadresMenoresInscDTO, Integer>{

	@Query(value = "with madres (gestion , totalInscritos)  AS  \n"
			+ "(\n"
			+ "  select year(cma.FechaControlReal) as gestion, count(corm.Id) as totalInscritos		\n"
			+ "	from BJACENTRAL..Madres mad \n"
			+ "	inner join BJACENTRAL..CorresponsabilidadMadres corm on mad.Id = corm.IdMadre\n"
			+ "	inner join BJACENTRAL..ControlMadres cma on corm.Id = cma.IdCorresponsabilidadMadre and corm.IdMadre=cma.IdMadre	\n"
			+ "	/*p*/ \n"
			+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = cma.IdEstablecimientoSalud \n" 
			+ "	inner join BJACENTRAL.dbo.RedesSalud rs on rs.id = es.IdRedSalud \n"	
			+ "	/*p*/ \n"
			+ "	where corm.IdTipoSalidaMadre not in (9,12)\n"
			+ "	and corm.EstadoRegistro != 2\n"
			+ "	and mad.EstadoRegistro != 2\n"
			+ "	and cma.EstadoRegistro != 2	\n"
			+ "	and exists (select 1 from BJACENTRAL..GruposFamiliares g where mad.id=IdMadre and EstadoRegistro!=2 and exists (select 1 from BJACENTRAL..Familias where id=g.IdFamilia and EstadoRegistro!=2))	\n"
			+ "    and (cma.PesoKg != 0 and cma.TallaCm != 0) 				 \n"
			+ "    and numerocontrol in(1,2,3,4) 			 \n"
			+ "    and convert(date,cma.FechaControlReal) <= convert(date,corm.FechaInscripcion)    \n"
			+ "    and convert(date,cma.FechaControlReal) between  :fechaInicio and :fechaFin    \n"
			+ "	and not exists (\n"
			+ "	select 1 from BJACENTRAL..ControlMadres \n"
			+ "	where Id = cma.Id\n"
			+ "	and NumeroControl = 1 and dateadd(day,29,convert(date,corm.FechaUltimaMenstruacion)) > convert(date,FechaControlReal) and EstadoRegistro != 2  )	\n"
			+ "	and dateadd(year,2,convert(date,corm.FechaUltimoParto)) < convert(date,corm.FechaUltimaMenstruacion)\n"
			+ "	and cma.EstadoPago not in (2,3,4)\n"
			+ "	and cast(rs.IdDepartamento as varchar) like concat('%',:depto,'%') \n"
			+ "	group by year(cma.FechaControlReal)\n"
			+ "),\n"
			+ "menores (gestion , totalInscritos)  AS  \n"
			+ "(\n"
			+ "  select year(cmen.FechaControlReal) as gestion, count(corm.Id) as totalInscritos\n"
			+ "	from BJACENTRAL..Menores men\n"
			+ "	inner join BJACENTRAL..CorresponsabilidadMenores corm  on men.Id = corm.IdMenor\n"
			+ "	inner join BJACENTRAL..ControlMenores cmen on corm.Id = cmen.IdCorresponsabilidadMenor and corm.IdMenor = cmen.IdMenor  \n"
			+ "	/*p*/ \n"
			+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = cmen.IdEstablecimientoSalud \n" 
			+ "	inner join BJACENTRAL.dbo.RedesSalud rs on rs.id = es.IdRedSalud \n"
			+ "	/*p*/ \n"
			+ "	where corm.IdTipoSalidaMenor not in (7)\n"
			+ "	and corm.EstadoRegistro != 2\n"
			+ "	and men.EstadoRegistro != 2\n"
			+ "	and cmen.EstadoRegistro != 2 \n"
			+ "	and exists (select 1 from BJACENTRAL..GruposFamiliares g where men.id=IdMenor and EstadoRegistro!=2 and exists (select 1 from BJACENTRAL..Familias where id=g.IdFamilia and EstadoRegistro!=2))\n"
			+ "	and (cmen.PesoKg != 0 and cmen.TallaCm != 0) \n"
			+ "	and numerocontrol in(1,2,3,4,5,6)\n"
			+ "	and convert(date,cmen.FechaControlReal) <= convert(date,corm.FechaInscripcion)\n"
			+ "	and convert(date,cmen.FechaControlReal) between  :fechaInicio and :fechaFin		\n"
			+ "	and cmen.EstadoPago not in (2,3,4)	\n"
			+ "	and cast(rs.IdDepartamento as varchar) like concat('%',:depto,'%') \n" 
			+ "	group by year(cmen.FechaControlReal)\n"
			+ ")     \n"
			+ "select mad.gestion, mad.totalInscritos as madresinscritas, men.totalInscritos as menoresinscritos\n"
			+ "from madres mad\n"
			+ "inner join menores men on men.gestion = mad.gestion  \n"
			+ "group by mad.gestion,  mad.totalInscritos, men.totalInscritos", nativeQuery = true)
	List<MadresMenoresInscDTO> listMadresMenoresInscritos(Date fechaInicio, Date fechaFin, String depto);
}
