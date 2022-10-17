package bo.gob.bja.pbja.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entitiesSecondary.MadresSuppvMigracion;

public interface IMadresSuppvMigracionDao extends JpaRepository<MadresSuppvMigracion, Long>{
    
    @Query(value = "select tb1.*,cr.IdCorresponsabilidadMadre \n" 
		+ ",case cast(cr.FechaUltimoParto as date) when '1900-01-01' then null \n" 
        + "else cast(cr.FechaUltimoParto as date) end as FUP \n" 
        + ",cr.TallaCm,upper(cr.Embarazo) as Embarazo \n" 
        + "from (select hb.Id, sup.IdMadre,hb.IdMadreSUPPV, \n" 
        + "case when hb.FechaControl is not null \n" 
		+ "then (case when DATEADD(day, 1, DATEADD(WEEK, 16, sup.FUM)) <= hb.FechaControl \n"
		+ "and DATEADD(WEEK, 48, sup.FUM) >= hb.FechaControl \n"
		+ "then 'SI' else 'NO'	end) \n"
        + "else (case when DATEADD(day, 1, DATEADD(WEEK, 16, sup.FUM)) <= hb.FechaHabilitacion \n"
        + "and DATEADD(WEEK, 48, sup.FUM) >= hb.FechaHabilitacion \n"
        + "then 'SI' else 'NO'	end) end as Permitido \n"
        + ",sup.NroEmbarazo,cast(sup.FUM as date) as FUM,sup.ARO \n"
        + ",case mun.TipoArea when 1 then 'URBANO' when 2 then 'RURAL' end as TipoPaquete \n"
        + ",hb.NroPaquete,SUP.NroFormulario \n"
        + ",case when hb.FechaControl is not null then cast(hb.FechaControl as date) \n"
        + "else cast(hb.FechaHabilitacion as date) end FechaControlMedico \n"
		+ ",case when hb.FechaControl is not null \n"
        + "then (case mun.TipoArea when 1 then cast(DATEADD(day, 44, hb.FechaControl) as date) \n"
        + "when 2 then cast(DATEADD(day, 89, hb.FechaControl) as date) end) \n"
        + "else (case mun.TipoArea when 1 then cast(DATEADD(day, 44, hb.FechaHabilitacion) as date) \n"
        + "when 2 then cast(DATEADD(day, 89, hb.FechaHabilitacion) as date) end ) \n"
        + "end as FechaVigencia,es.Codigo as CodigoEstablecimiento \n"
        + ",case when patindex('% %', ltrim(rtrim(med.[DocumentoIdentidad]))) > 0 \n"
        + "then ltrim(rtrim(SUBSTRING(ltrim(rtrim(med.[DocumentoIdentidad])), 1,patindex('% %', ltrim(rtrim(med.[DocumentoIdentidad])))))) \n"
        + "else ltrim(rtrim(med.[DocumentoIdentidad])) end as DocumentoIdentidadMedico \n"
        + "from [dbo].Madres_SUPPV sup inner join [dbo].Habilitacion_SUPPV hb \n"
        + "on sup.Id = hb.IdMadreSUPPV inner join dbo.Users us \n"
        + "on hb.UsuarioRegistro = us.UserName inner join dbo.Medicos med \n"
        + "on us.IdUserRelation = med.Id inner join [dbo].[EstablecimientosSalud] es \n"
        + "on sup.IdEstablecimientoSalud = es.Id inner join dbo.Municipios mun \n"
        + "on es.IdMunicipio = mun.Id \n"
        + "where sup.EstadoRegistro != 2 and hb.EstadoRegistro != 2 and hb.UsuarioRegistro !='undefined' \n"
        + "and mun.TipoArea is not null and med.[DocumentoIdentidad] not in('','0','00000','0000','0000003') \n"
        + "and sup.migrado = 0 \n"
        + ") tb1 left join ( \n"
        + "select x.IdMadre,y.IdCorresponsabilidadMadre,x.FechaUltimaMenstruacion,x.FechaUltimoParto,x.IdTipoSalidaMadre,y.Embarazo,y.TallaCm \n"
        + "from dbo.CorresponsabilidadMadres x inner join dbo.CorresponsabilidadMadres_Detalle y \n"
        + "on x.Id = y.IdCorresponsabilidadMadre where x.IdTipoSalidaMadre != 9 \n"
        + ") cr on tb1.IdMadre = cr.IdMadre and tb1.FUM = cr.FechaUltimaMenstruacion \n"        
        + "where tb1.IdMadre = :id order by tb1.NroPaquete"
        , nativeQuery = true)
        List<MadresSuppvMigracion> buscaGestanteSuppvMigrado(Long id);

        @Query(value = "update [BJACENTRAL].[dbo].[Madres_SUPPV] \n" 
		+ "set [Migrado] = 1 \n" 
        + "where cast(FUM as date) = :fum and [IdMadre] = :idMadre \n"
        + "select count(*) from [BJACENTRAL].[dbo].[Madres_SUPPV] \n"
        + "where cast(FUM as date) = :fum and [IdMadre] = :idMadre \n"
        + "and [Migrado] = 1"
        , nativeQuery = true)
        int actualizaGestanteSuppvMigrado(String fum, Long idMadre);
}
