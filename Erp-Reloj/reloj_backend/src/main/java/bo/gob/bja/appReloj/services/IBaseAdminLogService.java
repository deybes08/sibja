package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.BaseAdminLog;

public interface IBaseAdminLogService {
    
    public List<BaseAdminLog> findAll();

    public BaseAdminLog findById(Long id);

    public BaseAdminLog save(BaseAdminLog actividad);

    public void delete(Long id);
}
