package bo.gob.bja.pbja.dao;

import bo.gob.bja.pbja.entities.Reclamo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IReclamoDao extends JpaRepository<Reclamo, Long> {

    @Query(value = "Select * from nucleo_bono.reclamo where id_usuario=?1",
    countQuery = "SELECT count(*) from nucleo_bono.reclamo where id_usuario=?1", nativeQuery = true)
    Page<Reclamo> findByUsuario(int idUsuario, Pageable pageable);
    
}


