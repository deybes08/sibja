package bo.gob.bja.suppv22.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entitiesSecondary.MadresSuppvMigracion;

public interface IMadresSuppvMigracionDao extends JpaRepository<MadresSuppvMigracion, Long>{
    
    @Query(value = "select tb1.Id, tb1.IdMadre,tb1.IdMadreSUPPV,tb1.NroEmbarazo,tb1.FUM,tb1.ARO,tb1.TipoPaquete,tb1.NroPaquete \n" 
		+ ",tb1.NroFormulario,tb1.FechaControlMedico,tb1.FechaVigencia,tb1.CodigoEstablecimiento,tb1.DocumentoIdentidadMedico \n" 
        + ",case when tb1.NroCoincidencias > 1 then 'NO' \n" 
        + "when tb1.SemGestacion < 0 then 'NO' \n" 
        + "when ((tb1.SemGestacion >= 0 and tb1.SemGestacion < 4) or (tb1.SemGestacion = 4 and tb1.DiaGestacion = 0)) then 'NO' \n" 
        + "when ((tb1.SemGestacion >= 4 and tb1.SemGestacion < 8) or (tb1.SemGestacion = 8 and tb1.DiaGestacion = 0)) then 'NO' \n" 
		+ "when ((tb1.SemGestacion >= 8 and tb1.SemGestacion < 12) or (tb1.SemGestacion = 12 and tb1.DiaGestacion = 0)) then 'NO' \n"
		+ "when ((tb1.SemGestacion >= 12 and tb1.SemGestacion < 16) or (tb1.SemGestacion = 16 and tb1.DiaGestacion = 0)) then 'NO' \n"
		+ "when (tb1.SemGestacion >= 48 and tb1.DiaGestacion > 0) then 'NO' \n"
        + "else 'SI' end as Permitido \n"
        + ",case when tb1.NroCoincidencias > 1 then 'MÁS DE UNA CORRESPONSABILIDAD EN EL BJA' \n"
        + "when tb1.SemGestacion < 0 then 'MAL REGISTRO' \n"
        + "when ((tb1.SemGestacion >= 0 and tb1.SemGestacion < 4) or (tb1.SemGestacion = 4 and tb1.DiaGestacion = 0)) then 'ANTES DE 5° MES' \n"
        + "when ((tb1.SemGestacion >= 4 and tb1.SemGestacion < 8) or (tb1.SemGestacion = 8 and tb1.DiaGestacion = 0)) then 'ANTES DE 5° MES' \n"
        + "when ((tb1.SemGestacion >= 8 and tb1.SemGestacion < 12) or (tb1.SemGestacion = 12 and tb1.DiaGestacion = 0)) then 'ANTES DE 5° MES' \n"
        + "when ((tb1.SemGestacion >= 12 and tb1.SemGestacion < 16) or (tb1.SemGestacion = 16 and tb1.DiaGestacion = 0)) then 'ANTES DE 5° MES' \n"
        + "when (tb1.SemGestacion >= 48 and tb1.DiaGestacion > 0) then 'MÁS DE 1 AÑO' \n"
		+ "else 'MIGRAR' end as Causa \n"
        + ",cr.IdCorresponsabilidadMadre \n"
        + ",case cast(cr.FechaUltimoParto as date) when '1900-01-01' then null \n"
        + "else cast(cr.FechaUltimoParto as date) end as FUP \n"
        + ",cr.TallaCm,upper(cr.Embarazo) as Embarazo \n"
        + "from (select tbX.Id, tbX.IdMadre,tbX.IdMadreSUPPV,tbX.NroCoincidencias, \n"
        + "case when tbX.DiaGestacion < 0  then tbX.SemGestacion - 1 else tbX.SemGestacion end as SemGestacion, \n"
        + "case when tbX.DiaGestacion < 0  then 7 + tbX.DiaGestacion else tbX.DiaGestacion end as DiaGestacion \n"
        + ",tbX.NroEmbarazo,tbX.FUM,tbX.ARO \n"
        + ",case mun.TipoArea when 1 then 'URBANO' when 2 then 'RURAL' end as TipoPaquete \n"
        + ",tbX.NroPaquete,tbX.NroFormulario,tbX.FechaControl as FechaControlMedico \n"
        + ",case mun.TipoArea when 1 then cast(DATEADD(day, 44, tbX.FechaControl) as date) \n"
        + "when 2 then cast(DATEADD(day, 89, tbX.FechaControl) as date) end as FechaVigencia \n"
        + ",es.Codigo as CodigoEstablecimiento \n"
        + ",case when patindex('% %', ltrim(rtrim(med.[DocumentoIdentidad]))) > 0 \n"
        + "then ltrim(rtrim(SUBSTRING(ltrim(rtrim(med.[DocumentoIdentidad])), 1,patindex('% %', ltrim(rtrim(med.[DocumentoIdentidad])))))) \n"
        + "else ltrim(rtrim(med.[DocumentoIdentidad])) end as DocumentoIdentidadMedico \n"
        + "from (select hb.Id, sup.IdMadre,hb.IdMadreSUPPV, \n"
        + "case when hb.FechaControl is not null then CAST(hb.FechaControl AS DATE) \n"
        + "else CAST(hb.FechaHabilitacion AS DATE) end as FechaControl, \n"
        + "sup.NroEmbarazo,cast(sup.FUM as date) as FUM,case when sup.ARO is not null then sup.ARO else 0 end as ARO, \n"
        + "hb.UsuarioRegistro,sup.IdEstablecimientoSalud,hb.EstadoRegistro,sup.migrado,hb.NroPaquete,SUP.NroFormulario, \n"
        + "case when hb.FechaControl is not null then datediff(WEEK, sup.FUM, hb.FechaControl) \n"
        + "else datediff(WEEK, sup.FUM, hb.[FechaHabilitacion]) end as SemGestacion, \n"
        + "case when hb.FechaControl is not null \n"
        + "then datediff(day,DATEADD(WEEK, datediff(WEEK, sup.FUM, hb.FechaControl), sup.FUM), hb.FechaControl) \n"
        + "else datediff(day,DATEADD(WEEK, datediff(WEEK, sup.FUM, hb.[FechaHabilitacion]), sup.FUM), hb.[FechaHabilitacion]) \n"
        + "end as DiaGestacion \n"
        + ",(select count(*) from dbo.CorresponsabilidadMadres x inner join dbo.CorresponsabilidadMadres_Detalle y \n"
        + "on x.Id = y.IdCorresponsabilidadMadre where x.IdTipoSalidaMadre != 9 \n"
        + "and x.IdMadre = sup.IdMadre and cast(x.FechaUltimaMenstruacion as date) = cast(sup.FUM as date)) as NroCoincidencias \n"
        + "from [dbo].Madres_SUPPV sup inner join [dbo].Habilitacion_SUPPV hb on sup.Id = hb.IdMadreSUPPV \n"
        + ") tbX inner join dbo.Users us \n"
        + "on tbX.UsuarioRegistro = us.UserName inner join dbo.Medicos med \n"
        + "on us.IdUserRelation = med.Id inner join [dbo].[EstablecimientosSalud] es \n"
        + "on tbX.IdEstablecimientoSalud = es.Id inner join dbo.Municipios mun \n"
        + "on es.IdMunicipio = mun.Id \n"
        + "where tbX.EstadoRegistro != 2 and tbX.UsuarioRegistro !='undefined' \n"
        + "and mun.TipoArea is not null and med.[DocumentoIdentidad] not in('','0','00000','0000','0000003') \n"
        + "and tbX.migrado = 0 \n"
        + ") tb1 left join ( \n"
        + "select x.IdMadre,y.IdCorresponsabilidadMadre,x.FechaUltimaMenstruacion,x.FechaUltimoParto,x.IdTipoSalidaMadre,y.Embarazo,y.TallaCm \n"
        + "from dbo.CorresponsabilidadMadres x inner join dbo.CorresponsabilidadMadres_Detalle y \n"
        + "on x.Id = y.IdCorresponsabilidadMadre where x.IdTipoSalidaMadre != 9 \n"
        + ") cr on tb1.IdMadre = cr.IdMadre and tb1.FUM = cr.FechaUltimaMenstruacion \n"
        + "where tb1.IdMadre = :id order by tb1.FUM, tb1.NroPaquete"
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
