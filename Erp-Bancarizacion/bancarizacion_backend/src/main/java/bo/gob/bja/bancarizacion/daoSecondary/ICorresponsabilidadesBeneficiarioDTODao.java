package bo.gob.bja.bancarizacion.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;

public interface ICorresponsabilidadesBeneficiarioDTODao   extends JpaRepository<CorresponsabilidadesBeneficiarioDTO, Long>{

    @Query(value = "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaRegistro  as date) as FechaRegistro, corm.CodigoBeneficiario,\n"
    		+ "	cast(corm.FechaUltimaMenstruacion  as date) as FechaUltimaMenstruacion, cast(corm.FechaUltimoParto  as date) as FechaUltimoParto,\n"
    		+ "	m.NombreCompleto, es.Id as IdEstablecimiento, es.Nombre as Establecimiento, 'madre' as tipo\n"
    		+ "from BJACENTRAL.dbo.Madres m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMadres corm on corm.IdMadre = m.Id and corm.EstadoRegistro != 2	\n"
    		+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = corm.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "where m.id = :idbeneficiario\n"
    		+ "	and m.EstadoRegistro != 2 	\n"
    		+ "union \n"
    		+ "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaRegistro as date) as FechaRegistro,  corm.CodigoBeneficiario,  \n"
    		+ "	cast('2022-01-01'  as date) as FechaUltimaMenstruacion, cast(m.FechaNacimiento  as date) as FechaUltimoParto,\n"
    		+ "	CONCAT(m.PrimerApellido, ' ' , m.SegundoApellido, ' ' , m.PrimerNombre, ' ', m.SegundoNombre, ' ', m.TercerNombre, ' ', m.CuartoNombre)  as NombreCompleto ,\n"
    		+ "	es.Id as IdEstablecimiento, es.Nombre as Establecimiento,'menor' as tipo \n"
    		+ "from BJACENTRAL.dbo.Menores m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMenores corm on corm.idMenor = m.Id 	and corm.EstadoRegistro != 2\n"
    		+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = corm.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "where corm.IdMadre = :idbeneficiario\n"
    		+ "	and m.EstadoRegistro != 2 \n"
    		+ "union\n"
    		+ "select cast(coalesce(corm.id ,null,0) as bigint) as Id ,cast(corm.FechaRegistro as date) as FechaRegistro,  corm.CodigoBeneficiario,  \n"
    		+ "	cast('2022-01-01'  as date) as FechaUltimaMenstruacion, cast(m.FechaNacimiento  as date) as FechaUltimoParto,\n"
    		+ "	CONCAT(m.PrimerApellido, ' ' , m.SegundoApellido, ' ' , m.PrimerNombre, ' ', m.SegundoNombre, ' ', m.TercerNombre, ' ', m.CuartoNombre)  as NombreCompleto ,\n"
    		+ "	es.Id as IdEstablecimiento, es.Nombre as Establecimiento,'menor' as tipo \n"
    		+ "from BJACENTRAL.dbo.Menores m\n"
    		+ "inner join BJACENTRAL.dbo.CorresponsabilidadMenores corm on corm.idMenor = m.Id and corm.EstadoRegistro != 2\n"
    		+ "inner join BJACENTRAL.dbo.EstablecimientosSalud es on es.id = corm.IdEstablecimientoSalud and es.EstadoRegistro != 2\n"
    		+ "where corm.IdTutor = :idbeneficiario\n"
    		+ "	and m.EstadoRegistro != 2 " ,nativeQuery = true)
    List<CorresponsabilidadesBeneficiarioDTO> findAllCorresponsabilidadBeneficiario(Long idbeneficiario);
}
