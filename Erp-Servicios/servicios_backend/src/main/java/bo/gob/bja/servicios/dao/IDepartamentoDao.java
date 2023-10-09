package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDepartamentoDao extends JpaRepository<Departamento, Long> {
        
}
