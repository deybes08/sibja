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
    
    @Query(value = "select suppv.idMadre,  suppv.NombreCompleto, suppv.documentoidentidad, suppv.fechaNacimiento, count(suppv.NroEmbarazo) as embarazos, \n"
    		+ "formulariosPendientes= STUFF(\n"
    		+ "	  (SELECT '-' + cast(NroFormulario as varchar(10))   AS [text()]\n"
    		+ "	        FROM BJACENTRAL.dbo.Madres_SUPPV ms1\n"
    		+ "	        WHERE ms1.IdMadre  = suppv.idMadre\n"
    		+ "	        and cast(year(ms1.FechaRegistro) as varchar(10)) = :gestion \n"
    		+ "	        group by ms1.NroFormulario\n"
    		+ "	        FOR XML PATH('')), 1, 1, ' ') , suppv.idestablecimiento, suppv.codigo\n"
    		+ "from (\n"
    		+ "	select  m.Id as idMadre,  m.NombreCompleto, m.documentoidentidad, cast(m.fechaNacimiento as date) as fechaNacimiento, ms.NroEmbarazo, ms.NroFormulario, ms.FUM, ms.IdEstablecimientoSalud as idestablecimiento, es.codigo, ms.FechaRegistro \n"
    		+ "	from BJACENTRAL.dbo.Madres m \n"
    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	where m.estadoregistro != 2\n"
    		+ "	union\n"
    		+ "	select m.Id as idMadre,  m.NombreCompleto, m.documentoidentidad, cast(m.fechaNacimiento as date) as fechaNacimiento, ms.NroEmbarazo, ms.NroFormulario, ms.FUM, ms.IdEstablecimientoSalud as idestablecimiento, es.codigo, ms.FechaRegistro \n"
    		+ "	from BJACENTRAL.dbo.Tutores  m \n"
    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2 and m.sexo = 'F'\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	where m.estadoregistro != 2\n"
    		+ ") suppv\n"
    		+ "where cast(year(suppv.FechaRegistro) as varchar(10)) = :gestion \n"
    		+ "and suppv.codigo = :codigo \n"
    		+ "group by suppv.idMadre,  suppv.NombreCompleto, suppv.documentoidentidad, suppv.fechaNacimiento, suppv.idestablecimiento, suppv.codigo",nativeQuery = true)
    List<Object[]> getAllBeneficiarioSuppv(String gestion, String codigo); 
    
    @Query(value = "select ms.Id as idSuppv, ms.NroFormulario, ms.NroEmbarazo, cast(ms.FUM as date) FUM, es.Nombre as centroSalud, u.CompleteName as medico, ms.saneado\n"
    		+ "	from BJACENTRAL.dbo.Madres m \n"
    		+ "	inner join  BJACENTRAL.dbo.Madres_SUPPV ms ON m.Id = ms.IdMadre and ms.EstadoRegistro !=2\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud  and es.EstadoRegistro !=2\n"
    		+ "	inner join BJACENTRAL.dbo.Users u on u.UserName = ms.UsuarioRegistro and u.Status !=2 \n"
    		+ "	where m.estadoregistro != 2 and \n"
    		+ "	cast(year(ms.FechaRegistro) as varchar(10)) = :gestion\n"
    		+ "	and ms.idMadre = :idMadre\n"
    		+ "	group by ms.NroFormulario, ms.NroEmbarazo, ms.FUM, es.Nombre, u.CompleteName, ms.id, ms.saneado "  ,nativeQuery = true)
    List<Object[]> getAllFormularioSuppv(String gestion, Long idMadre); 
    
    @Query(value = "	select  cast(coalesce(ms.Id,null,0) as bigint) as idSuppv, ms.NroFormulario, CASE ms.suppv WHEN '0' THEN 'PIC'  WHEN '1' THEN 'BJA' END as beneficiario, ms.NroEmbarazo, cast(ms.FUM as date) FUM, \n"
    		+ "	cast(coalesce(ms.IdEstablecimientoSalud,null,0) as bigint) as idestablecimiento, es.Nombre as centroSalud, es.Codigo as codigoCentroSalud, cast(coalesce(d.Id,null,0) as bigint) as iddepartamento, d.Descripcion as departamento, \n"
    		+ "	cast(coalesce(p.Id,null,0) as bigint) as idprovincia, p.Descripcion as provincia, cast(coalesce(mun.Id,null,0) as bigint) as idmunicipio, mun.Descripcion as municipio, u.CompleteName as medico,	hs.paquete1,hs.paquete2,hs.paquete3,hs.paquete4,	\n"
    		+ "	case when (select count(*) from BJACENTRAL.dbo.Madres_SUPPV b where b.IdMadre  = ms.IdMadre and b.fum = ms.fum and b.NroEmbarazo = ms.NroEmbarazo) > 1 then 'SI' 	else 'NO' end as trasferido, ms.saneado, \n"
    		+ "    d.Codigo as codigoDepartamento, p.Codigo as codigoProvincia, mun.Codigo as codigoMunicipio\n"
    		+ "	from BJACENTRAL.dbo.Madres_SUPPV ms \n"
    		+ "	inner join ( SELECT  pq.IdMadreSUPPV, coalesce(cast(DATEADD(s, pq.[1], '1970-01-01')  as date),null,'') as paquete1, coalesce(cast(DATEADD(s, pq.[2], '1970-01-01')  as date),null,'') as paquete2,\n"
    		+ "		coalesce(cast(DATEADD(s, pq.[3], '1970-01-01')  as date),null,'') as paquete3, coalesce(cast(DATEADD(s, pq.[4], '1970-01-01')  as date),null,'') as paquete4\n"
    		+ "		FROM ( select IdMadreSUPPV,NroPaquete, DATEDIFF(ss,'1970-01-01',FechaControl) as FechaControl 	from  BJACENTRAL.dbo.Habilitacion_SUPPV   where EstadoRegistro != 2 ) AS datos \n"
    		+ "		PIVOT (sum(FechaControl) FOR NroPaquete IN ([1],[2],[3],[4]))AS pq ) hs on hs.IdMadreSUPPV  = ms.Id\n"
    		+ "	inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = ms.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Municipios mun on mun.Id = es.IdMunicipio   and mun.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Provincias p on p.Id = mun.IdProvincia   and p.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Departamentos d on d.Id = p.IdDepartamento   and d.EstadoRegistro != 2\n"
    		+ "	inner join BJACENTRAL.dbo.Users u on u.UserName = ms.UsuarioRegistro   and u.Status != 2\n"
    		+ "	where ms.EstadoRegistro != 2 and\n"
    		+ "	cast(year(ms.FechaRegistro) as varchar(10)) = :gestion\n"
    		+ "	and ms.Id = :idSuppv\n"
    		+ "	order by ms.Id asc"  ,nativeQuery = true)
    List<Object[]> getAllDetalleFormularioSuppv(String gestion, Long idSuppv); 
    
    @Modifying
    @Transactional
    @Query(value = "update BJACENTRAL.dbo.Madres_SUPPV  set saneado = :estado where Id = :idformulario ", nativeQuery = true)
    void updateFormularioSUPPV(Long idformulario, String estado);
}
