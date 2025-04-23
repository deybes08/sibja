package bo.gob.bja.suppv.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.PersonaSuppvHistoricoSqlServer;

public interface IPersonaSuppvHistoricoSqlServerDao extends JpaRepository<PersonaSuppvHistoricoSqlServer, Long> {

    @Query(value = "select \n"
            + "	cast(coalesce(Id,null,0) as bigint) as Id, \n"
            + "	cast(coalesce(DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
            + "	cast(coalesce(PrimerNombre,null,'') as text) as PrimerNombre, \n"
            + "	cast(coalesce(SegundoNombre,null,'') as text) as SegundoNombre, \n"
            + "	cast(coalesce(TercerNombre,null,'') as text) as TercerNombre, \n"
            + "	cast(coalesce(PrimerApellido,null,'') as text) as PrimerApellido, \n"
            + "	cast(coalesce(SegundoApellido,null,'') as text) as SegundoApellido, \n"
            + "	cast(coalesce(TercerApellido,null,'') as text) as TercerApellido, \n"
            + "	cast(FechaNacimiento as date) as FechaNacimiento \n"
            + "from BJACENTRAL.dbo.Madres \n"
            + "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%') \n"
            + "and EstadoRegistro !=2 and not CodigoUnico is null \n"
            + "union all \n"
            + "select \n"
            + "	cast(coalesce(t.Id,null,0) as bigint) as Id, \n"
            + "	cast(coalesce(t.DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
            + "	cast(coalesce(t.PrimerNombre,null,'') as text) as PrimerNombre, \n"
            + "	cast(coalesce(t.SegundoNombre,null,'') as text) as SegundoNombre, \n"
            + "	cast(coalesce(t.TercerNombre,null,'') as text) as TercerNombre, \n"
            + "	cast(coalesce(t.PrimerApellido,null,'') as text) as PrimerApellido, \n"
            + "	cast(coalesce(t.SegundoApellido,null,'') as text) as SegundoApellido, \n"
            + "	cast(coalesce(t.TercerApellido,null,'') as text) as TercerApellido, \n"
            + "	cast(t.FechaNacimiento as date) as FechaNacimiento \n"
            + "from BJACENTRAL.dbo.Tutores t \n"
            + "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id \n"
            + "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%') \n"
            + "and t.EstadoRegistro !=2 and not t.CodigoUnico is null", nativeQuery = true)
    List <PersonaSuppvHistoricoSqlServer> findByPersonaBja(String busqueda);
}
