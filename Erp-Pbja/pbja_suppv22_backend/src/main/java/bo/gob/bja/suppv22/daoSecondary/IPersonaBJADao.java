package bo.gob.bja.suppv22.daoSecondary;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entitiesSecondary.PersonaBJA;

public interface IPersonaBJADao extends JpaRepository<PersonaBJA, Long>{
    
    @Query(value = "SELECT TB.Tipo,tb.Id,tb.PrimerApellido,tb.SegundoApellido,tb.TercerApellido,tb.PrimerNombre, \n" 
		+ "tb.SegundoNombre,tb.TercerNombre,tb.Documento as DocumentoIdentidad,tb.Complemento, \n" 
		+ "case dep.Codigo \n" 
		+ "when '01' then 'CH' when '02' then 'LP' when '03' then 'CB' when '04' then 'OR' \n"
		+ "when '05' then 'PT' when '06' then 'TJ' when '07' then 'SC' when '08' then 'BE' \n"
		+ "when '09' then 'PD' when '10' then 'EXT'  when '99' then 'QR' else '' end as Expedido \n"
		+ ",cast(tb.FechaNacimiento as date) as FechaNacimiento,tb.Defuncion,tb.Email,tb.Celular,tb.CodigoUnico,tb.Sexo \n"
		+ "from ( \n"
		+ "SELECT 'MADRE' as Tipo, [Madres].Id,[PrimerApellido],[SegundoApellido],[TercerApellido] \n"
        + ",[PrimerNombre],[SegundoNombre],[TercerNombre],[DocumentoIdentidad] \n"
        + ",case patindex('e-%',[DocumentoIdentidad]) \n"
        + "when 0 then  \n"
        + "case patindex('%-%',[DocumentoIdentidad]) when 0 then [DocumentoIdentidad] \n"
        + "else left([DocumentoIdentidad],patindex('%-%',[DocumentoIdentidad]) - 1) end  \n"
        + "when 1 then [DocumentoIdentidad] end as Documento \n"
        + ",case patindex('e-%',[DocumentoIdentidad]) \n"
        + "when 0 then  \n"
        + "case patindex('%-%',[DocumentoIdentidad]) when 0 then '' \n"
        + "else substring([DocumentoIdentidad], patindex('%-%',[DocumentoIdentidad]) + 1,2) end \n"
        + "when 1 then '' end as Complemento \n"
        + ",case patindex('e-%',[DocumentoIdentidad]) when 0 then [IdLugarExpedido] when 1 then 2 end as IdLugarExpedido \n"
        + ",[FechaNacimiento],[Defuncion],[Email],[Celular],[CodigoUnico],'F' as Sexo \n"
        + "FROM [BJACENTRAL].[dbo].[Madres] \n"
        + "inner join ( \n"
        + "select distinct cr.IdMadre from [BJACENTRAL].[dbo].CorresponsabilidadMadres cr inner join [BJACENTRAL].[dbo].ControlMadres ct \n"
        + "on cr.Id = ct.IdCorresponsabilidadMadre where cr.IdTipoSalidaMadre != 9 and ct.TallaCm != 0 and ct.PesoKg != 0 \n"
        + ") tbX \n"
        + "on [Madres].Id = tbX.IdMadre \n"
        + "where EstadoRegistro != 2 and ([DocumentoIdentidad] != '0' and [DocumentoIdentidad] != '') \n"
        + "union all \n"
        + "SELECT 'TITULAR' as Tipo,Id,[PrimerApellido],[SegundoApellido],[TercerApellido] \n"
        + ",[PrimerNombre],[SegundoNombre],[TercerNombre],[DocumentoIdentidad] \n"
        + ",case patindex('e-%',[DocumentoIdentidad]) \n"
        + "when 0 then  \n"
        + "case patindex('%-%',[DocumentoIdentidad]) when 0 then [DocumentoIdentidad] \n"
        + "else left([DocumentoIdentidad],patindex('%-%',[DocumentoIdentidad]) - 1) end  \n"
        + "when 1 then [DocumentoIdentidad] end as Documento \n"
        + ",case patindex('e-%',[DocumentoIdentidad]) \n"
        + "when 0 then \n"
        + "case patindex('%-%',[DocumentoIdentidad]) when 0 then '' \n"
        + "else substring([DocumentoIdentidad], patindex('%-%',[DocumentoIdentidad]) + 1,2) end \n"
        + "when 1 then '' end as Complemento \n"
        + ",case patindex('e-%',[DocumentoIdentidad]) when 0 then [IdLugarExpedido] when 1 then 2 end as IdLugarExpedido \n"
        + ",[FechaNacimiento],[Defuncion],[Email],[Celular],[CodigoUnico],Sexo \n"
        + "FROM [BJACENTRAL].[dbo].Tutores \n"
        + "where EstadoRegistro != 2 and ([DocumentoIdentidad] != '0' and [DocumentoIdentidad] != '') \n"
        + ") tb left join [BJACENTRAL].[dbo].Departamentos dep on tb.IdLugarExpedido = dep.Id \n"
        + "where tb.DocumentoIdentidad = :documento \n"
        + "and tb.FechaNacimiento = :nacimiento \n"
		+ "order by tb.[CodigoUnico]"
        , nativeQuery = true)
    List<PersonaBJA> buscaPersonaBja(String documento, Date nacimiento);
}
