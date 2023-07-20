package bo.gob.bja.suppv.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.entitiesSecondary.Suppv;

public interface ISuppvDTODao extends JpaRepository<Suppv, Integer>{

    @Query(value = "select max(ms.Id) as id, cast(year(ms.FechaRegistro) as varchar(10)) as gestion\n"
    		+ "from BJACENTRAL.dbo.Madres_SUPPV ms \n"
    		+ "group by year(ms.FechaRegistro)"  ,nativeQuery = true)
    List<Object[]> getAllGestionSuppv(); 
    
    @Query(value = "select mad.id as idMadre , mad.NombreCompleto, mad.DocumentoIdentidad, cast(mad.FechaNacimiento as Date) as fechaNacimiento, coalesce(count(*),null,0)  as embarazos, formulariosPendientes = STUFF(\n"
    		+ "		(select '-' + cast(NroFormulario as varchar(10))   AS [text()]\n"
    		+ "		  from (\n"
    		+ "			  select m.DocumentoIdentidad,ms.IdMadre,ms.FUM,ms.NroFormulario, MIN(h.FechaHabilitacion) as FechaHabilitacion\n"
    		+ "			  from BJACENTRAL.dbo.Habilitacion_SUPPV h\n"
    		+ "			  inner join BJACENTRAL.dbo.Madres_SUPPV ms on ms.Id=h.IdMadreSUPPV and h.IdMadre=ms.IdMadre\n"
    		+ "			  inner join BJACENTRAL.dbo.Madres m on m.Id=ms.IdMadre\n"
    		+ "			  inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.Id=ms.IdEstablecimientoSalud\n"
    		+ "			  where m.DocumentoIdentidad = mad.DocumentoIdentidad and ms.EstadoRegistro!=2 and h.EstadoRegistro!=2 and m.EstadoRegistro!=2\n"
    		+ "			  group by m.DocumentoIdentidad,ms.IdMadre, ms.FUM, ms.NroFormulario\n"
    		+ "	      ) unico\n"
    		+ "		  where cast(year(unico.FechaHabilitacion) as varchar(10)) = :gestion FOR XML PATH('') ), 1, 1, ' ') , habilitados.id as idestablecimiento, habilitados.Codigo  as codigo \n"
    		+ "from (  \n"
    		+ "		select formulario.IdMadre, formulario.DocumentoIdentidad,  \n"
    		+ "		formulario.FUM,min(formulario.IdMadreSUPPV) IdMadreSUPPV ,min(formulario.FechaHabilitacion) as FechaHabilitacion , \n"
    		+ "		min(formulario.PrimerPaquete) as PrimerPaquete, est.Id , est.Codigo \n"
    		+ "		from (\n"
    		+ "				select  ms.IdMadre,  cast(ms.FUM as date) as FUM,  min(ms.Id) as IdMadreSUPPV , MIN(h.FechaHabilitacion) as FechaHabilitacion, min(h.NroPaquete) as PrimerPaquete,m.DocumentoIdentidad\n"
    		+ "				from BJACENTRAL.dbo.Madres_SUPPV ms \n"
    		+ "				inner join BJACENTRAL.dbo.Madres m on m.Id=ms.IdMadre\n"
    		+ "				inner join BJACENTRAL.dbo.Habilitacion_SUPPV h on h.IdMadreSUPPV=ms.id\n"
    		+ "				inner join BJACENTRAL.dbo.EstablecimientosSalud est on est.Id=ms.IdEstablecimientoSalud\n"
    		+ "				where m.EstadoRegistro!=2 \n"
    		+ "				    and ms.EstadoRegistro!=2 \n"
    		+ "				    and h.EstadoRegistro!=2\n"
    		+ "				group by ms.IdMadre,m.DocumentoIdentidad,  cast(ms.FUM as date)\n"
    		+ "				) formulario \n"
    		+ "		inner join BJACENTRAL.dbo.Madres_SUPPV sub on sub.Id=formulario.IdMadreSUPPV and sub.IdMadre=formulario.IdMadre\n"
    		+ "		inner join BJACENTRAL.dbo.EstablecimientosSalud est on est.Id=sub.IdEstablecimientoSalud\n"
    		+ "		inner join BJACENTRAL..RedesSalud red on est.IdRedSalud = red.Id\n"
    		+ "		inner join BJACENTRAL..Municipios mun on est.IdMunicipio = mun.Id\n"
    		+ "		inner join BJACENTRAL..Provincias prov on mun.IdProvincia = prov.Id\n"
    		+ "		inner join BJACENTRAL..Departamentos dep on prov.IdDepartamento = dep.Id \n"
    		+ "		where  est.codigo =:codigo and cast(year(formulario.FechaHabilitacion) as varchar(10)) = :gestion \n"
    		+ "		group by formulario.IdMadre,formulario.IdMadreSUPPV, formulario.DocumentoIdentidad, formulario.FUM, est.Id , est.Codigo  \n"
    		+ "  ) habilitados\n"
    		+ "  inner join BJACENTRAL.dbo.Madres_SUPPV sub on sub.Id=habilitados.IdMadreSUPPV and sub.IdMadre=habilitados.IdMadre\n"
    		+ "  inner join BJACENTRAL.dbo.Madres mad on mad.Id=sub.IdMadre\n"
    		+ "  group by mad.id, mad.NombreCompleto, mad.DocumentoIdentidad, mad.FechaNacimiento, habilitados.id, habilitados.Codigo\n"
    		+ "  order by mad.Id asc",nativeQuery = true)
    List<Object[]> getAllBeneficiarioSuppv(String gestion, String codigo); 
    
    @Query(value = "select sub.Id as idSuppv, NroFormulario= STUFF((SELECT '-' + cast(NroFormulario as varchar(10)) AS [text()]\n"
    		+ "	  from (\n"
    		+ "	  select m.DocumentoIdentidad,ms.IdMadre,ms.FUM,ms.NroFormulario, MIN(h.FechaHabilitacion) as FechaHabilitacion\n"
    		+ "	  from BJACENTRAL.dbo.Habilitacion_SUPPV h\n"
    		+ "	  inner join BJACENTRAL.dbo.Madres_SUPPV ms on ms.Id=h.IdMadreSUPPV and h.IdMadre=ms.IdMadre\n"
    		+ "	  inner join BJACENTRAL.dbo.Madres m on m.Id=ms.IdMadre\n"
    		+ "	  inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.Id=ms.IdEstablecimientoSalud\n"
    		+ "	  where m.DocumentoIdentidad= mad.DocumentoIdentidad  and ms.EstadoRegistro!=2 and h.EstadoRegistro!=2 and m.EstadoRegistro!=2\n"
    		+ "	  group by m.DocumentoIdentidad,ms.IdMadre, ms.FUM, ms.NroFormulario\n"
    		+ "	  ) unico\n"
    		+ "	  where cast(year(unico.FechaHabilitacion) as varchar(10)) =:gestion \n"
    		+ "	   FOR XML PATH('')), 1, 1, ' '), sub.NroEmbarazo,  cast(sub.FUM as date) FUM,  es.Nombre as centroSalud,  u.CompleteName as medico, sub.saneado  \n"
    		+ "from (  \n"
    		+ "	select formulario.IdMadre, formulario.DocumentoIdentidad,  formulario.FUM,min(formulario.IdMadreSUPPV) IdMadreSUPPV ,\n"
    		+ "	min(formulario.FechaHabilitacion) as FechaHabilitacion, min(formulario.PrimerPaquete) as PrimerPaquete \n"
    		+ "	from ( select  ms.IdMadre,  cast(ms.FUM as date) as FUM,  min(ms.Id) as IdMadreSUPPV, MIN(h.FechaHabilitacion) as FechaHabilitacion, \n"
    		+ "			min(h.NroPaquete) as PrimerPaquete,m.DocumentoIdentidad\n"
    		+ "			from BJACENTRAL.dbo.Madres_SUPPV ms \n"
    		+ "			inner join BJACENTRAL.dbo.Madres m on m.Id=ms.IdMadre\n"
    		+ "			inner join BJACENTRAL.dbo.Habilitacion_SUPPV h on h.IdMadreSUPPV=ms.id\n"
    		+ "			inner join BJACENTRAL.dbo.EstablecimientosSalud est on est.Id=ms.IdEstablecimientoSalud\n"
    		+ "			where m.EstadoRegistro!=2  and ms.EstadoRegistro!=2 and h.EstadoRegistro!=2\n"
    		+ "			group by ms.IdMadre,m.DocumentoIdentidad,  cast(ms.FUM as date)\n"
    		+ "	) formulario \n"
    		+ "	inner join BJACENTRAL.dbo.Madres_SUPPV sub on sub.Id=formulario.IdMadreSUPPV and sub.IdMadre=formulario.IdMadre\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud est on est.Id=sub.IdEstablecimientoSalud\n"
    		+ "	inner join BJACENTRAL..RedesSalud red on est.IdRedSalud = red.Id\n"
    		+ "	inner join BJACENTRAL..Municipios mun on est.IdMunicipio = mun.Id\n"
    		+ "	inner join BJACENTRAL..Provincias prov on mun.IdProvincia = prov.Id\n"
    		+ "	inner join BJACENTRAL..Departamentos dep on prov.IdDepartamento = dep.Id \n"
    		+ "	where  cast(year(formulario.FechaHabilitacion) as varchar(10)) =:gestion and formulario.IdMadre=:idMadre\n"
    		+ "	group by formulario.IdMadre,formulario.IdMadreSUPPV, formulario.DocumentoIdentidad, formulario.FUM \n"
    		+ "  ) habilitados\n"
    		+ "  inner join BJACENTRAL.dbo.Madres_SUPPV sub on sub.Id=habilitados.IdMadreSUPPV and sub.IdMadre=habilitados.IdMadre\n"
    		+ "  inner join BJACENTRAL.dbo.Madres mad on mad.Id=sub.IdMadre\n"
    		+ "  inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = sub.IdEstablecimientoSalud  and es.EstadoRegistro !=2\n"
    		+ "  inner join BJACENTRAL.dbo.Users u on u.UserName = sub.UsuarioRegistro and u.Status !=2\n"
    		+ "  group by mad.id, mad.NombreCompleto, mad.DocumentoIdentidad, sub.id, sub.NroEmbarazo,sub.FUM,es.Nombre,u.CompleteName, sub.saneado \n"
    		+ "  order by mad.Id asc"  ,nativeQuery = true)
    List<Object[]> getAllFormularioSuppv(String gestion, Long idMadre); 
    
    @Query(value = "	Select cast(coalesce(sub.Id,null,0) as bigint) as idSuppv, \n"
    		+ "	   sub.NroFormulario, CASE sub.suppv WHEN '0' THEN 'PIC'  WHEN '1' THEN 'BJA' END as beneficiario, \n"
    		+ "	   sub.NroEmbarazo, cast(sub.FUM as date) FUM,\n"
    		+ "	  cast(coalesce(sub.IdEstablecimientoSalud,null,0) as bigint) as idestablecimiento, \n"
    		+ "	es.Nombre as centroSalud, es.Codigo as  codigoCentroSalud,  cast(coalesce(d.Id,null,0) as bigint) as iddepartamento, \n"
    		+ "	d.Descripcion as departamento,	cast(coalesce(p.Id,null,0) as bigint) as idprovincia, p.Descripcion as provincia, \n"
    		+ "	cast(coalesce(mun.Id,null,0) as bigint) as idmunicipio, mun.Descripcion as municipio, \n"
    		+ "	u.CompleteName as medico,	hs.paquete1,hs.paquete2,hs.paquete3,hs.paquete4,\n"
    		+ "	case when (select count(*) \n"
    		+ "	from BJACENTRAL.dbo.Madres_SUPPV b \n"
    		+ "	 where b.IdMadre  = sub.IdMadre and b.fum = sub.fum and b.NroEmbarazo = sub.NroEmbarazo) > 1 \n"
    		+ "	 then 'SI' 	else 'NO' end as trasferido, sub.saneado,\n"
    		+ "	d.Codigo as codigoDepartamento, p.Codigo as codigoProvincia, \n"
    		+ "	mun.Codigo as codigoMunicipio\n"
    		+ "	from (\n"
    		+ "	  select *\n"
    		+ "		  from (\n"
    		+ "		  select m.DocumentoIdentidad,ms.IdMadre,ms.FUM,ms.NroFormulario, MIN(h.FechaHabilitacion) as FechaHabilitacion\n"
    		+ "		  from BJACENTRAL.dbo.Habilitacion_SUPPV h\n"
    		+ "		  inner join BJACENTRAL.dbo.Madres_SUPPV ms on ms.Id=h.IdMadreSUPPV and h.IdMadre=ms.IdMadre\n"
    		+ "		  inner join BJACENTRAL.dbo.Madres m on m.Id=ms.IdMadre\n"
    		+ "		  inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.Id=ms.IdEstablecimientoSalud\n"
    		+ "		  where m.id= :idMadre and ms.EstadoRegistro!=2 and h.EstadoRegistro!=2 and m.EstadoRegistro!=2\n"
    		+ "		  group by m.DocumentoIdentidad,ms.IdMadre, ms.FUM, ms.NroFormulario\n"
    		+ "          ) unico\n"
    		+ "		  where cast(year(unico.FechaHabilitacion) as varchar(10)) =:gestion\n"
    		+ "    ) formularios \n"
    		+ "	inner join BJACENTRAL.dbo.Madres_SUPPV sub on sub.IdMadre=formularios.IdMadre and sub.FUM=formularios.FUM \n"
    		+ "	   and sub.NroFormulario=formularios.NroFormulario \n"
    		+ "	inner join (\n"
    		+ "	SELECT  pq.IdMadreSUPPV, coalesce(cast(DATEADD(s, pq.[1], '1970-01-01')  as date),null,'') as paquete1, \n"
    		+ "	   coalesce(cast(DATEADD(s, pq.[2], '1970-01-01')  as date),null,'') as paquete2,\n"
    		+ "		coalesce(cast(DATEADD(s, pq.[3], '1970-01-01')  as date),null,'') as paquete3\n"
    		+ "		, coalesce(cast(DATEADD(s, pq.[4], '1970-01-01')  as date),null,'') as paquete4\n"
    		+ "		FROM ( select distinct IdMadreSUPPV,NroPaquete, DATEDIFF(ss,'1970-01-01',FechaControl) as FechaControl 	\n"
    		+ "		from  BJACENTRAL.dbo.Habilitacion_SUPPV   where EstadoRegistro != 2 ) AS datos\n"
    		+ "		PIVOT (sum(FechaControl) FOR NroPaquete IN ([1],[2],[3],[4]))AS pq\n"
    		+ "	) hs on hs.IdMadreSUPPV=sub.Id\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = sub.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Municipios mun on mun.Id = es.IdMunicipio   and mun.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Provincias p on p.Id = mun.IdProvincia   and p.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Departamentos d on d.Id = p.IdDepartamento   and d.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Users u on u.UserName = sub.UsuarioRegistro   and u.Status != 2"  ,nativeQuery = true)
    List<Object[]> getAllDetalleFormularioSuppv(String gestion, Long idMadre); 
    
    @Modifying
    @Transactional
    @Query(value = "update BJACENTRAL.dbo.Madres_SUPPV  set saneado = :estado where Id = :idformulario ", nativeQuery = true)
    void updateFormularioSUPPV(Long idformulario, String estado);
}
