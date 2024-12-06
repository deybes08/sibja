package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.PuntoDistribucionSedem;

public interface IPuntoDistribucionSedemDao extends JpaRepository<PuntoDistribucionSedem, Long>{
    
    Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable);

    PuntoDistribucionSedem findByCodigoPuntoDistribucion(String codigo);

     @Query(value = "select * from subsidio.punto_distribucion_sedem pds \n " +
                  "inner join nucleo.municipio m on pds.id_municipio = m.id_municipio \n " +
                  "inner join nucleo.provincia p on m.id_provincia = p.id_provincia  \n " + 
                  "inner join nucleo.departamento d on p.id_departamento = d.id_departamento \n " + 
                  "where d.id_departamento =:idDepartamento and pds.estado_registro", nativeQuery = true)	
    List<PuntoDistribucionSedem> findAllPuntoDistribucion(Long idDepartamento);


}
