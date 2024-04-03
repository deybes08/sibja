package bo.gob.bja.pbjaGerencial.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entities.Subsidio;

public interface ISuppvDTODao extends JpaRepository<Subsidio, Long>  {
	
    @Query(value = "select max(s.numero_formulario_suppv) as nroformulario, extract(year from s.fecha_habilitacion) as gestion\n"
    		+ "from subsidio.subsidio s \n"
    		+ "where extract(year from s.fecha_habilitacion) <= extract(year from now())\n"
    		+ "group by extract(year from s.fecha_habilitacion) \n"
    		+ "order by 2 desc" ,nativeQuery = true)
    List<Object[]> findAllYearsSuppv(); 
}
