package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;

public interface ICorresponsabilidadesBeneficiarioDTODao   extends JpaRepository<CorresponsabilidadesBeneficiarioDTO, Long>{

    @Query(value = "select cast(coalesce(corm.id ,null,0) as bigint) as Id, cast(corm.FechaInscripcion as date) as FechaInscripcion, corm.CodigoBeneficiario,\n"
    		+ "			cast(corm.FechaUltimaMenstruacion  as date) as FechaUltimaMenstruacion, cast(m.FechaNacimiento  as date) as FechaNacimiento,\n"
    		+ "			m.NombreCompleto, es.Id as IdEstablecimiento, es.Nombre as Establecimiento, 'madre' as tipo\n"
    		+ "from BJACENTRAL.dbo.Madres m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMadres corm on corm.IdMadre = m.Id and corm.EstadoRegistro != 2	\n"
    		+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = corm.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "where m.Id  = :idbeneficiario and  m.EstadoRegistro != 2			\n"
    		+ "union    \n"
    		+ "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaInscripcion as date) as FechaInscripcion,  corm.CodigoBeneficiario,  \n"
    		+ "			cast('2022-01-01'  as date) as FechaUltimaMenstruacion, cast(m.FechaNacimiento  as date) as FechaNacimiento,\n"
    		+ "			CONCAT(m.PrimerApellido, ' ' , m.SegundoApellido, ' ' , m.PrimerNombre, ' ', m.SegundoNombre, ' ', m.TercerNombre, ' ', m.CuartoNombre)  as NombreCompleto ,\n"
    		+ "			es.Id as IdEstablecimiento, es.Nombre as Establecimiento,'menor' as tipo \n"
    		+ "from BJACENTRAL.dbo.Menores m\n"
    		+ "inner join BJACENTRAL.dbo.GruposFamiliares gf1 on gf1.IdMenor=m.Id and gf1.TipoGrupoFamiliar=2\n"
    		+ "inner join 	(select IdFamilia from BJACENTRAL.dbo.GruposFamiliares gf\n"
    		+ "where gf.TipoGrupoFamiliar=1 and gf.TitularPagoVigente= 1  and  gf.IdMadre=:idbeneficiario and gf.EstadoRegistro!=2\n"
    		+ "union \n"
    		+ "select IdFamilia from BJACENTRAL.dbo.GruposFamiliares gf\n"
    		+ "where gf.TipoGrupoFamiliar=3 and gf.TitularPagoVigente= 1  and gf.IdTutor=:idbeneficiario and gf.EstadoRegistro!=2) familia on familia.IdFamilia=gf1.idFamilia\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMenores corm on corm.idMenor = m.Id 	and corm.EstadoRegistro != 2\n"
    		+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = corm.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "where m.estadoRegistro!=2\n"
    		+ "order by tipo,FechaInscripcion desc " ,nativeQuery = true)
    List<CorresponsabilidadesBeneficiarioDTO> findAllCorresponsabilidadBeneficiario(Long idbeneficiario);
}
	