package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IMunicipioDao extends JpaRepository<Municipio, Long> {

    @Query(value = "select * \n"
            + "from nucleo.municipio \n"
            + "where id_provincia = ?2 and descripcion like concat('%' , replace(?1, '*', '%'), '%') \n"
            + "order by municipio.codigo", countQuery = "select count(*) \n"
                    + "from nucleo.municipio \n"
                    + "where id_provincia = ?2 and descripcion like concat('%' , replace(?1, '*', '%'), '%')", nativeQuery = true)
    Page<Municipio> findByDescripcionAndProvinciaOrderByDescripcionDesc(String descripcion, Provincia provincia,
            Pageable pageable);

    List<Municipio> findByProvinciaAndEstadoTrue(Provincia provincia);

    @Query(value = "select m.* \n"
            + "from nucleo.municipio m \n"
            + "where not exists (select municipio.id_municipio \n"
            + "					from nucleo.municipio \n"
            + "					inner join rrhh.asignacion_municipio am \n"
            + "					on municipio.id_municipio = am.id_municipio \n"
            + "					inner join rrhh.memorandum_designacion md \n"
            + "					on md.id_memorandum = am.id_memorandum \n"
            + "					where am.id_memorandum = :idMemorandum \n"
            + "					and m.id_municipio = municipio.id_municipio) \n"
            + "and m.id_provincia = :idProvincia and m.estado = true", nativeQuery = true)
    List<Municipio> findMunicipiosLibrePorMemorandumAndProvincia(Long idMemorandum, Long idProvincia);
}
