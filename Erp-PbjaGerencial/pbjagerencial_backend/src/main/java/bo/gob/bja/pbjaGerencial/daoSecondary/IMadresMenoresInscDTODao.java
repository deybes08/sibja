package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.MadresMenoresInscDTO;

public interface IMadresMenoresInscDTODao extends JpaRepository<MadresMenoresInscDTO, Integer>{

	@Query(value = "with madres (gestion , totalInscritos)  AS\n"
			+ "(\n"
			+ "  select YEAR(corres.FechaControlReal) as gestion, COUNT(*) \n"
			+ "	from (\n"
			+ "	select corm.IdMadre, m.IdDepartamento,corm.Id, min(cm.NumeroControl) as NumeroControl, MIN(cm.FechaControlReal) as FechaControlReal\n"
			+ "	from BJACENTRAL.dbo.CorresponsabilidadMadres corm \n"
			+ "	inner join BJACENTRAL.dbo.ControlMadres cm on cm.IdCorresponsabilidadMadre=corm.Id\n"
			+ "	inner join (\n"
			+ "	select m.Id, m.EstadoRegistro,m.IdDepartamento from BJACENTRAL.dbo.Madres m\n"
			+ "	where m.EstadoRegistro!=2\n"
			+ "	union \n"
			+ "	select t.Id, t.EstadoRegistro,t.IdDepartamento from BJACENTRAL.dbo.Tutores t\n"
			+ "	where t.EstadoRegistro!=2 and t.Sexo='F'  \n"
			+ "	) m on m.Id=corm.IdMadre\n"
			+ "	where  corm.EstadoRegistro!=2\n"
			+ "	   and cm.EstadoRegistro!=2\n"
			+ "	   and m.EstadoRegistro!=2\n"
			+ "	   and corm.IdTipoSalidaMadre not in (9,12) \n"
			+ "	   and cm.EstadoPago not in (4,2,3) \n"
			+ "	   and cm.numerocontrol in(1,2,3,4)\n"
			+ "	   and ((cm.TallaCm!=0)and (cm.PesoKg!=0))\n"
			+ "	   and convert(date,cm.FechaControlReal) between  :fechaInicio and :fechaFin\n"
			+ "	   and convert(date,cm.FechaControlReal) <= convert(date,corm.FechaInscripcion)\n"
			+ "	   and dateadd(year,2,convert(date,corm.FechaUltimoParto)) < convert(date,corm.FechaUltimaMenstruacion) and\n"
			+ "	   exists (select 1 from BJACENTRAL.dbo.GruposFamiliares g where corm.IdMadre=IdMadre and EstadoRegistro!=2 and exists (select 1 from BJACENTRAL.dbo.Familias where id=g.IdFamilia and EstadoRegistro!=2))\n"
			+ "	   and not exists (\n"
			+ "		select 1 from BJACENTRAL.dbo.ControlMadres\n"
			+ "		where Id = cm.Id and\n"
			+ "		NumeroControl = 1 and\n"
			+ "		dateadd(day,29,convert(date,corm.FechaUltimaMenstruacion)) > convert(date,FechaControlReal) and EstadoRegistro != 2\n"
			+ "	)\n"
			+ "	group by corm.IdMadre,m.IdDepartamento,corm.Id\n"
			+ "	) corres\n"
			+ "	where cast(corres.IdDepartamento as varchar) like concat('%',:depto,'%') \n"
			+ "	group by year(corres.FechaControlReal)\n"
			+ "),\n"
			+ "menores (gestion , totalInscritos)  AS\n"
			+ "(\n"
			+ "  select YEAR(corres.FechaControlReal) as gestion, COUNT(*) \n"
			+ "	from (\n"
			+ "	select corm.IdMenor, m.IdDepartamento,corm.Id, min(cm.NumeroControl) as NumeroControl, MIN(cm.FechaControlReal) as FechaControlReal\n"
			+ "	from BJACENTRAL.dbo.CorresponsabilidadMenores corm \n"
			+ "	inner join BJACENTRAL.dbo.ControlMenores cm on cm.IdCorresponsabilidadMenor=corm.Id\n"
			+ "	inner join BJACENTRAL.dbo.Menores m on m.Id=corm.IdMenor\n"
			+ "	where \n"
			+ "	    corm.EstadoRegistro!=2\n"
			+ "	   and cm.EstadoRegistro!=2\n"
			+ "	   and m.EstadoRegistro!=2\n"
			+ "	   and corm.IdTipoSalidaMenor not in (7) \n"
			+ "	   and cm.EstadoPago not in (4,2,3) \n"
			+ "	   and cm.numerocontrol in(1,2,3,4,5,6)\n"
			+ "	   and ((cm.TallaCm!=0)and (cm.PesoKg!=0))\n"
			+ "	   and convert(date,cm.FechaControlReal) between  :fechaInicio and :fechaFin\n"
			+ "	   and convert(date,cm.FechaControlReal) <= convert(date,corm.FechaInscripcion) and\n"
			+ "	   exists (select 1 from BJACENTRAL..GruposFamiliares g where corm.IdMenor=IdMenor and EstadoRegistro!=2 and exists (select 1 from BJACENTRAL..Familias where id=g.IdFamilia and EstadoRegistro!=2))\n"
			+ "	group by m.IdDepartamento,corm.IdMenor,corm.Id\n"
			+ "	) corres\n"
			+ "	where cast(corres.IdDepartamento as varchar) like concat('%',:depto,'%') \n"
			+ "	group by year(corres.FechaControlReal)\n"
			+ ")\n"
			+ "select mad.gestion, mad.totalInscritos as madresinscritas, men.totalInscritos as menoresinscritos\n"
			+ "from madres mad\n"
			+ "inner join menores men on men.gestion = mad.gestion\n"
			+ "group by mad.gestion,  mad.totalInscritos, men.totalInscritos\n"
			+ "", nativeQuery = true)
	List<MadresMenoresInscDTO> listMadresMenoresInscritos(Date fechaInicio, Date fechaFin, String depto);
}
