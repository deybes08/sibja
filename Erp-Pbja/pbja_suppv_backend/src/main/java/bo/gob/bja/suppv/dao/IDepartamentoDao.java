package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Departamento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IDepartamentoDao extends JpaRepository<Departamento, Long> {

    @Query(value = "select d.*\n"
            + "from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
            + "where ud.idusuario = :idusuario", nativeQuery = true)
    List<Departamento> departamentosAsignados(Long idusuario);

    @Query(value = "select d.*\n"
            + "from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
            + "where ud.idusuario = :idusuario and base_trabajo = true", nativeQuery = true)
    Departamento departamentosBaseTrabajo(Long idusuario);
}
