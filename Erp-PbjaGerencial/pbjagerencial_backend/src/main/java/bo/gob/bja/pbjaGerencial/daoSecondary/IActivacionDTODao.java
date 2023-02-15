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
}
