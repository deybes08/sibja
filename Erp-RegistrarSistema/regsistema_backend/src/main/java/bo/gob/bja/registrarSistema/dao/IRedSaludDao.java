package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludDao extends JpaRepository<RedSalud, Long>{
    

    @Query(value = "select * \n"
    + "from nucleo.red_salud \n"
    + "where nombre_red_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and id_departamento = ?2 \n"
    + "order by codigo desc",
    countQuery =  "select count(*) \n"
    + "from nucleo.red_salud \n"
    + "where nombre_red_salud like concat('%', replace(?1, '*', '%'), '%') \n"
    + "and id_departamento = ?2",nativeQuery = true)
    Page<RedSalud> findByNombreRedSaludAndDepartamentoOrderByNombreRedSaludDesc(String descripcion, Departamento departamento, Pageable pageable);

    List<RedSalud> findByDepartamentoAndEstadoTrue(Departamento departamento);
}
