package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.suppv.daoSecondary.IPersonaSuppvHistoricoSqlServerDao;
import bo.gob.bja.suppv.entitiesSecondary.PersonaSuppvHistoricoSqlServer;
import bo.gob.bja.suppv.services.IPersonaSuppvHistoricoSqlServerService;

@Service
public class PersonaSuppvHistoricoSqlServerServiceImpl implements IPersonaSuppvHistoricoSqlServerService{
    
    @Autowired
    private IPersonaSuppvHistoricoSqlServerDao personaSuppvHistoricoSqlServerDao;

    @Override
    public List<PersonaSuppvHistoricoSqlServer> findByPersonaBja(String busqueda) {
        return personaSuppvHistoricoSqlServerDao.findByPersonaBja(busqueda);
    }
}
