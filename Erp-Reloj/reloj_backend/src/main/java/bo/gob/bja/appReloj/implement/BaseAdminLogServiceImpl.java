package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IBaseAdminLogDao;
import bo.gob.bja.appReloj.entitiesSecondary.BaseAdminLog;
import bo.gob.bja.appReloj.services.IBaseAdminLogService;

@Service
public class BaseAdminLogServiceImpl implements IBaseAdminLogService {
    
    @Autowired
    private IBaseAdminLogDao baseAdminLogDao;

    @Override
    @Transactional(readOnly = true)
    public List<BaseAdminLog> findAll() {
        return (List<BaseAdminLog>) baseAdminLogDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public BaseAdminLog findById(Long id) {
        return baseAdminLogDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public BaseAdminLog save(BaseAdminLog baseAdminLog) {
        return baseAdminLogDao.save(baseAdminLog);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        baseAdminLogDao.deleteById(id);
    }
}
