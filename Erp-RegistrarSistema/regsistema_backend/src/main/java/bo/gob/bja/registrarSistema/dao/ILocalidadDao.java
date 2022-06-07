package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Localidad;
import bo.gob.bja.registrarSistema.entities.Municipio;

public interface ILocalidadDao extends JpaRepository<Localidad, Long>{
    
    @Query(value = "select * \n"
    + "from nucleo.localidad \n"
    + "where id_municipio = ?2 and descripcion like concat('%' , replace(?1, '*', '%'), '%') \n"
    + "order by localidad.codigo",
    countQuery =  "select count(*) \n"
    + "from nucleo.localidad \n"
    + "where id_municipio = ?2 and descripcion like concat('%' , replace(?1, '*', '%'), '%')"
    ,nativeQuery = true)
    Page<Localidad> findByDescripcionAndMunicipio(
        String descripcion, Municipio municipio, Pageable pageable);

    List<Localidad> findByMunicipioAndEstadoTrue(Municipio municipio);
}
