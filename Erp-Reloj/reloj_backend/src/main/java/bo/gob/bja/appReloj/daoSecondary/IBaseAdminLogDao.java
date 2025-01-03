package bo.gob.bja.appReloj.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.BaseAdminLog;

public interface IBaseAdminLogDao extends JpaRepository<BaseAdminLog, Long>{
    
}
