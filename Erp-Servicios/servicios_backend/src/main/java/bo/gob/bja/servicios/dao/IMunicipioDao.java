package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.Municipio;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IMunicipioDao extends JpaRepository<Municipio, Long> {

    @Query(value = "select *\n"
            + "from nucleo.departamento d join nucleo.provincia p on d.id_departamento = p.id_departamento \n"
            + "join nucleo.municipio m on p.id_provincia = m.id_provincia \n"
            + "where p.estado_registro and d.estado_registro and m.estado_registro \n"
            + "and d.id_departamento = :idDepartamento ", nativeQuery = true)
    List<Municipio> findByIdDepartamento(Long idDepartamento);
}
