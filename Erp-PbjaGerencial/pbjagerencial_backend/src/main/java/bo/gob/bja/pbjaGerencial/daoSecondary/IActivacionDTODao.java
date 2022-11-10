package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Activacion;

public interface IActivacionDTODao extends JpaRepository<Activacion, Integer> {

	@Query(value = "select * from BJAEnlaceSintesis.dbo.Activacion a where a.tipo= :tipo  and a.Gestion = :gestion", nativeQuery = true)
	List<Activacion> listTipoActivacion(String  tipo, String  gestion);
}
