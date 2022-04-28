package bo.gob.bja.registrarSistema.dao;

import java.util.List;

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
    + "from nucleo.asignacion_redsalud_centrosalud inner join nucleo.red_salud on asignacion_redsalud_centrosalud.id_red_salud = red_salud.id_red_salud \n"
    + "inner join nucleo.centro_salud on asignacion_redsalud_centrosalud.id_centro_salud = centro_salud.id_centro_salud \n"
    + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and red_salud.id_red_salud = ?2 and asignacion_redsalud_centrosalud.estado = true",
    countQuery =  "select count(*) \n"
    + "from nucleo.asignacion_redsalud_centrosalud inner join nucleo.red_salud on asignacion_redsalud_centrosalud.id_red_salud = red_salud.id_red_salud \n"
    + "inner join nucleo.centro_salud on asignacion_redsalud_centrosalud.id_centro_salud = centro_salud.id_centro_salud \n"
    + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and red_salud.id_red_salud = ?2 and asignacion_redsalud_centrosalud.estado = true",nativeQuery = true)
    Page<CentroSalud> findByDescripcionAndRedSaludAsignados(String descripcion, RedSalud redSalud, Pageable pageable);

    @Query(value = "select centro_salud.* \n"
    + "from nucleo.centro_salud \n"
    + "where estado = true \n"
    + "and not exists (select * \n"
    + "                from nucleo.asignacion_redsalud_centrosalud \n"
    + "                where estado = true \n"
    + "                and centro_salud.id_centro_salud = asignacion_redsalud_centrosalud.id_centro_salud \n"
    + "                and estado = true) \n"
    + "and id_municipio = ?1", nativeQuery = true)
    List<CentroSalud> findCentroSaludDisponiblesByMunicipio(Municipio municipio);
}
