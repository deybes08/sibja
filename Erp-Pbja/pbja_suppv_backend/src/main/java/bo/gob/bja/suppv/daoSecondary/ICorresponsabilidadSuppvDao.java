package bo.gob.bja.suppv.daoSecondary;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICorresponsabilidadSuppvDao extends JpaRepository<CorresponsabilidadesSuppv, Long> {

    @Query(value = "select cm.IdMadre, cm.NumeroEmbarazo, cm.FechaRegistro, cm.FechaUltimaMenstruacion, \n"
            + "case when cm.FechaUltimoParto='1900-01-01 00:00:00.000' or cm.FechaUltimoParto = '' then null \n"
            + "else cm.FechaUltimoParto end as FechaUltimoParto,\n"
            + "cm.CodigoBeneficiario,\n"
            + "cm.Id, cm.TipoInscripcionMadre, cmd.Embarazo, cmd.TallaCm, \n"
            + "(select TOP 1 cmd2.ARO from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo \n"
            + "where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.EstadoRegistro!=2) as ARO ,\n"
            + "(select TOP 1 CONCAT(tc.Codigo, '-', tc.Descripcion) from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo \n"
            + "where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.ARO= 1 and cmd2.EstadoRegistro!=2) as diagnostico \n"
            + "\n"
            + "from CorresponsabilidadMadres cm join CorresponsabilidadMadres_Detalle cmd on cm.Id = cmd.IdCorresponsabilidadMadre  \n"
            + "\n"
            + "where \n"
            + "cm.IdMadre = :id and\n"
            + "cm.EstadoRegistro !=2 and cmd.EstadoRegistro !=2 \n"
            + "and YEAR(cm.FechaUltimaMenstruacion) >=  (YEAR(GETDATE()))-1",
            nativeQuery = true)
    List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id);
}
