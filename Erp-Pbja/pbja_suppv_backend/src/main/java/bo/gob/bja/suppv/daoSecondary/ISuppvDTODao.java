package bo.gob.bja.suppv.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.Suppv;

public interface ISuppvDTODao extends JpaRepository<Suppv, Integer>{

    @Query(value = "select max(ms.Id) as id, cast(year(ms.FechaRegistro) as varchar(10)) as gestion\n"
    		+ "from BJACENTRAL.dbo.Madres_SUPPV ms \n"
    		+ "group by year(ms.FechaRegistro)"  ,nativeQuery = true)
    List<Object[]> getAllGestionSuppv(); 
    
    @Query(value = "select suppv.idMadre,  suppv.NombreCompleto, suppv.documentoidentidad as documentoIdentidad,count(suppv.NroEmbarazo) as embarazos, \n"
    		+ "formulariosPendientes= STUFF(\n"
    		+ "	  (SELECT '-' + cast(NroFormulario as varchar(10))   AS [text()]\n"
    		+ "	        FROM BJACENTRAL.dbo.Madres_SUPPV ms1\n"
    		+ "	        WHERE ms1.IdMadre  = suppv.idMadre\n"
    		+ "	        and cast(year(ms1.FUM) as varchar(10)) = :gestion \n"
    		+ "	        group by ms1.NroFormulario\n"
    		+ "	        FOR XML PATH('')), 1, 1, ' ') , suppv.idestablecimiento, suppv.codigo\n"
    		+ "from (\n"
    		+ "	select  m.Id as idMadre,  m.NombreCompleto, m.documentoidentidad, ms.NroEmbarazo, ms.NroFormulario, ms.FUM, ms.IdEstablecimientoSalud as idestablecimiento, es.codigo\n"
    		+ "	from BJACENTRAL.dbo.Madres m \n"
    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	where m.estadoregistro != 2\n"
    		+ "	union\n"
    		+ "	select m.Id as idMadre,  m.NombreCompleto, m.documentoidentidad, ms.NroEmbarazo, ms.NroFormulario, ms.FUM, ms.IdEstablecimientoSalud as idestablecimiento, es.codigo\n"
    		+ "	from BJACENTRAL.dbo.Tutores  m \n"
    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2 and m.sexo = 'F'\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	where m.estadoregistro != 2\n"
    		+ ") suppv\n"
    		+ "where cast(year(suppv.FUM) as varchar(10)) = :gestion\n"
    		+ "and suppv.codigo = :codigo\n"
    		+ "group by suppv.idMadre,  suppv.NombreCompleto, suppv.documentoidentidad, suppv.idestablecimiento, suppv.codigo",
    		countQuery = "select count(suppv.Id) \n"
    	    		+ "from (\n"
    	    		+ "	select  m.Id, ms.FUM, es.codigo  \n"
    	    		+ "	from BJACENTRAL.dbo.Madres m \n"
    	    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2\n"
    	    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    	    		+ "	where m.estadoregistro != 2\n"
    	    		+ "	union\n"
    	    		+ "	select m.Id, ms.FUM, es.codigo \n"
    	    		+ "	from BJACENTRAL.dbo.Tutores  m \n"
    	    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2 and m.sexo = 'F'\n"
    	    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    	    		+ "	where m.estadoregistro != 2\n"
    	    		+ ") suppv\n"
    	    		+ "where cast(year(suppv.FUM) as varchar(10)) = :gestion\n"
    	    		+ "and suppv.codigo = :codigo"
    		,nativeQuery = true)
    List<Object[]> getAllBeneficiarioSuppv(String gestion, String codigo); 
    
    @Query(value = "select ms.Id as idSuppv, ms.NroFormulario, ms.NroEmbarazo, cast(ms.FUM as date) FUM, es.Nombre as centroSalud, u.CompleteName as medico\n"
    		+ "	from BJACENTRAL.dbo.Madres m \n"
    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud  and es.EstadoRegistro !=2\n"
    		+ "	inner join BJACENTRAL.dbo.Users u on u.UserName = ms.UsuarioRegistro and u.Status !=2 \n"
    		+ "	where m.estadoregistro != 2 and \n"
    		+ "	cast(year(ms.FUM) as varchar(10)) = :gestion\n"
    		+ "	and ms.idMadre = :idMadre\n"
    		+ "	group by ms.NroFormulario, ms.NroEmbarazo, ms.FUM, es.Nombre, u.CompleteName, ms.id "  ,nativeQuery = true)
    List<Object[]> getAllFormularioSuppv(String gestion, Long idMadre); 
    
    @Query(value = "select  ms.Id as idSuppv, ms.NroFormulario, CASE ms.suppv WHEN '0' THEN 'PIC'  WHEN '1' THEN 'BJA' END as beneficiario, ms.NroEmbarazo, cast(ms.FUM as date) FUM, \n"
    		+ "	ms.IdEstablecimientoSalud as idestablecimiento, es.Nombre as centroSalud, d.Id as iddepartamento, d.Descripcion as departamento, p.Id as idprovincia, p.Descripcion as provincia, \n"
    		+ "	mun.Id as idmunicipio, mun.Descripcion as municipio, u.CompleteName as medico,\n"
    		+ "	hs.NroPaquete, CASE hs.NroPaquete WHEN 1 THEN coalesce(cast(hs.FechaControl as date),null,'') else '' END as paquete1, CASE hs.NroPaquete WHEN 2 THEN  coalesce(cast(hs.FechaControl as date),null,'')  else ''  END as paquete2,\n"
    		+ "	CASE hs.NroPaquete WHEN 3 THEN coalesce(cast(hs.FechaControl as date),null,'') else '' END as paquete3, CASE hs.NroPaquete WHEN 4 THEN  coalesce(cast(hs.FechaControl as date),null,'') else ''  END as paquete4\n"
    		+ "	from BJACENTRAL.dbo.Madres_SUPPV ms "
    		+ "	inner join  BJACENTRAL.dbo.Habilitacion_SUPPV hs  ON hs.IdMadreSUPPV  = ms.Id and hs.EstadoRegistro != 2  \n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Municipios mun on mun.Id = es.IdMunicipio   and mun.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Provincias p on p.Id = mun.IdProvincia   and p.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Departamentos d on d.Id = p.IdDepartamento   and d.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Users u on u.UserName = ms.UsuarioRegistro   and u.Status != 2\n"
    		+ "	where ms.EstadoRegistro != 2 and\n"
    		+ "	cast(year(ms.FUM) as varchar(10)) = :gestion\n"
    		+ "	and ms.Id = :idSuppv\n"
    		+ "	order by hs.NroPaquete asc"  ,nativeQuery = true)
    List<Object[]> getAllDetalleFormularioSuppv(String gestion, Long idSuppv); 
}
