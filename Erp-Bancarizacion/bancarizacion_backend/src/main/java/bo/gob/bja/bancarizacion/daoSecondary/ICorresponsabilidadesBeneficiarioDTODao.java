package bo.gob.bja.bancarizacion.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;

public interface ICorresponsabilidadesBeneficiarioDTODao   extends JpaRepository<CorresponsabilidadesBeneficiarioDTO, Long>{

    @Query(value = "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaInscripcion as date) as FechaInscripcion, corm.CodigoBeneficiario,\n"
    		+ "	cast(corm.FechaUltimaMenstruacion  as date) as FechaUltimaMenstruacion, cast(corm.FechaUltimoParto  as date) as FechaUltimoParto,\n"
    		+ "	cast(corm.FechaSalidaPrograma as date) as FechaSalidaPrograma, corm.NumeroEmbarazo, 'madre' as tipo\n"
    		+ "from BJACENTRAL.dbo.Madres m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMadres corm on corm.IdMadre = m.Id\n"
    		+ "where m.id = :idbeneficiario\n"
    		+ "	and m.EstadoRegistro != 2 \n"
    		+ "	and corm.EstadoRegistro != 2\n"
    		+ "union \n"
    		+ "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaInscripcion as date) as FechaInscripcion,  corm.CodigoBeneficiario,  \n"
    		+ "	cast('2022-01-01'  as date) as FechaUltimaMenstruacion, cast('2022-01-01'  as date) as FechaUltimoParto,\n"
    		+ "	cast(corm.FechaSalidaPrograma as date) as FechaSalidaPrograma, 0 as NumeroEmbarazo, 'menor' as tipo \n"
    		+ "from BJACENTRAL.dbo.Madres m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMenores corm on corm.IdMadre = m.Id\n"
    		+ "where m.id = :idbeneficiario\n"
    		+ "	and m.EstadoRegistro != 2 \n"
    		+ "	and corm.EstadoRegistro != 2\n"
    		+ "union\n"
    		+ "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaInscripcion as date) as FechaInscripcion,  corm.CodigoBeneficiario,  \n"
    		+ "	cast('2022-01-01'  as date) as FechaUltimaMenstruacion, cast('2022-01-01'  as date) as FechaUltimoParto,\n"
    		+ "	cast(corm.FechaSalidaPrograma as date) as FechaSalidaPrograma, 0 as NumeroEmbarazo, 'menor' as tipo \n"
    		+ "from BJACENTRAL.dbo.Tutores m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMenores corm on corm.IdTutor = m.Id\n"
    		+ "where m.id = :idbeneficiario\n"
    		+ "	and m.EstadoRegistro != 2 \n"
    		+ "	and corm.EstadoRegistro != 2\n"
    		+ "	and m.Sexo='F' " ,nativeQuery = true)
    List<CorresponsabilidadesBeneficiarioDTO> findAllCorresponsabilidadBeneficiario(Long idbeneficiario);
}
