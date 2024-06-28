package bo.gob.bja.suppv.daoSecondary;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.GestanteSuppv;

public interface IGestanteSuppvDao extends JpaRepository<GestanteSuppv, Long> {

        @Query(value = "select distinct 'MADRE' as tipo,ma.Id,ma.PrimerApellido,ma.SegundoApellido,ma.TercerApellido,ma.PrimerNombre,ma.SegundoNombre,ma.TercerNombre \n"
                        + ",case patindex('e-%',ma.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',ma.[DocumentoIdentidad]) when 0 then ma.[DocumentoIdentidad] \n"
                        + "else left(ma.[DocumentoIdentidad],patindex('%-%',ma.[DocumentoIdentidad]) - 1) end \n"
                        + "when 1 then ma.[DocumentoIdentidad] end as DocumentoIdentidad \n"
                        + ",case patindex('e-%',ma.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',ma.[DocumentoIdentidad]) when 0 then '' \n"
                        + "else substring(ma.[DocumentoIdentidad], patindex('%-%',ma.[DocumentoIdentidad]) + 1,2) end \n"
                        + "when 1 then '' end as Complemento ,case dep.Codigo \n"
                        + "when '01' then 'CH' when '02' then 'LP' when '03' then 'CB' when '04' then 'OR' \n"
                        + "when '05' then 'PT' when '06' then 'TJ' when '07' then 'SC' when '08' then 'BE' \n"
                        + "when '09' then 'PD' when '10' then 'EXT'  when '99' then 'QR' else '' end as Expedido \n"
                        + ",cast(ma.FechaNacimiento as date) as FechaNacimiento,ma.Defuncion,ma.Email,ma.Celular,ma.CodigoUnico \n"
                        + ",case patindex('e-%',[DocumentoIdentidad]) when 0 then [IdLugarExpedido] when 1 then 2 end as IdLugarExpedido \n"
                        + ",ma.LocalidadNacimiento \n"
                        + "from BJACENTRAL.dbo.Familias fa inner join BJACENTRAL.dbo.GruposFamiliares gf \n"
                        + "on fa.Id = gf.IdFamilia inner join BJACENTRAL.dbo.Madres ma \n"
                        + "on gf.IdMadre = ma.Id inner join BJACENTRAL.dbo.CorresponsabilidadMadres cr \n"
                        + "on ma.Id = cr.IdMadre inner join BJACENTRAL.dbo.ControlMadres cm \n"
                        + "on cr.Id = cm.IdCorresponsabilidadMadre left join [BJACENTRAL].[dbo].Departamentos dep \n"
                        + "on (case patindex('e-%',ma.[DocumentoIdentidad]) when 0 then ma.[IdLugarExpedido] when 1 then 2 end) = dep.Id \n"
                        + "where fa.EstadoRegistro != 2 and gf.EstadoRegistro != 2 and ma.EstadoRegistro != 2 \n"
                        + "and cm.PesoKg != 0 and cm.TallaCm != 0 and cm.NumeroControl not in (5,6) \n"
                        + "and exists (select 1 from BJACENTRAL..GruposFamiliares g where IdFamilia=gf.IdFamilia and EstadoRegistro!=2	and TitularPagoVigente = 1) \n"
                        + "and convert(date,(select distinct max(co.fechacontrolreal) \n"
                        + "from BJACENTRAL..CorresponsabilidadMadres cm inner join BJACENTRAL..ControlMadres co \n"
                        + "on cm.id = co.IdCorresponsabilidadMadre \n"
                        + "where cm.Id = cr.Id and (co.PesoKg != 0 and co.TallaCm != 0) \n"
                        + "and co.NumeroControl not in (5,6))) = convert(date,cm.FechaControlReal) \n"
                        /// + "and DateDiff(Month, cr.FechaUltimaMenstruacion, GETDATE() + 1) > 5 \n"
                        + "and ma.DocumentoIdentidad = :documento and cast(ma.FechaNacimiento as date) = :nacimiento", nativeQuery = true)
        List<GestanteSuppv> buscaDatosPersonaGestanteBja(String documento, Date nacimiento);

        @Query(value = "select distinct 'MADRE' as tipo,ma.Id,ma.PrimerApellido,ma.SegundoApellido,ma.TercerApellido,ma.PrimerNombre,ma.SegundoNombre,ma.TercerNombre \n"
                        + ",case patindex('e-%',ma.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',ma.[DocumentoIdentidad]) when 0 then ma.[DocumentoIdentidad] \n"
                        + "else left(ma.[DocumentoIdentidad],patindex('%-%',ma.[DocumentoIdentidad]) - 1) end \n"
                        + "when 1 then ma.[DocumentoIdentidad] end as DocumentoIdentidad \n"
                        + ",case patindex('e-%',ma.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',ma.[DocumentoIdentidad]) when 0 then '' \n"
                        + "else substring(ma.[DocumentoIdentidad], patindex('%-%',ma.[DocumentoIdentidad]) + 1,2) end \n"
                        + "when 1 then '' end as Complemento ,case dep.Codigo \n"
                        + "when '01' then 'CH' when '02' then 'LP' when '03' then 'CB' when '04' then 'OR' \n"
                        + "when '05' then 'PT' when '06' then 'TJ' when '07' then 'SC' when '08' then 'BE' \n"
                        + "when '09' then 'PD' when '10' then 'EXT'  when '99' then 'QR' else '' end as Expedido \n"
                        + ",cast(ma.FechaNacimiento as date) as FechaNacimiento,ma.Defuncion,ma.Email,ma.Celular, ma.CodigoUnico \n"
                        + ",case patindex('e-%',[DocumentoIdentidad]) when 0 then [IdLugarExpedido] when 1 then 2 end as IdLugarExpedido \n"
                        + ",ma.LocalidadNacimiento \n"
                        + "from BJACENTRAL.dbo.Familias fa inner join BJACENTRAL.dbo.GruposFamiliares gf \n"
                        + "on fa.Id = gf.IdFamilia inner join BJACENTRAL.dbo.Madres ma \n"
                        + "on gf.IdMadre = ma.Id left join [BJACENTRAL].[dbo].Departamentos dep \n"
                        + "on ma.IdLugarExpedido = dep.Id where fa.EstadoRegistro != 2 and gf.EstadoRegistro != 2 and ma.EstadoRegistro != 2 \n"
                        + "and exists ( \n"
                        + "select 1 from [BJACENTRAL].[dbo].GruposFamiliares g inner join [BJACENTRAL].[dbo].Menores m \n"
                        + "on g.IdMenor = m.Id inner join [BJACENTRAL].[dbo].CorresponsabilidadMenores cr \n"
                        + "on m.Id = cr.IdMenor inner join [BJACENTRAL].[dbo].ControlMenores cm \n"
                        + "on cr.Id = cm.IdCorresponsabilidadMenor \n"
                        + "where gf.IdFamilia = IdFamilia and cm.PesoKg != 0 and cm.TallaCm != 0 \n"
                        + "and g.EstadoRegistro != 2 and m.EstadoRegistro != 2 and cr.IdTipoSalidaMenor = 1 \n"
                        + "and DateDiff(year, m.FechaNacimiento, GETDATE() + 1) <= 2 \n"
                        + "and convert(date,(select max(co1.fechacontrolreal) \n"
                        + "from [BJACENTRAL].[dbo].CorresponsabilidadMenores cm1 inner join [BJACENTRAL].[dbo].ControlMenores co1 \n"
                        + "on cm1.id = co1.IdCorresponsabilidadMenor \n"
                        + "where cm1.Id = cr.Id and (co1.PesoKg != 0 and co1.TallaCm != 0) ) \n"
                        + ") = convert(date,cm.FechaControlReal)) \n"
                        + "and ma.DocumentoIdentidad = :documento and cast(ma.FechaNacimiento as date) = :nacimiento", nativeQuery = true)
        List<GestanteSuppv> buscaDatosPersonaGestanteBjaPic(String documento, Date nacimiento);

        @Query(value = "select distinct 'TITULAR' as tipo,tu.Id,tu.PrimerApellido,tu.SegundoApellido,tu.TercerApellido,tu.PrimerNombre,tu.SegundoNombre,tu.TercerNombre \n"
                        + ",case patindex('e-%',tu.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',tu.[DocumentoIdentidad]) when 0 then tu.[DocumentoIdentidad] \n"
                        + "else left(tu.[DocumentoIdentidad],patindex('%-%',tu.[DocumentoIdentidad]) - 1) end \n"
                        + "when 1 then tu.[DocumentoIdentidad] end as DocumentoIdentidad \n"
                        + ",case patindex('e-%',tu.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',tu.[DocumentoIdentidad]) when 0 then '' \n"
                        + "else substring(tu.[DocumentoIdentidad], patindex('%-%',tu.[DocumentoIdentidad]) + 1,2) end \n"
                        + "when 1 then '' end as Complemento ,case dep.Codigo \n"
                        + "when '01' then 'CH' when '02' then 'LP' when '03' then 'CB' when '04' then 'OR' \n"
                        + "when '05' then 'PT' when '06' then 'TJ' when '07' then 'SC' when '08' then 'BE' \n"
                        + "when '09' then 'PD' when '10' then 'EXT'  when '99' then 'QR' else '' end as Expedido \n"
                        + ",cast(tu.FechaNacimiento as date) as FechaNacimiento,tu.Defuncion,tu.Email,tu.Celular, tu.CodigoUnico \n"
                        + ",case patindex('e-%',[DocumentoIdentidad]) when 0 then [IdLugarExpedido] when 1 then 2 end as IdLugarExpedido \n"
                        + ",tu.LocalidadNacimiento \n"
                        + "from BJACENTRAL.dbo.Familias fa inner join BJACENTRAL.dbo.GruposFamiliares gf \n"
                        + "on fa.Id = gf.IdFamilia inner join BJACENTRAL.dbo.Tutores tu \n"
                        + "on gf.IdTutor = tu.Id left join [BJACENTRAL].[dbo].Departamentos dep \n"
                        + "on tu.IdLugarExpedido = dep.Id where fa.EstadoRegistro != 2 and gf.EstadoRegistro != 2 and tu.EstadoRegistro != 2 \n"
                        + "and tu.Sexo = 'F' and gf.TitularPagoVigente = 1 and gf.IdTipoParentesco = 1 \n"
                        + "and not exists ( \n"
                        + "select 1 from [BJACENTRAL].[dbo].GruposFamiliares g inner join [BJACENTRAL].[dbo].Madres m \n"
                        + "on g.IdMadre = m.Id where g.IdFamilia = gf.IdFamilia \n"
                        + "and g.EstadoRegistro != 2 and m.EstadoRegistro != 2 \n"
                        + ") and exists ( \n"
                        + "select 1 from [BJACENTRAL].[dbo].GruposFamiliares g inner join [BJACENTRAL].[dbo].Menores m \n"
                        + "on g.IdMenor = m.Id inner join [BJACENTRAL].[dbo].CorresponsabilidadMenores cr \n"
                        + "on m.Id = cr.IdMenor inner join [BJACENTRAL].[dbo].ControlMenores cm \n"
                        + "on cr.Id = cm.IdCorresponsabilidadMenor	where gf.IdFamilia = IdFamilia \n"
                        + "and g.EstadoRegistro != 2 and m.EstadoRegistro != 2 and cr.IdTipoSalidaMenor = 1 \n"
                        + "and DateDiff(year, m.FechaNacimiento, GETDATE() + 1) <= 2 \n"
                        + "and convert(date,(select max(co1.fechacontrolreal) \n"
                        + "from [BJACENTRAL].[dbo].CorresponsabilidadMenores cm1 inner join [BJACENTRAL].[dbo].ControlMenores co1 \n"
                        + "on cm1.id = co1.IdCorresponsabilidadMenor \n"
                        + "where cm1.Id = cr.Id and (co1.PesoKg != 0 and co1.TallaCm != 0)) \n"
                        + ") = convert(date,cm.FechaControlReal)) \n"
                        + "and tu.DocumentoIdentidad = :documento and cast(tu.FechaNacimiento as date) = :nacimiento", nativeQuery = true)
        List<GestanteSuppv> buscaDatosPersonaTitularGestantePic(String documento, Date nacimiento);

        @Query(value = "select xtb.tipo + ' ELEGIBLE' as Tipo,xtb.Id,xtb.PrimerApellido,xtb.SegundoApellido,xtb.TercerApellido,xtb.PrimerNombre,xtb.SegundoNombre,xtb.TercerNombre \n"
                        + ",case patindex('e-%',xtb.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',xtb.[DocumentoIdentidad]) when 0 then xtb.[DocumentoIdentidad] \n"
                        + "else left(xtb.[DocumentoIdentidad],patindex('%-%',xtb.[DocumentoIdentidad]) - 1) end \n"
                        + "when 1 then xtb.[DocumentoIdentidad] end as DocumentoIdentidad \n"
                        + ",case patindex('e-%',xtb.[DocumentoIdentidad]) \n"
                        + "when 0 then \n"
                        + "case patindex('%-%',xtb.[DocumentoIdentidad]) when 0 then '' \n"
                        + "else substring(xtb.[DocumentoIdentidad], patindex('%-%',xtb.[DocumentoIdentidad]) + 1,2) end \n"
                        + "when 1 then '' end as Complemento ,case dep.Codigo \n"
                        + "when '01' then 'CH' when '02' then 'LP' when '03' then 'CB' when '04' then 'OR' \n"
                        + "when '05' then 'PT' when '06' then 'TJ' when '07' then 'SC' when '08' then 'BE' \n"
                        + "when '09' then 'PD' when '10' then 'EXT'  when '99' then 'QR' else '' end as Expedido \n"
                        + ",cast(xtb.FechaNacimiento as date) as FechaNacimiento,xtb.Defuncion,xtb.Email,xtb.Celular,xtb.CodigoUnico \n"
                        + ",case patindex('e-%',[DocumentoIdentidad]) when 0 then [IdLugarExpedido] when 1 then 2 end as IdLugarExpedido \n"
                        + ",xtb.LocalidadNacimiento \n"
                        + "from ( \n"
                        + "select 'MADRE' as tipo,ma.Id,ma.PrimerApellido,ma.SegundoApellido,ma.TercerApellido,ma.PrimerNombre,ma.SegundoNombre,ma.TercerNombre \n"
                        + ",ma.[DocumentoIdentidad], ma.FechaNacimiento,ma.Defuncion,ma.Email,ma.Celular,ma.IdLugarExpedido,ma.CodigoUnico,ma.LocalidadNacimiento \n"
                        + "from BJACENTRAL.dbo.Familias fa inner join BJACENTRAL.dbo.GruposFamiliares gf \n"
                        + "on fa.Id = gf.IdFamilia inner join BJACENTRAL.dbo.Madres ma \n"
                        + "on gf.IdMadre = ma.Id where fa.EstadoRegistro != 2 and gf.EstadoRegistro != 2 and ma.EstadoRegistro != 2 \n"
                        + "and ma.DocumentoIdentidad = :documento and ma.FechaNacimiento = :nacimiento \n"
                        + "union all \n"
                        + "select 'TITULAR' as tipo,tu.Id,tu.PrimerApellido,tu.SegundoApellido,tu.TercerApellido,tu.PrimerNombre,tu.SegundoNombre,tu.TercerNombre \n"
                        + ",tu.[DocumentoIdentidad], tu.FechaNacimiento,tu.Defuncion,tu.Email,tu.Celular,tu.IdLugarExpedido,tu.CodigoUnico,tu.LocalidadNacimiento \n"
                        + "from BJACENTRAL.dbo.Familias fa inner join BJACENTRAL.dbo.GruposFamiliares gf \n"
                        + "on fa.Id = gf.IdFamilia inner join BJACENTRAL.dbo.Tutores tu \n"
                        + "on gf.IdTutor = tu.Id where fa.EstadoRegistro != 2 and gf.EstadoRegistro != 2 and tu.EstadoRegistro != 2 \n"
                        + "and tu.Sexo = 'F' and gf.TitularPagoVigente = 1 \n"
                        + "and tu.DocumentoIdentidad = :documento and cast(tu.FechaNacimiento as date) = :nacimiento \n"
                        + ") xtb left join [BJACENTRAL].[dbo].Departamentos dep \n"
                        + "on xtb.IdLugarExpedido = dep.Id", nativeQuery = true)
        List<GestanteSuppv> buscaDatosPersonaElegible(String documento, Date nacimiento);

        @Query(value = "exec BJACENTRAL.dbo.paDev_Nueva_BeneficiariaSuppv :documento, :nacimiento", nativeQuery = true)
        List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento);

        @Modifying
        @Transactional
        @Query(value = "update BJACENTRAL.dbo.Madres set PrimerNombre = :primerNombre, SegundoNombre = :segundoNombre, TercerNombre = :tercerNombre,\n"
                        + "PrimerApellido = :primerApellido, SegundoApellido = :segundoApellido, TercerApellido = :tercerApellido,\n"
                        + "NombreCompleto = CONCAT(:primerNombre,' ',:segundoNombre,' ',:tercerNombre,' ',:primerApellido,' ',:segundoApellido,' ',:tercerApellido), \n"
                        + "DocumentoIdentidad = :nroDocumento, FechaNacimiento = :fechaNacimiento\n"
                        + "where DocumentoIdentidad = :nroDocumento ;\n"
                        + "update BJACENTRAL.dbo.Tutores set PrimerNombre = :primerNombre, SegundoNombre = :segundoNombre, TercerNombre = :tercerNombre,\n"
                        + "PrimerApellido = :primerApellido, SegundoApellido = :segundoApellido, TercerApellido = :tercerApellido,\n"
                        + "NombreCompleto = CONCAT(:primerNombre,' ',:segundoNombre,' ',:tercerNombre,' ',:primerApellido,' ',:segundoApellido,' ',:tercerApellido), \n"
                        + "DocumentoIdentidad = :nroDocumento, FechaNacimiento = :fechaNacimiento\n"
                        + "where DocumentoIdentidad = :nroDocumento ;", nativeQuery = true)
        void updateDataBeneficiaria(String primerNombre, String segundoNombre, String tercerNombre,
                        String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
                        String nroDocumento);

        @Modifying
        @Transactional
        @Query(value = "update \n"
                        + "    BJACENTRAL.dbo.Madres \n"
                        + "set \n"
                        + "    PrimerNombre = :primerNombre, \n"
                        + "    SegundoNombre = :segundoNombre, \n"
                        + "    TercerNombre = :tercerNombre, \n"
                        + "    PrimerApellido = :primerApellido, \n"
                        + "    SegundoApellido = :segundoApellido, \n"
                        + "    TercerApellido = :tercerApellido, \n"
                        + "    NombreCompleto = CONCAT(:primerNombre, ' ',:segundoNombre, ' ',:tercerNombre, ' ',:primerApellido, ' ',:segundoApellido, ' ',:tercerApellido), \n"
                        + "    DocumentoIdentidad = :nroDocumento, \n"
                        + "    FechaNacimiento = :fechaNacimiento, \n"
                        + "    TipoDocumentoIdentidad = :tipoDocumentoIdentidad, \n"
                        + "    IdLugarExpedido = :idLugarExpedido, \n"
                        + "    Celular = :celular, \n"
                        + "    IdEstadoCivil = :idEstadoCivil \n"
                        + "where \n"
                        + "    DocumentoIdentidad = :nroDocumento ; \n"
                        + "update \n"
                        + "    BJACENTRAL.dbo.Tutores \n"
                        + "set \n"
                        + "    PrimerNombre = :primerNombre, \n"
                        + "    SegundoNombre = :segundoNombre, \n"
                        + "    TercerNombre = :tercerNombre, \n"
                        + "    PrimerApellido = :primerApellido, \n"
                        + "    SegundoApellido = :segundoApellido, \n"
                        + "    TercerApellido = :tercerApellido, \n"
                        + "    NombreCompleto = CONCAT(:primerNombre, ' ',:segundoNombre, ' ',:tercerNombre, ' ',:primerApellido, ' ',:segundoApellido, ' ',:tercerApellido), \n"
                        + "    DocumentoIdentidad = :nroDocumento, \n"
                        + "    FechaNacimiento = :fechaNacimiento, \n"
                        + "    TipoDocumentoIdentidad = :tipoDocumentoIdentidad, \n"
                        + "    IdLugarExpedido = :idLugarExpedido, \n"
                        + "    Sexo = :sexo, \n"
                        + "    Celular = :celular, \n"
                        + "    IdEstadoCivil = :idEstadoCivil \n"
                        + "where \n"
                        + "    DocumentoIdentidad = :nroDocumento ;", nativeQuery = true)
        void updateDataBeneficiariaBJA(String primerNombre, String segundoNombre, String tercerNombre,
                        String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
                        String nroDocumento, Long tipoDocumentoIdentidad, Long idLugarExpedido, String sexo,
                        String celular, Integer idEstadoCivil);

        @Modifying
        @Transactional
        @Query(value = "update BJACENTRAL.dbo.Madres set PrimerNombre = :primerNombre, SegundoNombre = :segundoNombre, TercerNombre = :tercerNombre,\n"
                        + "PrimerApellido = :primerApellido, SegundoApellido = :segundoApellido, TercerApellido = :tercerApellido,\n"
                        + "NombreCompleto = CONCAT(:primerNombre,' ',:segundoNombre,' ',:tercerNombre,' ',:primerApellido,' ',:segundoApellido,' ',:tercerApellido), \n"
                        + "DocumentoIdentidad = :numeroDocumento, FechaNacimiento = :fechaNacimiento,IdLugarExpedido=:expedicion\n"
                        + "where DocumentoIdentidad = :ci ;\n"
                        + "update BJACENTRAL.dbo.Tutores set PrimerNombre = :primerNombre, SegundoNombre = :segundoNombre, TercerNombre = :tercerNombre,\n"
                        + "PrimerApellido = :primerApellido, SegundoApellido = :segundoApellido, TercerApellido = :tercerApellido,\n"
                        + "NombreCompleto = CONCAT(:primerNombre,' ',:segundoNombre,' ',:tercerNombre,' ',:primerApellido,' ',:segundoApellido,' ',:tercerApellido), \n"
                        + "DocumentoIdentidad = :numeroDocumento, FechaNacimiento = :fechaNacimiento, IdLugarExpedido = :expedicion \n"
                        + "where DocumentoIdentidad = :ci ;", nativeQuery = true)
        void updateDataBeneficiaria(String primerNombre, String segundoNombre, String tercerNombre,
                        String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
                        String numeroDocumento, Long expedicion, String ci);

}
