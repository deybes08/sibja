package bo.gob.bja.pbja.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entitiesSecondary.CorresponsabilidadSuppv;

public interface ICorresponsabilidadSuppvDao extends JpaRepository<CorresponsabilidadSuppv, Long>{
    
    @Query(value = "select cr.Id,cr.NumeroEmbarazo,cast(cr.FechaInscripcion as date) as FechaInscripcion \n" 
		+ ",cast(cr.FechaUltimaMenstruacion as date) as FechaUltimaMenstruacion \n" 
        + ",case cr.FechaUltimoParto \n" 
        + "when '' then '' when null then '' when '1900-01-01' then '' \n" 
        + "else convert(varchar(10),cast(cr.FechaUltimoParto as date)) end FechaUltimoParto \n" 
        + ", crd.TallaCm, upper(crd.Embarazo) as TipoEmbarazo, cmd.ARO \n" 
		+ ",case cm.NumeroControl when 5 then 'CP'	else 'CPN0' + convert(varchar,cm.NumeroControl) \n"
		+ "end as UltimoControl, cast(cm.FechaControlReal as date) as FechaUltimoControl \n"
		+ "from BJACENTRAL.dbo.Familias fa inner join BJACENTRAL.dbo.GruposFamiliares gf \n"
        + "on fa.Id = gf.IdFamilia inner join BJACENTRAL.dbo.Madres ma \n"
        + "on gf.IdMadre = ma.Id inner join BJACENTRAL.dbo.CorresponsabilidadMadres cr \n"
        + "on ma.Id = cr.IdMadre inner join BJACENTRAL.dbo.CorresponsabilidadMadres_Detalle crd \n"
        + "on cr.Id = crd.IdCorresponsabilidadMadre and cr.IdMadre = crd.IdMadre inner join BJACENTRAL.dbo.ControlMadres cm \n"
        + "on cr.Id = cm.IdCorresponsabilidadMadre inner join BJACENTRAL.dbo.ControlMadres_Detalle cmd \n"
        + "on cm.Id = cmd.IdControlMadre and cm.IdMadre = cmd.IdMadre \n"
        + "where fa.EstadoRegistro != 2 and gf.EstadoRegistro != 2 and ma.EstadoRegistro != 2 and crd.EstadoRegistro != 2 and cmd.EstadoRegistro!=2 \n"
        + "and cr.IdTipoSalidaMadre = 1 and cm.PesoKg != 0 and cm.TallaCm != 0 and cm.NumeroControl not in (5,6) \n"
		+ "and exists (select 1 from BJACENTRAL..GruposFamiliares g where IdFamilia=gf.IdFamilia and EstadoRegistro!=2	and TitularPagoVigente = 1) \n"
        + "and convert(date,(select distinct max(co.fechacontrolreal) \n"
        + "from BJACENTRAL..CorresponsabilidadMadres cm inner join BJACENTRAL..ControlMadres co \n"
        + "on cm.id = co.IdCorresponsabilidadMadre \n"
        + "where cm.Id = cr.Id and (co.PesoKg != 0 and co.TallaCm != 0) \n"
        + "and co.NumeroControl not in (5,6))) = convert(date,cm.FechaControlReal) \n"
        + "and DateDiff(Month, cr.FechaUltimaMenstruacion, GETDATE() + 1) between 5 and 9 \n"
        + "and ma.Id = :id"
        , nativeQuery = true)
        List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(Long id);
}
