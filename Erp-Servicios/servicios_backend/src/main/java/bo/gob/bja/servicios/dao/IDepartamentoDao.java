package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.Departamento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IDepartamentoDao extends JpaRepository<Departamento, Long> {

    @Query(value = "select id_departamento, descripcion, codigo from nucleo.departamento where estado_registro\n",
            nativeQuery = true)
    public List<Object[]> departamentosActivos();
}
