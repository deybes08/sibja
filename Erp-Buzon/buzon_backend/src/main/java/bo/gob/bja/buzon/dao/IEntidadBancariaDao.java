package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.EntidadBancaria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEntidadBancariaDao extends JpaRepository<EntidadBancaria, Long> {

    List<EntidadBancaria> findAllByOrderByDescripcionEntidadBancariaAsc();
}
