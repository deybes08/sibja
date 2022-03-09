package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface ICentroSaludDao extends JpaRepository<CentroSalud, Long>{
    
    @Query(value = "select centro_salud.* \n"
    + "from nucleo.centro_salud \n"
    + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and id_municipio = ?2 \n"
    + "order by codigo desc \n",
    countQuery =  "select count(*) \n"
    + "from nucleo.centro_salud \n"
    + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and id_municipio = ?2",nativeQuery = true)
    Page<CentroSalud> findByDescripcionAndMunicipioOrderByCodigoDesc(String descripcion, Municipio municipio, Pageable pageable);

    @Query(value = "select centro_salud.* \n"
    + "from nucleo.centro_salud \n"
    + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and id_red_salud = ?2 \n"
    + "order by codigo desc \n",
    countQuery =  "select count(*) \n"
    + "from nucleo.centro_salud \n"
    + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and id_red_salud = ?2",nativeQuery = true)
    Page<CentroSalud> findByDescripcionAndRedSaludOrderByCodigoDesc(String descripcion, RedSalud redSalud, Pageable pageable);
}
