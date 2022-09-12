package bo.gob.bja.pbja.dao;

import bo.gob.bja.pbja.entities.EntidadBancaria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEntidadBancariaDao extends JpaRepository<EntidadBancaria, Long> {
    
    List<EntidadBancaria> findAllByOrderByDescripcionEntidadBancariaAsc();
}
