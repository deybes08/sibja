package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;

public interface IAsignacionMunicipioDao extends JpaRepository<AsignacionMunicipio, Long>{
    
    @Query(value = "select am.* \n"
    + "from rrhh.asignacion_municipio am \n" 
    + "where am.id_memorandum = :idMemorandum", nativeQuery = true)
    List<AsignacionMunicipio> findMunicipiosAsignadosMemorandum(Long idMemorandum);
}
