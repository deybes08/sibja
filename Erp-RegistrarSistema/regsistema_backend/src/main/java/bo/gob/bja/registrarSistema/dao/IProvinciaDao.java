package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IProvinciaDao extends JpaRepository<Provincia, Long>{
    
    @Query(value = "select * \n"
    + "from nucleo.provincia \n"
    + "where id_departamento = ?2 and  descripcion like concat('%', replace(?1, '*', '%'), '%') \n"
    + "order by provincia.codigo",
    countQuery =  "select count(*) \n"
    + "from nucleo.provincia \n"
    + "where id_departamento = ?2 and  descripcion like concat('%', replace(?1, '*', '%'), '%')",nativeQuery = true)
    Page<Provincia> findByDescripcionAndDepartamentoOrderByDescripcionDesc(String descripcion, Departamento departamento, Pageable pageable);

    List<Provincia> findByDepartamentoAndEstadoTrue(Departamento departamento);
}
