package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Medico;

public interface IMedicoDao extends JpaRepository<Medico, Long> {
    
    @Query(value = "select * from rrhh.f_buscador_medicos(?1)",
    countQuery =  "select count(*) from rrhh.f_buscador_medicos(?1)",
    nativeQuery = true)
    Page<Medico> findEmpleadoMedico(String nombre, Pageable pageable);
}
