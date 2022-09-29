package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPermisoEspecialDao extends JpaRepository<PermisoEspecial, Long> {

    Page<PermisoEspecial> findAll(Pageable pageable);
}
