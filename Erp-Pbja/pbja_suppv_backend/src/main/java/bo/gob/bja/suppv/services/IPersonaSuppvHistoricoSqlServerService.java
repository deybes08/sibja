package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entitiesSecondary.PersonaSuppvHistoricoSqlServer;

public interface IPersonaSuppvHistoricoSqlServerService {
    
    public List<PersonaSuppvHistoricoSqlServer> findByPersonaBja(String busqueda);
}
