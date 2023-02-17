package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Activacion;

public interface IActivacionDTODao extends JpaRepository<Activacion, Integer> {

	@Query(value = "select * from BJAEnlaceSintesis.dbo.Activacion a where a.tipo= :tipo  and a.Gestion = :gestion", nativeQuery = true)
	List<Activacion> listTipoActivacion(String  tipo, String  gestion);
	
    @Query(value = "select cast(RTRIM(LTRIM(a.MesActivacion)) as integer) as id , datename(month,CONCAT('01/',RTRIM(LTRIM(a.MesActivacion)),'/2022')) as mes \n"
    		+ "from BJAEnlaceSintesis.dbo.Activacion a \n"
    		+ "where a.Gestion = :gestion \n"
    		+ "group by a.MesActivacion \n"
    		+ "order by cast(RTRIM(LTRIM(a.MesActivacion)) as integer) asc"  ,nativeQuery = true)
    List<Object[]> listMesActivacionGestion(String  gestion); 
    
    @Query(value = "select cast(max(a.IdActivacion) as integer) as idActivacion,  cast(a.Gestion as varchar(10)) as gestion \n"
    		+ "from BJAEnlaceSintesis.dbo.Activacion a \n"
    		+ "where not a.Gestion is null and a.Gestion != '0' and a.Gestion >= '2021' \n"
    		+ "group by a.Gestion"  ,nativeQuery = true)
    List<Object[]> listGestionActivacion(); 
    
    @Query(value = "select obs.observacion, obs.descripcion, obs.tipo\n"
    		+ "from (\n"
    		+ "	select ab.observacion, coalesce(bco.Nombre, null, ab.observacion) as descripcion,  'beneficiario' as tipo\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	left join BJACENTRAL.dbo.BrigadaCatalogoObservacion bco on bco.Codigo = ab.observacion and (bco.Tipo = 'BEN' or bco.Tipo = 'TI-BEN')\n"
    		+ "	where ab.IdActivacion = :idactivacion  and ab.activar = 'no'  and ab.observacion != '000'\n"
    		+ "	group by ab.observacion, bco.Nombre \n"
    		+ "	union \n"
    		+ "	select at.observacion, coalesce(bco.Nombre, null, at.observacion) as descripcion, 'titular' as tipo\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionTitulares at \n"
    		+ "	left join BJACENTRAL.dbo.BrigadaCatalogoObservacion bco on bco.Codigo = at.observacion and (bco.Tipo = 'TI' or bco.Tipo = 'TI-BEN')\n"
    		+ "	where at.IdActivacion = :idactivacion and at.activar = 'no' and at.observacion != '000'\n"
    		+ "	group by at.observacion, bco.Nombre \n"
    		+ ") obs\n"
    		+ "order by obs.tipo, obs.observacion"  ,nativeQuery = true)
    List<Object[]> listObservacionActivacion(Integer  idactivacion); 
}
