package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Municipio;

public interface IMunicipioDao extends JpaRepository<Municipio, Long> {
    
    @Query(value = "select Id, Codigo, Descripcion, IdProvincia \n"
    + "from Municipios \n"
    + "where IdProvincia = :IdProvincia", nativeQuery = true)
    List<Municipio> listMunicipiosByProvincia(Long IdProvincia);
}
