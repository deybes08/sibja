package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludDao extends JpaRepository<RedSalud, Long> {

        @Query(value = "select * \n"
                        + "from nucleo.red_salud \n"
                        + "where nombre_red_salud like concat('%', replace(?1, '*', '%'), '%') \n"
                        + "and id_municipio = ?2 \n"
                        + "order by codigo desc", countQuery = "select count(*) \n"
                                        + "from nucleo.red_salud \n"
                                        + "where nombre_red_salud like concat('%', replace(?1, '*', '%'), '%') \n"
                                        + "and id_municipio = ?2", nativeQuery = true)
        Page<RedSalud> findByNombreRedSaludAndMunicipioOrderByNombreRedSaludDesc(String descripcion,
                        Municipio municipio, Pageable pageable);

        @Query(value = "select * \n"
                        + "from nucleo.red_salud \n"
                        + "inner join nucleo.municipio on red_salud.id_municipio = municipio.id_municipio \n"
                        + "inner join nucleo.provincia on municipio.id_provincia = provincia.id_provincia \n"
                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                        + "where nombre_red_salud like concat('%', replace(:descripcion, '*', '%'), '%') \n"
                        + "and departamento.id_departamento = :departamento \n"
                        + "order by red_salud.codigo desc", countQuery = "select count(*) \n"
                                        + "from nucleo.red_salud \n"
                                        + "inner join nucleo.municipio on red_salud.id_municipio = municipio.id_municipio \n"
                                        + "inner join nucleo.provincia on municipio.id_provincia = provincia.id_provincia \n"
                                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                                        + "where nombre_red_salud like concat('%', replace(:descripcion, '*', '%'), '%') \n"
                                        + "and departamento.id_departamento = :departamento", nativeQuery = true)
        Page<RedSalud> findByNombreRedSaludAndDepartamentoOrderByNombreRedSaludDesc(String descripcion,
                        Departamento departamento, Pageable pageable);

        @Query(value = "select * \n"
                        + "from nucleo.red_salud \n"
                        + "inner join nucleo.municipio on red_salud.id_municipio = municipio.id_municipio \n"
                        + "inner join nucleo.provincia on municipio.id_provincia = provincia.id_provincia \n"
                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                        + "where nombre_red_salud like concat('%', replace(:descripcion, '*', '%'), '%') \n"
                        + "and departamento.id_departamento = :departamento \n"
                        + "and provincia.id_provincia = :provincia \n"
                        + "order by red_salud.codigo desc", countQuery = "select count(*) \n"
                                        + "from nucleo.red_salud \n"
                                        + "inner join nucleo.municipio on red_salud.id_municipio = municipio.id_municipio \n"
                                        + "inner join nucleo.provincia on municipio.id_provincia = provincia.id_provincia \n"
                                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                                        + "where nombre_red_salud like concat('%', replace(:descripcion, '*', '%'), '%') \n"
                                        + "and departamento.id_departamento = :departamento \n"
                                        + "and provincia.id_provincia = :provincia", nativeQuery = true)
        Page<RedSalud> findByNombreRedSaludAndDepartamentoProvincia(String descripcion, Departamento departamento,
                        Provincia provincia, Pageable pageable);

        @Query(value = "select * \n"
                        + "from nucleo.red_salud \n"
                        + "inner join nucleo.municipio on red_salud.id_municipio = municipio.id_municipio \n"
                        + "inner join nucleo.provincia on municipio.id_provincia = provincia.id_provincia \n"
                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                        + "where nombre_red_salud like concat('%', replace(:descripcion, '*', '%'), '%') \n"
                        + "and departamento.id_departamento = :departamento \n"
                        + "and provincia.id_provincia = :provincia \n"
                        + "and municipio.id_municipio = :municipio \n"
                        + "order by red_salud.codigo desc", countQuery = "select count(*) \n"
                                        + "from nucleo.red_salud \n"
                                        + "inner join nucleo.municipio on red_salud.id_municipio = municipio.id_municipio \n"
                                        + "inner join nucleo.provincia on municipio.id_provincia = provincia.id_provincia \n"
                                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                                        + "where nombre_red_salud like concat('%', replace(:descripcion, '*', '%'), '%') \n"
                                        + "and departamento.id_departamento = :departamento \n"
                                        + "and provincia.id_provincia = :provincia n"
                                        + "and municipio.id_municipio = :municipio", nativeQuery = true)
        Page<RedSalud> findByNombreRedSaludAndDepartamentoProvinciaMunicipio(String descripcion,
                        Departamento departamento,
                        Provincia provincia, Municipio municipio, Pageable pageable);

        List<RedSalud> findByMunicipioAndEstadoTrue(Municipio municipio);

        @Query(value = "select red_salud.* \n"
                        + "from nucleo.red_salud \n"
                        + "where not exists (select \n"
                        + "                from nucleo.asignacion_redsalud_centrosalud \n"
                        + "                where asignacion_redsalud_centrosalud.id_red_salud = red_salud.id_red_salud \n"
                        + "                and asignacion_redsalud_centrosalud.id_centro_salud = :idCentroSalud) \n"
                        + "and id_municipio = :idMunicipio", nativeQuery = true)
        List<RedSalud> findNoAsignados(Long idMunicipio, Long idCentroSalud);
}
