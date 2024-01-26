package bo.gob.bja.suppv.daoSecondary;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;

public interface ICorresponsabilidadSuppvDao extends JpaRepository<CorresponsabilidadesSuppv, Long> {

    @Query(value = "select cm.IdMadre, cm.NumeroEmbarazo, cm.FechaRegistro, cm.FechaUltimaMenstruacion,   \n"
    		+ "              case when cm.FechaUltimoParto='1900-01-01 00:00:00.000' or cm.FechaUltimoParto = '' then null   \n"
    		+ "              else cm.FechaUltimoParto end as FechaUltimoParto,  \n"
    		+ "              cm.CodigoBeneficiario,  \n"
    		+ "              cm.Id, cm.TipoInscripcionMadre, cmd.Embarazo, cmd.TallaCm,   \n"
    		+ "              (select TOP 1 cmd2.ARO from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo   \n"
    		+ "              where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.EstadoRegistro!=2) as ARO ,  \n"
    		+ "              (select TOP 1 CONCAT(tc.Codigo, '-', tc.Descripcion) from ControlMadres_Detalle cmd2 inner join TB_CIE10 tc on cmd2.IdDiagnostico = tc.Codigo   \n"
    		+ "              where cmd2.IdCorresponsabilidadMadre= cm.Id and cmd2.ARO= 1 and cmd2.EstadoRegistro!=2) as diagnostico   \n"
    		+ "from CorresponsabilidadMadres cm\n"
    		+ "left join CorresponsabilidadMadres_Detalle cmd on cm.Id = cmd.IdCorresponsabilidadMadre\n"
    		+ "left join (\n"
    		+ "---- caso 50 mas de un FUM en dos embarazos\n"
    		+ "select corm.IdMadre , corm.id, corm.FechaUltimaMenstruacion from CorresponsabilidadMadres corm\n"
    		+ "inner join (select cm1.IdMadre , cm1.FechaUltimaMenstruacion, COUNT(*) cantidadad \n"
    		+ "				from CorresponsabilidadMadres cm1 \n"
    		+ "              	where cm1.EstadoRegistro!=2 and cm1.IdMadre = :id  \n"
    		+ "                and cm1.IdTipoSalidaMadre not in (9,12) \n"
    		+ "              	group by cm1.IdMadre,cm1.FechaUltimaMenstruacion \n"
    		+ "              	having COUNT(*)>1) duplifum on duplifum.IdMadre=corm.IdMadre \n"
    		+ "				and corm.FechaUltimaMenstruacion=duplifum.FechaUltimaMenstruacion\n"
    		+ "union \n"
    		+ "select corm.IdMadre , corm.id, corm.FechaUltimaMenstruacion ---, COUNT(*)\n"
    		+ "from BJACENTRAL.dbo.CorresponsabilidadMadres corm\n"
    		+ "inner join BJACENTRAL.dbo.ControlMadres cm on cm.IdCorresponsabilidadMadre=corm.id\n"
    		+ "where cm.IdMadre=:id and cm.EstadoRegistro!=2\n"
    		+ "      and cm.FechaControlReal<= corm.FechaUltimaMenstruacion\n"
    		+ "	  and cm.EstadoPago!=4\n"
    		+ "group by corm.IdMadre ,corm.id, corm.FechaUltimaMenstruacion) caso50 on caso50.Id=cm.id\n"
    		+ "where caso50.Id is null and cm.IdTipoSalidaMadre not in (9,12) and  cm.IdTipoSalidaMadre in (1)  and cm.IdMadre=:id" ,  nativeQuery = true)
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
    		+ "and cmd.EstadoRegistro !=2 and cm.IdTipoSalidaMadre not in (9,12)", nativeQuery = true)
    CorresponsabilidadesSuppv buscarCorresponsabilidadMadre(Long id, LocalDate fum, Integer numEmbarzo);
}
