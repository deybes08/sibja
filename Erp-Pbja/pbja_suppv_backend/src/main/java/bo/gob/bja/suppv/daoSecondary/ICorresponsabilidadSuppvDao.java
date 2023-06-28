package bo.gob.bja.suppv.daoSecondary;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;

public interface ICorresponsabilidadSuppvDao extends JpaRepository<CorresponsabilidadesSuppv, Long> {

    @Query(value = "select cm.IdMadre, cm.NumeroEmbarazo, cm.FechaRegistro, cm.FechaUltimaMenstruacion,  \n"
            + " case when cm.FechaUltimoParto='1900-01-01 00:00:00.000' or cm.FechaUltimoParto = '' then null  \n"
            + " else cm.FechaUltimoParto end as FechaUltimoParto, \n"
            + " cm.CodigoBeneficiario, \n"
            + " cm.Id, cm.TipoInscripcionMadre, cmd.Embarazo, cmd.TallaCm,  \n"
            + " (select TOP 1 cmd2.ARO from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo  \n"
            + " where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.EstadoRegistro!=2) as ARO , \n"
            + " (select TOP 1 CONCAT(tc.Codigo, '-', tc.Descripcion) from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo  \n"
            + " where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.ARO= 1 and cmd2.EstadoRegistro!=2) as diagnostico  \n"
            + " from CorresponsabilidadMadres cm \n"
            + " join CorresponsabilidadMadres_Detalle cmd on cm.Id = cmd.IdCorresponsabilidadMadre   \n"
            + " inner join (\n"
            + "    ---- casos 50 \n"
            + "   	select cm1.IdMadre , cm1.FechaUltimaMenstruacion, COUNT(*) cantidadad from CorresponsabilidadMadres cm1\n"
            + " 	where cm1.EstadoRegistro!=2 and cm1.IdMadre = :id \n"
            + "         and cm1.IdTipoSalidaMadre in (1)\n"
            + " 	group by cm1.IdMadre,cm1.FechaUltimaMenstruacion\n"
            + " 	having COUNT(*)=1\n"
            + " ) nocaso50 on nocaso50.IdMadre=cm.IdMadre and nocaso50.FechaUltimaMenstruacion=cm.FechaUltimaMenstruacion\n"
            + " where  \n"
            + " cm.IdMadre = :id\n"
            + " and  cm.EstadoRegistro !=2 and cmd.EstadoRegistro !=2  \n"
            + " and cm.IdTipoSalidaMadre in (1)\n"
            + " and YEAR(cm.FechaUltimaMenstruacion) >=  (YEAR(GETDATE()))-1",
            nativeQuery = true)
    List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id);
    
    @Query(value = "select cm.IdMadre, cm.NumeroEmbarazo, cm.FechaRegistro, cm.FechaUltimaMenstruacion, \n"
    		+ "case when cm.FechaUltimoParto='1900-01-01 00:00:00.000' or cm.FechaUltimoParto = '' then null \n"
    		+ "else cm.FechaUltimoParto end as FechaUltimoParto, cm.CodigoBeneficiario, cm.Id, cm.TipoInscripcionMadre, cmd.Embarazo, cmd.TallaCm, cm.ARO, \n"
            + " (select TOP 1 CONCAT(tc.Codigo, '-', tc.Descripcion) from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo  \n"
            + " where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.ARO= 1 and cmd2.EstadoRegistro!=2) as diagnostico  \n"
    		+ "from BJACENTRAL.dbo.CorresponsabilidadMadres cm \n"
    		+ "join BJACENTRAL.dbo.CorresponsabilidadMadres_Detalle cmd on cm.Id = cmd.IdCorresponsabilidadMadre  \n"
    		+ "where cm.IdMadre =  :id \n"
    		+ "and cast(cm.FechaUltimaMenstruacion as Date)  = :fum\n"
    		+ "and cm.NumeroEmbarazo = :numEmbarzo \n"
    		+ "and cm.EstadoRegistro !=2 \n"
    		+ "and cmd.EstadoRegistro !=2 ", nativeQuery = true)
    CorresponsabilidadesSuppv buscarCorresponsabilidadMadre(Long id, LocalDate fum, Integer numEmbarzo);
}
