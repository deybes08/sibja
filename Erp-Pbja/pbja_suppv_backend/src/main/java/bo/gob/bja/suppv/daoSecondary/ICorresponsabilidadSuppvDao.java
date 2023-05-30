package bo.gob.bja.suppv.daoSecondary;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;

public interface ICorresponsabilidadSuppvDao extends JpaRepository<CorresponsabilidadesSuppv, Long> {

    @Query(value = "select cm.IdMadre, cm.NumeroEmbarazo, cm.FechaRegistro, cm.FechaUltimaMenstruacion, \n"
            + "case when cm.FechaUltimoParto='1900-01-01 00:00:00.000' or cm.FechaUltimoParto = '' then null \n"
            + "else cm.FechaUltimoParto end as FechaUltimoParto,\n"
            + "cm.CodigoBeneficiario,\n"
            + "cm.Id, cm.TipoInscripcionMadre, cmd.Embarazo, cmd.TallaCm, cm.ARO \n"
            + "from CorresponsabilidadMadres cm join CorresponsabilidadMadres_Detalle cmd on cm.Id = cmd.IdCorresponsabilidadMadre  \n"
            + "where cm.IdMadre = :id and cm.EstadoRegistro !=2 and cmd.EstadoRegistro !=2 and YEAR(cm.FechaUltimaMenstruacion) >=2022 ",
            nativeQuery = true)
    List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id);
    
    @Query(value = "select cm.IdMadre, cm.NumeroEmbarazo, cm.FechaRegistro, cm.FechaUltimaMenstruacion, \n"
    		+ "case when cm.FechaUltimoParto='1900-01-01 00:00:00.000' or cm.FechaUltimoParto = '' then null \n"
    		+ "else cm.FechaUltimoParto end as FechaUltimoParto, cm.CodigoBeneficiario, cm.Id, cm.TipoInscripcionMadre, cmd.Embarazo, cmd.TallaCm, cm.ARO \n"
    		+ "from BJACENTRAL.dbo.CorresponsabilidadMadres cm \n"
    		+ "join BJACENTRAL.dbo.CorresponsabilidadMadres_Detalle cmd on cm.Id = cmd.IdCorresponsabilidadMadre  \n"
    		+ "where cm.IdMadre =  :id \n"
    		+ "and cast(cm.FechaUltimaMenstruacion as Date)  = :fum\n"
    		+ "and cm.NumeroEmbarazo = :numEmbarzo \n"
    		+ "and cm.EstadoRegistro !=2 \n"
    		+ "and cmd.EstadoRegistro !=2 ", nativeQuery = true)
    CorresponsabilidadesSuppv buscarCorresponsabilidadMadre(Long id, LocalDate fum, Integer numEmbarzo);
}
