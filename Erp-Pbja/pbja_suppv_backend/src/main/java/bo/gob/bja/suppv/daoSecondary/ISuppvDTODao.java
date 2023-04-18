package bo.gob.bja.suppv.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.Suppv;

public interface ISuppvDTODao extends JpaRepository<Suppv, Integer>{

    @Query(value = "select max(ms.Id) as id, cast(year(ms.FechaRegistro) as varchar(10)) as gestion\n"
    		+ "from BJACENTRAL.dbo.Madres_SUPPV ms \n"
    		+ "group by year(ms.FechaRegistro)"  ,nativeQuery = true)
    List<Object[]> getAllGestionSuppv(); 
}
