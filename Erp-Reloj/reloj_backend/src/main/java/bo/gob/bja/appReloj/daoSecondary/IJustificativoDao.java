package bo.gob.bja.appReloj.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.Justificativo;

public interface IJustificativoDao extends JpaRepository<Justificativo, Long> {
    
}
