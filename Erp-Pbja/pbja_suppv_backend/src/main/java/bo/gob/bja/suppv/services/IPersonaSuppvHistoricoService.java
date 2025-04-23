package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.PersonaSuppvHistorico;

public interface IPersonaSuppvHistoricoService {
    
    public List<PersonaSuppvHistorico> findAll();

    public PersonaSuppvHistorico findById(Long id);

    public PersonaSuppvHistorico save(PersonaSuppvHistorico personaSuppvHistorico);

    public void delete(Long id);

    public List<PersonaSuppvHistorico> findPersonaPostgres(String documentoIdentidad);
}
